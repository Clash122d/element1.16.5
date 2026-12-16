// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableTakeLast<T> extends AbstractFlowableWithUpstream<T, T>
{
    final int count;
    
    public FlowableTakeLast(final Flowable<T> source, final int count) {
        super(source);
        this.count = count;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new TakeLastSubscriber<Object>((Subscriber<? super T>)s, this.count));
    }
    
    static final class TakeLastSubscriber<T> extends ArrayDeque<T> implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 7240042530241604978L;
        final Subscriber<? super T> downstream;
        final int count;
        Subscription upstream;
        volatile boolean done;
        volatile boolean cancelled;
        final AtomicLong requested;
        final AtomicInteger wip;
        
        TakeLastSubscriber(final Subscriber<? super T> actual, final int count) {
            this.requested = new AtomicLong();
            this.wip = new AtomicInteger();
            this.downstream = actual;
            this.count = count;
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
            if (this.count == this.size()) {
                this.poll();
            }
            this.offer(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
        }
        
        void drain() {
            if (this.wip.getAndIncrement() == 0) {
                final Subscriber<? super T> a = this.downstream;
                long r = this.requested.get();
                while (!this.cancelled) {
                    if (this.done) {
                        long e;
                        for (e = 0L; e != r; ++e) {
                            if (this.cancelled) {
                                return;
                            }
                            final T v = this.poll();
                            if (v == null) {
                                a.onComplete();
                                return;
                            }
                            a.onNext(v);
                        }
                        if (this.isEmpty()) {
                            a.onComplete();
                            return;
                        }
                        if (e != 0L) {
                            r = BackpressureHelper.produced(this.requested, e);
                        }
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }
}
