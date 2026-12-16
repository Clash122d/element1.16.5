// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableRepeat<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long count;
    
    public FlowableRepeat(final Flowable<T> source, final long count) {
        super(source);
        this.count = count;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        final SubscriptionArbiter sa = new SubscriptionArbiter(false);
        s.onSubscribe(sa);
        final RepeatSubscriber<T> rs = new RepeatSubscriber<T>(s, (this.count != Long.MAX_VALUE) ? (this.count - 1L) : Long.MAX_VALUE, sa, (Publisher<? extends T>)this.source);
        rs.subscribeNext();
    }
    
    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -7098360935104053232L;
        final Subscriber<? super T> downstream;
        final SubscriptionArbiter sa;
        final Publisher<? extends T> source;
        long remaining;
        long produced;
        
        RepeatSubscriber(final Subscriber<? super T> actual, final long count, final SubscriptionArbiter sa, final Publisher<? extends T> source) {
            this.downstream = actual;
            this.sa = sa;
            this.source = source;
            this.remaining = count;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.sa.setSubscription(s);
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final long r = this.remaining;
            if (r != Long.MAX_VALUE) {
                this.remaining = r - 1L;
            }
            if (r != 0L) {
                this.subscribeNext();
            }
            else {
                this.downstream.onComplete();
            }
        }
        
        void subscribeNext() {
            if (this.getAndIncrement() == 0) {
                int missed = 1;
                while (!this.sa.isCancelled()) {
                    final long p = this.produced;
                    if (p != 0L) {
                        this.produced = 0L;
                        this.sa.produced(p);
                    }
                    this.source.subscribe(this);
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                }
            }
        }
    }
}
