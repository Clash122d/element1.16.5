// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableDelaySubscriptionOther<T, U> extends Flowable<T>
{
    final Publisher<? extends T> main;
    final Publisher<U> other;
    
    public FlowableDelaySubscriptionOther(final Publisher<? extends T> main, final Publisher<U> other) {
        this.main = main;
        this.other = other;
    }
    
    public void subscribeActual(final Subscriber<? super T> child) {
        final MainSubscriber<T> parent = new MainSubscriber<T>(child, this.main);
        child.onSubscribe(parent);
        this.other.subscribe(parent.other);
    }
    
    static final class MainSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 2259811067697317255L;
        final Subscriber<? super T> downstream;
        final Publisher<? extends T> main;
        final OtherSubscriber other;
        final AtomicReference<Subscription> upstream;
        
        MainSubscriber(final Subscriber<? super T> downstream, final Publisher<? extends T> main) {
            this.downstream = downstream;
            this.main = main;
            this.other = new OtherSubscriber();
            this.upstream = new AtomicReference<Subscription>();
        }
        
        void next() {
            this.main.subscribe(this);
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                SubscriptionHelper.deferredRequest(this.upstream, this, n);
            }
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.other);
            SubscriptionHelper.cancel(this.upstream);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this, s);
        }
        
        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>
        {
            private static final long serialVersionUID = -3892798459447644106L;
            
            @Override
            public void onSubscribe(final Subscription s) {
                if (SubscriptionHelper.setOnce(this, s)) {
                    s.request(Long.MAX_VALUE);
                }
            }
            
            @Override
            public void onNext(final Object t) {
                final Subscription s = this.get();
                if (s != SubscriptionHelper.CANCELLED) {
                    ((AtomicReference<SubscriptionHelper>)this).lazySet(SubscriptionHelper.CANCELLED);
                    s.cancel();
                    MainSubscriber.this.next();
                }
            }
            
            @Override
            public void onError(final Throwable t) {
                final Subscription s = this.get();
                if (s != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.downstream.onError(t);
                }
                else {
                    RxJavaPlugins.onError(t);
                }
            }
            
            @Override
            public void onComplete() {
                final Subscription s = this.get();
                if (s != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.next();
                }
            }
        }
    }
}
