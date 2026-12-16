// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.QueueDrainHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class InnerQueuedSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription
{
    private static final long serialVersionUID = 22876611072430776L;
    final InnerQueuedSubscriberSupport<T> parent;
    final int prefetch;
    final int limit;
    volatile SimpleQueue<T> queue;
    volatile boolean done;
    long produced;
    int fusionMode;
    
    public InnerQueuedSubscriber(final InnerQueuedSubscriberSupport<T> parent, final int prefetch) {
        this.parent = parent;
        this.prefetch = prefetch;
        this.limit = prefetch - (prefetch >> 2);
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (SubscriptionHelper.setOnce(this, s)) {
            if (s instanceof QueueSubscription) {
                final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                final int m = qs.requestFusion(3);
                if (m == 1) {
                    this.fusionMode = m;
                    this.queue = qs;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (m == 2) {
                    this.fusionMode = m;
                    this.queue = qs;
                    QueueDrainHelper.request(s, this.prefetch);
                    return;
                }
            }
            this.queue = QueueDrainHelper.createQueue(this.prefetch);
            QueueDrainHelper.request(s, this.prefetch);
        }
    }
    
    @Override
    public void onNext(final T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        }
        else {
            this.parent.drain();
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        this.parent.innerError(this, t);
    }
    
    @Override
    public void onComplete() {
        this.parent.innerComplete(this);
    }
    
    @Override
    public void request(final long n) {
        if (this.fusionMode != 1) {
            final long p = this.produced + n;
            if (p >= this.limit) {
                this.produced = 0L;
                this.get().request(p);
            }
            else {
                this.produced = p;
            }
        }
    }
    
    @Override
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }
    
    public boolean isDone() {
        return this.done;
    }
    
    public void setDone() {
        this.done = true;
    }
    
    public SimpleQueue<T> queue() {
        return this.queue;
    }
}
