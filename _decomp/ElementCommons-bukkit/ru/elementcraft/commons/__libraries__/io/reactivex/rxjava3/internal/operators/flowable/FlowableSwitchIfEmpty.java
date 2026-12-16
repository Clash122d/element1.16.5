// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public final class FlowableSwitchIfEmpty<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Publisher<? extends T> other;
    
    public FlowableSwitchIfEmpty(final Flowable<T> source, final Publisher<? extends T> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final SwitchIfEmptySubscriber<T> parent = new SwitchIfEmptySubscriber<T>(s, this.other);
        s.onSubscribe(parent.arbiter);
        this.source.subscribe((FlowableSubscriber<? super T>)parent);
    }
    
    static final class SwitchIfEmptySubscriber<T> implements FlowableSubscriber<T>
    {
        final Subscriber<? super T> downstream;
        final Publisher<? extends T> other;
        final SubscriptionArbiter arbiter;
        boolean empty;
        
        SwitchIfEmptySubscriber(final Subscriber<? super T> actual, final Publisher<? extends T> other) {
            this.downstream = actual;
            this.other = other;
            this.empty = true;
            this.arbiter = new SubscriptionArbiter(false);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.arbiter.setSubscription(s);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.empty) {
                this.empty = false;
            }
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.empty) {
                this.empty = false;
                this.other.subscribe(this);
            }
            else {
                this.downstream.onComplete();
            }
        }
    }
}
