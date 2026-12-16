// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;

public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements FlowableSubscriber<T>
{
    private static final long serialVersionUID = 2984505488220891551L;
    protected Subscription upstream;
    protected boolean hasValue;
    
    public DeferredScalarSubscriber(final Subscriber<? super R> downstream) {
        super(downstream);
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (SubscriptionHelper.validate(this.upstream, s)) {
            this.upstream = s;
            this.downstream.onSubscribe(this);
            s.request(Long.MAX_VALUE);
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        this.value = null;
        this.downstream.onError(t);
    }
    
    @Override
    public void onComplete() {
        if (this.hasValue) {
            this.complete((R)this.value);
        }
        else {
            this.downstream.onComplete();
        }
    }
    
    @Override
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }
}
