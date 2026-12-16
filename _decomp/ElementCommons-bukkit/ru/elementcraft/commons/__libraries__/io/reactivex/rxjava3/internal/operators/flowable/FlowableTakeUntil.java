// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableTakeUntil<T, U> extends AbstractFlowableWithUpstream<T, T>
{
    final Publisher<? extends U> other;
    
    public FlowableTakeUntil(final Flowable<T> source, final Publisher<? extends U> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> child) {
        final TakeUntilMainSubscriber<T> parent = new TakeUntilMainSubscriber<T>(child);
        child.onSubscribe(parent);
        this.other.subscribe(parent.other);
        this.source.subscribe(parent);
    }
    
    static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -4945480365982832967L;
        final Subscriber<? super T> downstream;
        final AtomicLong requested;
        final AtomicReference<Subscription> upstream;
        final AtomicThrowable error;
        final OtherSubscriber other;
        
        TakeUntilMainSubscriber(final Subscriber<? super T> downstream) {
            this.downstream = downstream;
            this.requested = new AtomicLong();
            this.upstream = new AtomicReference<Subscription>();
            this.other = new OtherSubscriber();
            this.error = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        
        @Override
        public void onNext(final T t) {
            HalfSerializer.onNext(this.downstream, t, this, this.error);
        }
        
        @Override
        public void onError(final Throwable t) {
            SubscriptionHelper.cancel(this.other);
            HalfSerializer.onError(this.downstream, t, this, this.error);
        }
        
        @Override
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            HalfSerializer.onComplete(this.downstream, this, this.error);
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, n);
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            SubscriptionHelper.cancel(this.other);
        }
        
        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>
        {
            private static final long serialVersionUID = -3592821756711087922L;
            
            @Override
            public void onSubscribe(final Subscription s) {
                SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
            }
            
            @Override
            public void onNext(final Object t) {
                SubscriptionHelper.cancel(this);
                this.onComplete();
            }
            
            @Override
            public void onError(final Throwable t) {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                HalfSerializer.onError(TakeUntilMainSubscriber.this.downstream, t, TakeUntilMainSubscriber.this, TakeUntilMainSubscriber.this.error);
            }
            
            @Override
            public void onComplete() {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                HalfSerializer.onComplete(TakeUntilMainSubscriber.this.downstream, TakeUntilMainSubscriber.this, TakeUntilMainSubscriber.this.error);
            }
        }
    }
}
