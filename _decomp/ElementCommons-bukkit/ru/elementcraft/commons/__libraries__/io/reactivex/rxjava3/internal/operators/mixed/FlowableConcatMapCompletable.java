// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class FlowableConcatMapCompletable<T> extends Completable
{
    final Flowable<T> source;
    final Function<? super T, ? extends CompletableSource> mapper;
    final ErrorMode errorMode;
    final int prefetch;
    
    public FlowableConcatMapCompletable(final Flowable<T> source, final Function<? super T, ? extends CompletableSource> mapper, final ErrorMode errorMode, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.errorMode = errorMode;
        this.prefetch = prefetch;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new ConcatMapCompletableObserver<Object>(observer, this.mapper, this.errorMode, this.prefetch));
    }
    
    static final class ConcatMapCompletableObserver<T> extends ConcatMapXMainSubscriber<T> implements Disposable
    {
        private static final long serialVersionUID = 3610901111000061034L;
        final CompletableObserver downstream;
        final Function<? super T, ? extends CompletableSource> mapper;
        final ConcatMapInnerObserver inner;
        volatile boolean active;
        int consumed;
        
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
        
        @Override
        public void dispose() {
            this.stop();
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void innerError(final Throwable ex) {
            if (this.errors.tryAddThrowableOrReport(ex)) {
                if (this.errorMode == ErrorMode.IMMEDIATE) {
                    this.upstream.cancel();
                    this.errors.tryTerminateConsumer(this.downstream);
                    if (this.getAndIncrement() == 0) {
                        this.queue.clear();
                    }
                }
                else {
                    this.active = false;
                    this.drain();
                }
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
            final ErrorMode errorMode = this.errorMode;
            final SimpleQueue<T> queue = this.queue;
            final AtomicThrowable errors = this.errors;
            final boolean syncFused = this.syncFused;
            while (!this.cancelled) {
                if (errors.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && !this.active))) {
                    queue.clear();
                    errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (!this.active) {
                    final boolean d = this.done;
                    T v;
                    try {
                        v = queue.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.upstream.cancel();
                        errors.tryAddThrowableOrReport(ex);
                        errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    final boolean empty = v == null;
                    if (d && empty) {
                        errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (!empty) {
                        final int limit = this.prefetch - (this.prefetch >> 1);
                        if (!syncFused) {
                            final int c = this.consumed + 1;
                            if (c == limit) {
                                this.consumed = 0;
                                this.upstream.request(limit);
                            }
                            else {
                                this.consumed = c;
                            }
                        }
                        CompletableSource cs;
                        try {
                            cs = Objects.requireNonNull((CompletableSource)this.mapper.apply(v), "The mapper returned a null CompletableSource");
                        }
                        catch (final Throwable ex2) {
                            Exceptions.throwIfFatal(ex2);
                            queue.clear();
                            this.upstream.cancel();
                            errors.tryAddThrowableOrReport(ex2);
                            errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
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
