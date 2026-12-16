// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicBoolean;

public final class BooleanSubscription extends AtomicBoolean implements Subscription
{
    private static final long serialVersionUID = -8127758972444290902L;
    
    @Override
    public void request(final long n) {
        SubscriptionHelper.validate(n);
    }
    
    @Override
    public void cancel() {
        this.lazySet(true);
    }
    
    public boolean isCancelled() {
        return this.get();
    }
    
    @Override
    public String toString() {
        return "BooleanSubscription(cancelled=" + this.get() + ")";
    }
}
