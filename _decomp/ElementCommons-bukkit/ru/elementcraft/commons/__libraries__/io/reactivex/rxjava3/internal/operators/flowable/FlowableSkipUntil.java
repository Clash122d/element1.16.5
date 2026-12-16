// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableSkipUntil<T, U> extends AbstractFlowableWithUpstream<T, T>
{
    final Publisher<U> other;
    
    public FlowableSkipUntil(final Flowable<T> source, final Publisher<U> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> child) {
        final SkipUntilMainSubscriber<T> parent = new SkipUntilMainSubscriber<T>(child);
        child.onSubscribe(parent);
        this.other.subscribe(parent.other);
        this.source.subscribe(parent);
    }
    
    static final class SkipUntilMainSubscriber<T> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -6270983465606289181L;
        final Subscriber<? super T> downstream;
        final AtomicReference<Subscription> upstream;
        final AtomicLong requested;
        final OtherSubscriber other;
        final AtomicThrowable error;
        volatile boolean gate;
        
        SkipUntilMainSubscriber(final Subscriber<? super T> downstream) {
            this.downstream = downstream;
            this.upstream = new AtomicReference<Subscription>();
            this.requested = new AtomicLong();
            this.other = new OtherSubscriber();
            this.error = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.upstream.get().request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.gate) {
                HalfSerializer.onNext(this.downstream, t, this, this.error);
                return true;
            }
            return false;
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
            private static final long serialVersionUID = -5592042965931999169L;
            
            @Override
            public void onSubscribe(final Subscription s) {
                SubscriptionHelper.setOnce(this, s, Long.MAX_VALUE);
            }
            
            @Override
            public void onNext(final Object t) {
                SkipUntilMainSubscriber.this.gate = true;
                this.get().cancel();
            }
            
            @Override
            public void onError(final Throwable t) {
                SubscriptionHelper.cancel(SkipUntilMainSubscriber.this.upstream);
                HalfSerializer.onError(SkipUntilMainSubscriber.this.downstream, t, SkipUntilMainSubscriber.this, SkipUntilMainSubscriber.this.error);
            }
            
            @Override
            public void onComplete() {
                SkipUntilMainSubscriber.this.gate = true;
            }
        }
    }
}
