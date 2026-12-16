// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableConcatMapMaybe<T, R> extends Observable<R>
{
    final Observable<T> source;
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final ErrorMode errorMode;
    final int prefetch;
    
    public ObservableConcatMapMaybe(final Observable<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final ErrorMode errorMode, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.errorMode = errorMode;
        this.prefetch = prefetch;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        if (!ScalarXMapZHelper.tryAsMaybe((Object)this.source, (Function<? super Object, ? extends MaybeSource<?>>)this.mapper, (Observer<? super Object>)observer)) {
            this.source.subscribe((Observer<? super T>)new ConcatMapMaybeMainObserver((Observer<? super Object>)observer, (Function<? super Object, ? extends MaybeSource<?>>)this.mapper, this.prefetch, this.errorMode));
        }
    }
    
    static final class ConcatMapMaybeMainObserver<T, R> extends ConcatMapXMainObserver<T>
    {
        private static final long serialVersionUID = -9140123220065488293L;
        final Observer<? super R> downstream;
        final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        final ConcatMapMaybeObserver<R> inner;
        R item;
        volatile int state;
        static final int STATE_INACTIVE = 0;
        static final int STATE_ACTIVE = 1;
        static final int STATE_RESULT_VALUE = 2;
        
        ConcatMapMaybeMainObserver(final Observer<? super R> downstream, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final int prefetch, final ErrorMode errorMode) {
            super(prefetch, errorMode);
            this.downstream = downstream;
            this.mapper = mapper;
            this.inner = new ConcatMapMaybeObserver<R>(this);
        }
        
        @Override
        void onSubscribeDownstream() {
            this.downstream.onSubscribe(this);
        }
        
        @Override
        void clearValue() {
            this.item = null;
        }
        
        void innerSuccess(final R item) {
            this.item = item;
            this.state = 2;
            this.drain();
        }
        
        void innerComplete() {
            this.state = 0;
            this.drain();
        }
        
        void innerError(final Throwable ex) {
            if (this.errors.tryAddThrowableOrReport(ex)) {
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.dispose();
                }
                this.state = 0;
                this.drain();
            }
        }
        
        @Override
        void disposeInner() {
            this.inner.dispose();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super R> downstream = this.downstream;
            final ErrorMode errorMode = this.errorMode;
            final SimpleQueue<T> queue = (SimpleQueue<T>)this.queue;
            final AtomicThrowable errors = this.errors;
            while (true) {
                if (this.disposed) {
                    queue.clear();
                    this.item = null;
                }
                else {
                    final int s = this.state;
                    if (errors.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && s == 0))) {
                        queue.clear();
                        this.item = null;
                        errors.tryTerminateConsumer(downstream);
                        return;
                    }
                    if (s == 0) {
                        final boolean d = this.done;
                        T v;
                        try {
                            v = queue.poll();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.disposed = true;
                            this.upstream.dispose();
                            errors.tryAddThrowableOrReport(ex);
                            errors.tryTerminateConsumer(downstream);
                            return;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            errors.tryTerminateConsumer(downstream);
                            return;
                        }
                        if (!empty) {
                            MaybeSource<? extends R> ms;
                            try {
                                ms = Objects.requireNonNull((MaybeSource<? extends R>)this.mapper.apply(v), "The mapper returned a null MaybeSource");
                            }
                            catch (final Throwable ex2) {
                                Exceptions.throwIfFatal(ex2);
                                this.upstream.dispose();
                                queue.clear();
                                errors.tryAddThrowableOrReport(ex2);
                                errors.tryTerminateConsumer(downstream);
                                return;
                            }
                            this.state = 1;
                            ms.subscribe(this.inner);
                        }
                    }
                    else if (s == 2) {
                        final R w = this.item;
                        this.item = null;
                        downstream.onNext(w);
                        this.state = 0;
                        continue;
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R>
        {
            private static final long serialVersionUID = -3051469169682093892L;
            final ConcatMapMaybeMainObserver<?, R> parent;
            
            ConcatMapMaybeObserver(final ConcatMapMaybeMainObserver<?, R> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.replace(this, d);
            }
            
            @Override
            public void onSuccess(final R t) {
                this.parent.innerSuccess(t);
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
