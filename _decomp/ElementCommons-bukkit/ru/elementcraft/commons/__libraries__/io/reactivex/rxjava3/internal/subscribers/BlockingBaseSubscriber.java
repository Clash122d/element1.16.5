// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BlockingHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.CountDownLatch;

public abstract class BlockingBaseSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T>
{
    T value;
    Throwable error;
    Subscription upstream;
    volatile boolean cancelled;
    
    public BlockingBaseSubscriber() {
        super(1);
    }
    
    @Override
    public final void onSubscribe(final Subscription s) {
        if (SubscriptionHelper.validate(this.upstream, s)) {
            this.upstream = s;
            if (!this.cancelled) {
                s.request(Long.MAX_VALUE);
                if (this.cancelled) {
                    this.upstream = SubscriptionHelper.CANCELLED;
                    s.cancel();
                }
            }
        }
    }
    
    @Override
    public final void onComplete() {
        this.countDown();
    }
    
    public final T blockingGet() {
        if (this.getCount() != 0L) {
            try {
                BlockingHelper.verifyNonBlocking();
                this.await();
            }
            catch (final InterruptedException ex) {
                final Subscription s = this.upstream;
                this.upstream = SubscriptionHelper.CANCELLED;
                if (s != null) {
                    s.cancel();
                }
                throw ExceptionHelper.wrapOrThrow(ex);
            }
        }
        final Throwable e = this.error;
        if (e != null) {
            throw ExceptionHelper.wrapOrThrow(e);
        }
        return this.value;
    }
}
