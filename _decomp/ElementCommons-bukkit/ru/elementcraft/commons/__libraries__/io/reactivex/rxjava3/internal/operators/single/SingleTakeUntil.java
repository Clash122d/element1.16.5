// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleTakeUntil<T, U> extends Single<T>
{
    final SingleSource<T> source;
    final Publisher<U> other;
    
    public SingleTakeUntil(final SingleSource<T> source, final Publisher<U> other) {
        this.source = source;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        final TakeUntilMainObserver<T> parent = new TakeUntilMainObserver<T>(observer);
        observer.onSubscribe(parent);
        this.other.subscribe(parent.other);
        this.source.subscribe(parent);
    }
    
    static final class TakeUntilMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable
    {
        private static final long serialVersionUID = -622603812305745221L;
        final SingleObserver<? super T> downstream;
        final TakeUntilOtherSubscriber other;
        
        TakeUntilMainObserver(final SingleObserver<? super T> downstream) {
            this.downstream = downstream;
            this.other = new TakeUntilOtherSubscriber(this);
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
            this.other.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.get());
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.other.dispose();
            final Disposable a = this.getAndSet(DisposableHelper.DISPOSED);
            if (a != DisposableHelper.DISPOSED) {
                this.downstream.onSuccess(value);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.other.dispose();
            Disposable a = this.get();
            if (a != DisposableHelper.DISPOSED) {
                a = this.getAndSet(DisposableHelper.DISPOSED);
                if (a != DisposableHelper.DISPOSED) {
                    this.downstream.onError(e);
                    return;
                }
            }
            RxJavaPlugins.onError(e);
        }
        
        void otherError(final Throwable e) {
            Disposable a = this.get();
            if (a != DisposableHelper.DISPOSED) {
                a = this.getAndSet(DisposableHelper.DISPOSED);
                if (a != DisposableHelper.DISPOSED) {
                    if (a != null) {
                        a.dispose();
                    }
                    this.downstream.onError(e);
                    return;
                }
            }
            RxJavaPlugins.onError(e);
        }
    }
    
    static final class TakeUntilOtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>
    {
        private static final long serialVersionUID = 5170026210238877381L;
        final TakeUntilMainObserver<?> parent;
        
        TakeUntilOtherSubscriber(final TakeUntilMainObserver<?> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final Object t) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.otherError(new CancellationException());
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.otherError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.get() != SubscriptionHelper.CANCELLED) {
                ((AtomicReference<SubscriptionHelper>)this).lazySet(SubscriptionHelper.CANCELLED);
                this.parent.otherError(new CancellationException());
            }
        }
        
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }
    }
}
