// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableSwitchMapMaybe<T, R> extends Observable<R>
{
    final Observable<T> source;
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final boolean delayErrors;
    
    public ObservableSwitchMapMaybe(final Observable<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super R> observer) {
        if (!ScalarXMapZHelper.tryAsMaybe((Object)this.source, (Function<? super Object, ? extends MaybeSource<?>>)this.mapper, (Observer<? super Object>)observer)) {
            this.source.subscribe(new SwitchMapMaybeMainObserver<Object, Object>(observer, this.mapper, this.delayErrors));
        }
    }
    
    static final class SwitchMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -5402190102429853762L;
        final Observer<? super R> downstream;
        final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final AtomicReference<SwitchMapMaybeObserver<R>> inner;
        static final SwitchMapMaybeObserver<Object> INNER_DISPOSED;
        Disposable upstream;
        volatile boolean done;
        volatile boolean cancelled;
        
        SwitchMapMaybeMainObserver(final Observer<? super R> downstream, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors) {
            this.downstream = downstream;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
            this.inner = new AtomicReference<SwitchMapMaybeObserver<R>>();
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
            SwitchMapMaybeObserver<R> current = this.inner.get();
            if (current != null) {
                current.dispose();
            }
            MaybeSource<? extends R> ms;
            try {
                ms = Objects.requireNonNull((MaybeSource<? extends R>)this.mapper.apply(t), "The mapper returned a null MaybeSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.dispose();
                this.inner.getAndSet((SwitchMapMaybeObserver<R>)SwitchMapMaybeMainObserver.INNER_DISPOSED);
                this.onError(ex);
                return;
            }
            final SwitchMapMaybeObserver<R> observer = new SwitchMapMaybeObserver<R>(this);
            do {
                current = this.inner.get();
                if (current == SwitchMapMaybeMainObserver.INNER_DISPOSED) {
                    return;
                }
            } while (!this.inner.compareAndSet(current, observer));
            ms.subscribe(observer);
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
            final SwitchMapMaybeObserver<R> current = this.inner.getAndSet((SwitchMapMaybeObserver<R>)SwitchMapMaybeMainObserver.INNER_DISPOSED);
            if (current != null && current != SwitchMapMaybeMainObserver.INNER_DISPOSED) {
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
        
        void innerError(final SwitchMapMaybeObserver<R> sender, final Throwable ex) {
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
        
        void innerComplete(final SwitchMapMaybeObserver<R> sender) {
            if (this.inner.compareAndSet(sender, null)) {
                this.drain();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Observer<? super R> downstream = this.downstream;
            final AtomicThrowable errors = this.errors;
            final AtomicReference<SwitchMapMaybeObserver<R>> inner = this.inner;
            while (!this.cancelled) {
                if (errors.get() != null && !this.delayErrors) {
                    errors.tryTerminateConsumer(downstream);
                    return;
                }
                final boolean d = this.done;
                final SwitchMapMaybeObserver<R> current = inner.get();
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
            INNER_DISPOSED = new SwitchMapMaybeObserver<Object>(null);
        }
        
        static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R>
        {
            private static final long serialVersionUID = 8042919737683345351L;
            final SwitchMapMaybeMainObserver<?, R> parent;
            volatile R item;
            
            SwitchMapMaybeObserver(final SwitchMapMaybeMainObserver<?, R> parent) {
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
            
            @Override
            public void onComplete() {
                this.parent.innerComplete(this);
            }
            
            void dispose() {
                DisposableHelper.dispose(this);
            }
        }
    }
}
