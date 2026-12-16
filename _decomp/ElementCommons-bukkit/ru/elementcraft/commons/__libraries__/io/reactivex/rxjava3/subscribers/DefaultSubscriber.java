// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.EndConsumerHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public abstract class DefaultSubscriber<T> implements FlowableSubscriber<T>
{
    Subscription upstream;
    
    @Override
    public final void onSubscribe(final Subscription s) {
        if (EndConsumerHelper.validate(this.upstream, s, this.getClass())) {
            this.upstream = s;
            this.onStart();
        }
    }
    
    protected final void request(final long n) {
        final Subscription s = this.upstream;
        if (s != null) {
            s.request(n);
        }
    }
    
    protected final void cancel() {
        final Subscription s = this.upstream;
        this.upstream = SubscriptionHelper.CANCELLED;
        s.cancel();
    }
    
    protected void onStart() {
        this.request(Long.MAX_VALUE);
    }
}
