// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableTakeLastOne<T> extends AbstractFlowableWithUpstream<T, T>
{
    public FlowableTakeLastOne(final Flowable<T> source) {
        super(source);
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new TakeLastOneSubscriber<Object>((Subscriber<? super T>)s));
    }
    
    static final class TakeLastOneSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -5467847744262967226L;
        Subscription upstream;
        
        TakeLastOneSubscriber(final Subscriber<? super T> downstream) {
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
        public void onNext(final T t) {
            this.value = t;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.value = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final T v = this.value;
            if (v != null) {
                this.complete(v);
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
}
