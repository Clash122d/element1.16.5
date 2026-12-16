// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableSwitchMapSingle<T, R> extends Observable<R>
{
    final Observable<T> source;
    final Function<? super T, ? extends SingleSource<? extends R>> mapper;
    final boolean delayErrors;
    
    public ObservableSwitchMapSingle(final Observable<T> source, final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        if (!ScalarXMapZHelper.tryAsSingle((Object)this.source, (Function<? super Object, ? extends SingleSource<?>>)this.mapper, (Observer<? super Object>)observer)) {
            this.source.subscribe(new SwitchMapSingleMainObserver<Object, Object>(observer, this.mapper, this.delayErrors));
        }
    }
    
    static final class SwitchMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -5402190102429853762L;
        final Observer<? super R> downstream;
        final Function<? super T, ? extends SingleSource<? extends R>> mapper;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final AtomicReference<SwitchMapSingleObserver<R>> inner;
        static final SwitchMapSingleObserver<Object> INNER_DISPOSED;
        Disposable upstream;
        volatile boolean done;
        volatile boolean cancelled;
        
        SwitchMapSingleMainObserver(final Observer<? super R> downstream, final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean delayErrors) {
            this.downstream = downstream;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
            this.inner = new AtomicReference<SwitchMapSingleObserver<R>>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            SwitchMapSingleObserver<R> current = this.inner.get();
            if (current != null) {
                current.dispose();
            }
            SingleSource<? extends R> ss;
            try {
                ss = Objects.requireNonNull((SingleSource<? extends R>)this.mapper.apply(t), "The mapper returned a null SingleSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.dispose();
                this.inner.getAndSet((SwitchMapSingleObserver<R>)SwitchMapSingleMainObserver.INNER_DISPOSED);
                this.onError(ex);
                return;
            }
            final SwitchMapSingleObserver<R> observer = new SwitchMapSingleObserver<R>(this);
            do {
                current = this.inner.get();
                if (current == SwitchMapSingleMainObserver.INNER_DISPOSED) {
                    return;
                }
            } while (!this.inner.compareAndSet(current, observer));
            ss.subscribe(observer);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                if (!this.delayErrors) {
                    this.disposeInner();
                }
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        void disposeInner() {
            final SwitchMapSingleObserver<R> current = this.inner.getAndSet((SwitchMapSingleObserver<R>)SwitchMapSingleMainObserver.INNER_DISPOSED);
            if (current != null && current != SwitchMapSingleMainObserver.INNER_DISPOSED) {
                current.dispose();
            }
        }
        
        @Override
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.disposeInner();
            this.errors.tryTerminateAndReport();
        }
        
        @Override
        public boolean isDisposed() {
            return this.cancelled;
        }
        
        void innerError(final SwitchMapSingleObserver<R> sender, final Throwable ex) {
            if (this.inner.compareAndSet(sender, null)) {
                if (this.errors.tryAddThrowableOrReport(ex)) {
                    if (!this.delayErrors) {
                        this.upstream.dispose();
                        this.disposeInner();
                    }
                    this.drain();
                }
            }
            else {
                RxJavaPlugins.onError(ex);
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super R> downstream = this.downstream;
            final AtomicThrowable errors = this.errors;
            final AtomicReference<SwitchMapSingleObserver<R>> inner = this.inner;
            while (!this.cancelled) {
                if (errors.get() != null && !this.delayErrors) {
                    errors.tryTerminateConsumer(downstream);
                    return;
                }
                final boolean d = this.done;
                final SwitchMapSingleObserver<R> current = inner.get();
                final boolean empty = current == null;
                if (d && empty) {
                    errors.tryTerminateConsumer(downstream);
                    return;
                }
                if (!empty && current.item != null) {
                    inner.compareAndSet(current, null);
                    downstream.onNext(current.item);
                }
                else {
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
            }
        }
        
        static {
            INNER_DISPOSED = new SwitchMapSingleObserver<Object>(null);
        }
        
        static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R>
        {
            private static final long serialVersionUID = 8042919737683345351L;
            final SwitchMapSingleMainObserver<?, R> parent;
            volatile R item;
            
            SwitchMapSingleObserver(final SwitchMapSingleMainObserver<?, R> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
            }
            
            @Override
            public void onSuccess(final R t) {
                this.item = t;
                this.parent.drain();
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.innerError(this, e);
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
