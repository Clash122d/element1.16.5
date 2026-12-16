// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableSkip<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long n;
    
    public FlowableSkip(final Flowable<T> source, final long n) {
        super(source);
        this.n = n;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new SkipSubscriber<Object>((Subscriber<? super T>)s, this.n));
    }
    
    static final class SkipSubscriber<T> implements FlowableSubscriber<T>, Subscription
    {
        final Subscriber<? super T> downstream;
        long remaining;
        Subscription upstream;
        
        SkipSubscriber(final Subscriber<? super T> actual, final long n) {
            this.downstream = actual;
            this.remaining = n;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                final long n = this.remaining;
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(n);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.remaining != 0L) {
                --this.remaining;
            }
            else {
                this.downstream.onNext(t);
            }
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
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
    }
}
