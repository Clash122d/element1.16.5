// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;

public final class FlowableRepeatUntil<T> extends AbstractFlowableWithUpstream<T, T>
{
    final BooleanSupplier until;
    
    public FlowableRepeatUntil(final Flowable<T> source, final BooleanSupplier until) {
        super(source);
        this.until = until;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        final SubscriptionArbiter sa = new SubscriptionArbiter(false);
        s.onSubscribe(sa);
        final RepeatSubscriber<T> rs = new RepeatSubscriber<T>(s, this.until, sa, (Publisher<? extends T>)this.source);
        rs.subscribeNext();
    }
    
    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -7098360935104053232L;
        final Subscriber<? super T> downstream;
        final SubscriptionArbiter sa;
        final Publisher<? extends T> source;
        final BooleanSupplier stop;
        long produced;
        
        RepeatSubscriber(final Subscriber<? super T> actual, final BooleanSupplier until, final SubscriptionArbiter sa, final Publisher<? extends T> source) {
            this.downstream = actual;
            this.sa = sa;
            this.source = source;
            this.stop = until;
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
            boolean b;
            try {
                b = this.stop.getAsBoolean();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(e);
                return;
            }
            if (b) {
                this.downstream.onComplete();
            }
            else {
                this.subscribeNext();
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
