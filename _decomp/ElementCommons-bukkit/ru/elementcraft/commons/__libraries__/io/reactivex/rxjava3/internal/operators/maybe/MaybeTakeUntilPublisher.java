// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class MaybeTakeUntilPublisher<T, U> extends AbstractMaybeWithUpstream<T, T>
{
    final Publisher<U> other;
    
    public MaybeTakeUntilPublisher(final MaybeSource<T> source, final Publisher<U> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        final TakeUntilMainMaybeObserver<T, U> parent = new TakeUntilMainMaybeObserver<T, U>(observer);
        observer.onSubscribe(parent);
        this.other.subscribe(parent.other);
        this.source.subscribe(parent);
    }
    
    static final class TakeUntilMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable
    {
        private static final long serialVersionUID = -2187421758664251153L;
        final MaybeObserver<? super T> downstream;
        final TakeUntilOtherMaybeObserver<U> other;
        
        TakeUntilMainMaybeObserver(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
            this.other = new TakeUntilOtherMaybeObserver<U>(this);
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
            SubscriptionHelper.cancel(this.other);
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
            SubscriptionHelper.cancel(this.other);
            if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onSuccess(value);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            SubscriptionHelper.cancel(this.other);
            if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            if (this.getAndSet(DisposableHelper.DISPOSED) != DisposableHelper.DISPOSED) {
                this.downstream.onComplete();
            }
        }
        
        void otherError(final Throwable e) {
            if (DisposableHelper.dispose(this)) {
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        void otherComplete() {
            if (DisposableHelper.dispose(this)) {
                this.downstream.onComplete();
            }
        }
        
        static final class TakeUntilOtherMaybeObserver<U> extends AtomicReference<Subscription> implements FlowableSubscriber<U>
        {
            private static final long serialVersionUID = -1266041316834525931L;
            final TakeUntilMainMaybeObserver<?, U> parent;
            
            TakeUntilOtherMaybeObserver(final TakeUntilMainMaybeObserver<?, U> parent) {
                this.parent = parent;
            }
            
            @Override
            public void onSubscribe(final Subscription s) {
                SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
            }
            
            @Override
            public void onNext(final Object value) {
                SubscriptionHelper.cancel(this);
                this.parent.otherComplete();
            }
            
            @Override
            public void onError(final Throwable e) {
                this.parent.otherError(e);
            }
            
            @Override
            public void onComplete() {
                this.parent.otherComplete();
            }
        }
    }
}
