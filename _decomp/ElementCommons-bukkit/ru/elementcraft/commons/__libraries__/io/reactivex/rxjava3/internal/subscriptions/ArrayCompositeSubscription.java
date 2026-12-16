// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ArrayCompositeSubscription extends AtomicReferenceArray<Subscription> implements Disposable
{
    private static final long serialVersionUID = 2746389416410565408L;
    
    public ArrayCompositeSubscription(final int capacity) {
        super(capacity);
    }
    
    public boolean setResource(final int index, final Subscription resource) {
        while (true) {
            final Subscription o = this.get(index);
            if (o == SubscriptionHelper.CANCELLED) {
                if (resource != null) {
                    resource.cancel();
                }
                return false;
            }
            if (this.compareAndSet(index, o, resource)) {
                if (o != null) {
                    o.cancel();
                }
                return true;
            }
        }
    }
    
    public Subscription replaceResource(final int index, final Subscription resource) {
        while (true) {
            final Subscription o = this.get(index);
            if (o == SubscriptionHelper.CANCELLED) {
                if (resource != null) {
                    resource.cancel();
                }
                return null;
            }
            if (this.compareAndSet(index, o, resource)) {
                return o;
            }
        }
    }
    
    @Override
    public void dispose() {
        if (this.get(0) != SubscriptionHelper.CANCELLED) {
            for (int s = this.length(), i = 0; i < s; ++i) {
                Subscription o = this.get(i);
                if (o != SubscriptionHelper.CANCELLED) {
                    o = ((AtomicReferenceArray<SubscriptionHelper>)this).getAndSet(i, SubscriptionHelper.CANCELLED);
                    if (o != SubscriptionHelper.CANCELLED && o != null) {
                        o.cancel();
                    }
                }
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.get(0) == SubscriptionHelper.CANCELLED;
    }
}
