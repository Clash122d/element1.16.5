// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableIgnoreElements<T> extends AbstractFlowableWithUpstream<T, T>
{
    public FlowableIgnoreElements(final Flowable<T> source) {
        super(source);
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> t) {
        this.source.subscribe(new IgnoreElementsSubscriber<Object>((Subscriber<? super T>)t));
    }
    
    static final class IgnoreElementsSubscriber<T> implements FlowableSubscriber<T>, QueueSubscription<T>
    {
        final Subscriber<? super T> downstream;
        Subscription upstream;
        
        IgnoreElementsSubscriber(final Subscriber<? super T> downstream) {
            this.downstream = downstream;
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
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public boolean offer(final T e) {
            throw new UnsupportedOperationException("Should not be called!");
        }
        
        @Override
        public boolean offer(final T v1, final T v2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
        
        @Nullable
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public void clear() {
        }
        
        @Override
        public void request(final long n) {
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
        
        @Override
        public int requestFusion(final int mode) {
            return mode & 0x2;
        }
    }
}
