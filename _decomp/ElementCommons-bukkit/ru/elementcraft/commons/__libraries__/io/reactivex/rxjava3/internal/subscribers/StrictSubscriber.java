// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;

public class StrictSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
{
    private static final long serialVersionUID = -4945028590049415624L;
    final Subscriber<? super T> downstream;
    final AtomicThrowable error;
    final AtomicLong requested;
    final AtomicReference<Subscription> upstream;
    final AtomicBoolean once;
    volatile boolean done;
    
    public StrictSubscriber(final Subscriber<? super T> downstream) {
        this.downstream = downstream;
        this.error = new AtomicThrowable();
        this.requested = new AtomicLong();
        this.upstream = new AtomicReference<Subscription>();
        this.once = new AtomicBoolean();
    }
    
    @Override
    public void request(final long n) {
        if (n <= 0L) {
            this.cancel();
            this.onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + n));
        }
        else {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, n);
        }
    }
    
    @Override
    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        else {
            s.cancel();
            this.cancel();
            this.onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }
    
    @Override
    public void onNext(final T t) {
        HalfSerializer.onNext(this.downstream, t, this, this.error);
    }
    
    @Override
    public void onError(final Throwable t) {
        this.done = true;
        HalfSerializer.onError(this.downstream, t, this, this.error);
    }
    
    @Override
    public void onComplete() {
        this.done = true;
        HalfSerializer.onComplete(this.downstream, this, this.error);
    }
}
