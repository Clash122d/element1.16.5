// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.EndConsumerHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.ListCompositeDisposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public abstract class ResourceSubscriber<T> implements FlowableSubscriber<T>, Disposable
{
    private final AtomicReference<Subscription> upstream;
    private final ListCompositeDisposable resources;
    private final AtomicLong missedRequested;
    
    public ResourceSubscriber() {
        this.upstream = new AtomicReference<Subscription>();
        this.resources = new ListCompositeDisposable();
        this.missedRequested = new AtomicLong();
    }
    
    public final void add(final Disposable resource) {
        Objects.requireNonNull(resource, "resource is null");
        this.resources.add(resource);
    }
    
    @Override
    public final void onSubscribe(final Subscription s) {
        if (EndConsumerHelper.setOnce(this.upstream, s, this.getClass())) {
            final long r = this.missedRequested.getAndSet(0L);
            if (r != 0L) {
                s.request(r);
            }
            this.onStart();
        }
    }
    
    protected void onStart() {
        this.request(Long.MAX_VALUE);
    }
    
    protected final void request(final long n) {
        SubscriptionHelper.deferredRequest(this.upstream, this.missedRequested, n);
    }
    
    @Override
    public final void dispose() {
        if (SubscriptionHelper.cancel(this.upstream)) {
            this.resources.dispose();
        }
    }
    
    @Override
    public final boolean isDisposed() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }
}
