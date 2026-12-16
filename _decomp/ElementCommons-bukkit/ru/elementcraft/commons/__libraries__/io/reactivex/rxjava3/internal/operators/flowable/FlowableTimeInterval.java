// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;

public final class FlowableTimeInterval<T> extends AbstractFlowableWithUpstream<T, Timed<T>>
{
    final Scheduler scheduler;
    final TimeUnit unit;
    
    public FlowableTimeInterval(final Flowable<T> source, final TimeUnit unit, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
        this.unit = unit;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super Timed<T>> s) {
        this.source.subscribe(new TimeIntervalSubscriber<Object>((Subscriber<? super Timed<? super T>>)s, this.unit, this.scheduler));
    }
    
    static final class TimeIntervalSubscriber<T> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super Timed<T>> downstream;
        final TimeUnit unit;
        final Scheduler scheduler;
        Subscription upstream;
        long lastTime;
        
        TimeIntervalSubscriber(final Subscriber<? super Timed<T>> actual, final TimeUnit unit, final Scheduler scheduler) {
            this.downstream = actual;
            this.scheduler = scheduler;
            this.unit = unit;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.lastTime = this.scheduler.now(this.unit);
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final long now = this.scheduler.now(this.unit);
            final long last = this.lastTime;
            this.lastTime = now;
            final long delta = now - last;
            this.downstream.onNext((Object)new Timed((T)t, delta, this.unit));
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
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
    }
}
