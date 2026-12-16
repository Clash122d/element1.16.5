// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class FlowableDelay<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long delay;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean delayError;
    
    public FlowableDelay(final Flowable<T> source, final long delay, final TimeUnit unit, final Scheduler scheduler, final boolean delayError) {
        super(source);
        this.delay = delay;
        this.unit = unit;
        this.scheduler = scheduler;
        this.delayError = delayError;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> t) {
        Subscriber<? super T> downstream;
        if (this.delayError) {
            downstream = t;
        }
        else {
            downstream = new SerializedSubscriber<Object>(t);
        }
        final Scheduler.Worker w = this.scheduler.createWorker();
        this.source.subscribe(new DelaySubscriber<Object>((Subscriber<? super T>)downstream, this.delay, this.unit, w, this.delayError));
    }
    
    static final class DelaySubscriber<T> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super T> downstream;
        final long delay;
        final TimeUnit unit;
        final Scheduler.Worker w;
        final boolean delayError;
        Subscription upstream;
        
        DelaySubscriber(final Subscriber<? super T> actual, final long delay, final TimeUnit unit, final Scheduler.Worker w, final boolean delayError) {
            this.downstream = actual;
            this.delay = delay;
            this.unit = unit;
            this.w = w;
            this.delayError = delayError;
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
            this.w.schedule(new OnNext(t), this.delay, this.unit);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.w.schedule(new OnError(t), this.delayError ? this.delay : 0L, this.unit);
        }
        
        @Override
        public void onComplete() {
            this.w.schedule(new OnComplete(), this.delay, this.unit);
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
            this.w.dispose();
        }
        
        final class OnNext implements Runnable
        {
            private final T t;
            
            OnNext(final T t) {
                this.t = t;
            }
            
            @Override
            public void run() {
                DelaySubscriber.this.downstream.onNext(this.t);
            }
        }
        
        final class OnError implements Runnable
        {
            private final Throwable t;
            
            OnError(final Throwable t) {
                this.t = t;
            }
            
            @Override
            public void run() {
                try {
                    DelaySubscriber.this.downstream.onError(this.t);
                }
                finally {
                    DelaySubscriber.this.w.dispose();
                }
            }
        }
        
        final class OnComplete implements Runnable
        {
            @Override
            public void run() {
                try {
                    DelaySubscriber.this.downstream.onComplete();
                }
                finally {
                    DelaySubscriber.this.w.dispose();
                }
            }
        }
    }
}
