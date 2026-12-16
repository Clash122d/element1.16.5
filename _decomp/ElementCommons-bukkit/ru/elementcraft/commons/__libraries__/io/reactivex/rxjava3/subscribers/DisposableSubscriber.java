// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.EndConsumerHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public abstract class DisposableSubscriber<T> implements FlowableSubscriber<T>, Disposable
{
    final AtomicReference<Subscription> upstream;
    
    public DisposableSubscriber() {
        this.upstream = new AtomicReference<Subscription>();
    }
    
    @Override
    public final void onSubscribe(final Subscription s) {
        if (EndConsumerHelper.setOnce(this.upstream, s, this.getClass())) {
            this.onStart();
        }
    }
    
    protected void onStart() {
        this.upstream.get().request(Long.MAX_VALUE);
    }
    
    protected final void request(final long n) {
        this.upstream.get().request(n);
    }
    
    protected final void cancel() {
        this.dispose();
    }
    
    @Override
    public final boolean isDisposed() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }
    
    @Override
    public final void dispose() {
        SubscriptionHelper.cancel(this.upstream);
    }
}
