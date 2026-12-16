// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.CompletableFuture;

abstract class FlowableStageSubscriber<T> extends CompletableFuture<T> implements FlowableSubscriber<T>
{
    final AtomicReference<Subscription> upstream;
    T value;
    
    FlowableStageSubscriber() {
        this.upstream = new AtomicReference<Subscription>();
    }
    
    @Override
    public final void onSubscribe(@NonNull final Subscription s) {
        if (SubscriptionHelper.setOnce(this.upstream, s)) {
            this.afterSubscribe(s);
        }
    }
    
    protected abstract void afterSubscribe(final Subscription s);
    
    @Override
    public final void onError(final Throwable t) {
        this.clear();
        if (!this.completeExceptionally(t)) {
            RxJavaPlugins.onError(t);
        }
    }
    
    protected final void cancelUpstream() {
        SubscriptionHelper.cancel(this.upstream);
    }
    
    protected final void clear() {
        this.value = null;
        this.upstream.lazySet(SubscriptionHelper.CANCELLED);
    }
    
    @Override
    public final boolean cancel(final boolean mayInterruptIfRunning) {
        this.cancelUpstream();
        return super.cancel(mayInterruptIfRunning);
    }
    
    @Override
    public final boolean complete(final T value) {
        this.cancelUpstream();
        return super.complete(value);
    }
    
    @Override
    public final boolean completeExceptionally(final Throwable ex) {
        this.cancelUpstream();
        return super.completeExceptionally(ex);
    }
}
