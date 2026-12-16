// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.EmptyComponent;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableDetach<T> extends AbstractFlowableWithUpstream<T, T>
{
    public FlowableDetach(final Flowable<T> source) {
        super(source);
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new DetachSubscriber<Object>((Subscriber<? super T>)s));
    }
    
    static final class DetachSubscriber<T> implements FlowableSubscriber<T>, Subscription
    {
        Subscriber<? super T> downstream;
        Subscription upstream;
        
        DetachSubscriber(final Subscriber<? super T> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            final Subscription s = this.upstream;
            this.upstream = EmptyComponent.INSTANCE;
            this.downstream = EmptyComponent.asSubscriber();
            s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            final Subscriber<? super T> a = this.downstream;
            this.upstream = EmptyComponent.INSTANCE;
            this.downstream = EmptyComponent.asSubscriber();
            a.onError(t);
        }
        
        @Override
        public void onComplete() {
            final Subscriber<? super T> a = this.downstream;
            this.upstream = EmptyComponent.INSTANCE;
            this.downstream = EmptyComponent.asSubscriber();
            a.onComplete();
        }
    }
}
