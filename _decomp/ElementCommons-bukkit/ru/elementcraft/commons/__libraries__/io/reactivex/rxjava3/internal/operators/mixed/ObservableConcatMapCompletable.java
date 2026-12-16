// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class ObservableConcatMapCompletable<T> extends Completable
{
    final Observable<T> source;
    final Function<? super T, ? extends CompletableSource> mapper;
    final ErrorMode errorMode;
    final int prefetch;
    
    public ObservableConcatMapCompletable(final Observable<T> source, final Function<? super T, ? extends CompletableSource> mapper, final ErrorMode errorMode, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.errorMode = errorMode;
        this.prefetch = prefetch;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        if (!ScalarXMapZHelper.tryAsCompletable(this.source, (Function<? super Object, ? extends CompletableSource>)this.mapper, observer)) {
            this.source.subscribe(new ConcatMapCompletableObserver<Object>(observer, this.mapper, this.errorMode, this.prefetch));
        }
    }
    
    static final class ConcatMapCompletableObserver<T> extends ConcatMapXMainObserver<T>
    {
        private static final long serialVersionUID = 3610901111000061034L;
        final CompletableObserver downstream;
        final Function<? super T, ? extends CompletableSource> mapper;
        final ConcatMapInnerObserver inner;
        volatile boolean active;
        
        ConcatMapCompletableObserver(final CompletableObserver downstream, final Function<? super T, ? extends CompletableSource> mapper, final ErrorMode errorMode, final int prefetch) {
            super(prefetch, errorMode);
            this.downstream = downstream;
            this.mapper = mapper;
            this.inner = new ConcatMapInnerObserver(this);
        }
        
        @Override
        void onSubscribeDownstream() {
            this.downstream.onSubscribe(this);
        }
        
        @Override
        void disposeInner() {
            this.inner.dispose();
        }
        
        void innerError(final Throwable ex) {
            if (this.errors.tryAddThrowableOrReport(ex)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.dispose();
                }
                this.active = false;
                this.drain();
            }
        }
        
        void innerComplete() {
            this.active = false;
            this.drain();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final AtomicThrowable errors = this.errors;
            final ErrorMode errorMode = this.errorMode;
            final SimpleQueue<T> queue = this.queue;
            while (!this.disposed) {
                if (errors.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && !this.active))) {
                    this.disposed = true;
                    queue.clear();
                    errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (!this.active) {
                    final boolean d = this.done;
                    boolean empty = true;
                    CompletableSource cs = null;
                    try {
                        final T v = queue.poll();
                        if (v != null) {
                            cs = Objects.requireNonNull((CompletableSource)this.mapper.apply(v), "The mapper returned a null CompletableSource");
                            empty = false;
                        }
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.disposed = true;
                        queue.clear();
                        this.upstream.dispose();
                        errors.tryAddThrowableOrReport(ex);
                        errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (d && empty) {
                        this.disposed = true;
                        errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (!empty) {
                        this.active = true;
                        cs.subscribe(this.inner);
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            queue.clear();
        }
        
        static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver
        {
            private static final long serialVersionUID = 5638352172918776687L;
            final ConcatMapCompletableObserver<?> parent;
            
            ConcatMapInnerObserver(final ConcatMapCompletableObserver<?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.replace(this, d);
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.innerError(e);
            }
            
            @Override
            public void onComplete() {
                this.parent.innerComplete();
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
