// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;

public final class AsyncSubscription extends AtomicLong implements Subscription, Disposable
{
    private static final long serialVersionUID = 7028635084060361255L;
    final AtomicReference<Subscription> actual;
    final AtomicReference<Disposable> resource;
    
    public AsyncSubscription() {
        this.resource = new AtomicReference<Disposable>();
        this.actual = new AtomicReference<Subscription>();
    }
    
    public AsyncSubscription(final Disposable resource) {
        this();
        this.resource.lazySet(resource);
    }
    
    @Override
    public void request(final long n) {
        SubscriptionHelper.deferredRequest(this.actual, this, n);
    }
    
    @Override
    public void cancel() {
        this.dispose();
    }
    
    @Override
    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }
    
    @Override
    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }
    
    public boolean setResource(final Disposable r) {
        return DisposableHelper.set(this.resource, r);
    }
    
    public boolean replaceResource(final Disposable r) {
        return DisposableHelper.replace(this.resource, r);
    }
    
    public void setSubscription(final Subscription s) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, s);
    }
}
