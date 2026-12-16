// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableTake<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long n;
    
    public FlowableTake(final Flowable<T> source, final long n) {
        super(source);
        this.n = n;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new TakeSubscriber<Object>((Subscriber<? super T>)s, this.n));
    }
    
    static final class TakeSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 2288246011222124525L;
        final Subscriber<? super T> downstream;
        long remaining;
        Subscription upstream;
        
        TakeSubscriber(final Subscriber<? super T> actual, final long remaining) {
            this.downstream = actual;
            this.lazySet(this.remaining = remaining);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                if (this.remaining == 0L) {
                    s.cancel();
                    EmptySubscription.complete(this.downstream);
                }
                else {
                    this.upstream = s;
                    this.downstream.onSubscribe(this);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            long r = this.remaining;
            if (r > 0L) {
                r = (this.remaining = r - 1L);
                this.downstream.onNext(t);
                if (r == 0L) {
                    this.upstream.cancel();
                    this.downstream.onComplete();
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.remaining > 0L) {
                this.remaining = 0L;
                this.downstream.onError(t);
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.remaining > 0L) {
                this.remaining = 0L;
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                while (true) {
                    final long r = this.get();
                    if (r == 0L) {
                        break;
                    }
                    final long toRequest = Math.min(r, n);
                    final long u = r - toRequest;
                    if (this.compareAndSet(r, u)) {
                        this.upstream.request(toRequest);
                        break;
                    }
                }
            }
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
        }
    }
}
