// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockingSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription
{
    private static final long serialVersionUID = -4875965440900746268L;
    public static final Object TERMINATED;
    final Queue<Object> queue;
    
    public BlockingSubscriber(final Queue<Object> queue) {
        this.queue = queue;
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (SubscriptionHelper.setOnce(this, s)) {
            this.queue.offer(NotificationLite.subscription(this));
        }
    }
    
    @Override
    public void onNext(final T t) {
        this.queue.offer(NotificationLite.next(t));
    }
    
    @Override
    public void onError(final Throwable t) {
        this.queue.offer(NotificationLite.error(t));
    }
    
    @Override
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }
    
    @Override
    public void request(final long n) {
        this.get().request(n);
    }
    
    @Override
    public void cancel() {
        if (SubscriptionHelper.cancel(this)) {
            this.queue.offer(BlockingSubscriber.TERMINATED);
        }
    }
    
    public boolean isCancelled() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }
    
    static {
        TERMINATED = new Object();
    }
}
