// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class FlowableUnsubscribeOn<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Scheduler scheduler;
    
    public FlowableUnsubscribeOn(final Flowable<T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new UnsubscribeSubscriber<Object>((Subscriber<? super T>)s, this.scheduler));
    }
    
    static final class UnsubscribeSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 1015244841293359600L;
        final Subscriber<? super T> downstream;
        final Scheduler scheduler;
        Subscription upstream;
        
        UnsubscribeSubscriber(final Subscriber<? super T> actual, final Scheduler scheduler) {
            this.downstream = actual;
            this.scheduler = scheduler;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.get()) {
                this.downstream.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.get()) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.get()) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            if (this.compareAndSet(false, true)) {
                this.scheduler.scheduleDirect(new Cancellation());
            }
        }
        
        final class Cancellation implements Runnable
        {
            @Override
            public void run() {
                UnsubscribeSubscriber.this.upstream.cancel();
            }
        }
    }
}
