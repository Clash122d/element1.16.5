// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class FlowableSwitchMapCompletable<T> extends Completable
{
    final Flowable<T> source;
    final Function<? super T, ? extends CompletableSource> mapper;
    final boolean delayErrors;
    
    public FlowableSwitchMapCompletable(final Flowable<T> source, final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new SwitchMapCompletableObserver<Object>(observer, this.mapper, this.delayErrors));
    }
    
    static final class SwitchMapCompletableObserver<T> implements FlowableSubscriber<T>, Disposable
    {
        final CompletableObserver downstream;
        final Function<? super T, ? extends CompletableSource> mapper;
        final boolean delayErrors;
        final AtomicThrowable errors;
        final AtomicReference<SwitchMapInnerObserver> inner;
        static final SwitchMapInnerObserver INNER_DISPOSED;
        volatile boolean done;
        Subscription upstream;
        
        SwitchMapCompletableObserver(final CompletableObserver downstream, final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors) {
            this.downstream = downstream;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
            this.inner = new AtomicReference<SwitchMapInnerObserver>();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            CompletableSource c;
            try {
                c = Objects.requireNonNull((CompletableSource)this.mapper.apply(t), "The mapper returned a null CompletableSource");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            final SwitchMapInnerObserver o = new SwitchMapInnerObserver(this);
            while (true) {
                final SwitchMapInnerObserver current = this.inner.get();
                if (current == SwitchMapCompletableObserver.INNER_DISPOSED) {
                    break;
                }
                if (this.inner.compareAndSet(current, o)) {
                    if (current != null) {
                        current.dispose();
                    }
                    c.subscribe(o);
                    break;
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                if (this.delayErrors) {
                    this.onComplete();
                }
                else {
                    this.disposeInner();
                    this.errors.tryTerminateConsumer(this.downstream);
                }
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            if (this.inner.get() == null) {
                this.errors.tryTerminateConsumer(this.downstream);
            }
        }
        
        void disposeInner() {
            final SwitchMapInnerObserver o = this.inner.getAndSet(SwitchMapCompletableObserver.INNER_DISPOSED);
            if (o != null && o != SwitchMapCompletableObserver.INNER_DISPOSED) {
                o.dispose();
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.cancel();
            this.disposeInner();
            this.errors.tryTerminateAndReport();
        }
        
        @Override
        public boolean isDisposed() {
            return this.inner.get() == SwitchMapCompletableObserver.INNER_DISPOSED;
        }
        
        void innerError(final SwitchMapInnerObserver sender, final Throwable error) {
            if (this.inner.compareAndSet(sender, null)) {
                if (this.errors.tryAddThrowableOrReport(error)) {
                    if (this.delayErrors) {
                        if (this.done) {
                            this.errors.tryTerminateConsumer(this.downstream);
                        }
                    }
                    else {
                        this.upstream.cancel();
                        this.disposeInner();
                        this.errors.tryTerminateConsumer(this.downstream);
                    }
                }
            }
            else {
                RxJavaPlugins.onError(error);
            }
        }
        
        void innerComplete(final SwitchMapInnerObserver sender) {
            if (this.inner.compareAndSet(sender, null) && this.done) {
                this.errors.tryTerminateConsumer(this.downstream);
            }
        }
        
        static {
            INNER_DISPOSED = new SwitchMapInnerObserver(null);
        }
        
        static final class SwitchMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver
        {
            private static final long serialVersionUID = -8003404460084760287L;
            final SwitchMapCompletableObserver<?> parent;
            
            SwitchMapInnerObserver(final SwitchMapCompletableObserver<?> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Disposable d) {
                DisposableHelper.setOnce(this, d);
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
