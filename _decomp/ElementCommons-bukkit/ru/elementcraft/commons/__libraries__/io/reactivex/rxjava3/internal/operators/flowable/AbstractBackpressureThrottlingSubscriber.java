// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;

abstract class AbstractBackpressureThrottlingSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
{
    private static final long serialVersionUID = -5050301752721603566L;
    final Subscriber<? super R> downstream;
    Subscription upstream;
    volatile boolean done;
    Throwable error;
    volatile boolean cancelled;
    final AtomicLong requested;
    final AtomicReference<R> current;
    
    AbstractBackpressureThrottlingSubscriber(final Subscriber<? super R> downstream) {
        this.requested = new AtomicLong();
        this.current = new AtomicReference<R>();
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
    public abstract void onNext(final T t);
    
    @Override
    public void onError(final Throwable t) {
        this.error = t;
        this.done = true;
        this.drain();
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
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if (this.getAndIncrement() == 0) {
                this.current.lazySet(null);
            }
        }
    }
    
    void drain() {
        if (this.getAndIncrement() != 0) {
            return;
        }
        final Subscriber<? super R> a = this.downstream;
        int missed = 1;
        final AtomicLong r = this.requested;
        final AtomicReference<R> q = this.current;
        while (true) {
            long e;
            for (e = 0L; e != r.get(); ++e) {
                final boolean d = this.done;
                final R v = q.getAndSet(null);
                final boolean empty = v == null;
                if (this.checkTerminated(d, empty, a, q)) {
                    return;
                }
                if (empty) {
                    break;
                }
                a.onNext(v);
            }
            if (e == r.get() && this.checkTerminated(this.done, q.get() == null, a, q)) {
                return;
            }
            if (e != 0L) {
                BackpressureHelper.produced(r, e);
            }
            missed = this.addAndGet(-missed);
            if (missed == 0) {
                return;
            }
        }
    }
    
    boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final AtomicReference<R> q) {
        if (this.cancelled) {
            q.lazySet(null);
            return true;
        }
        if (d) {
            final Throwable e = this.error;
            if (e != null) {
                q.lazySet(null);
                a.onError(e);
                return true;
            }
            if (empty) {
                a.onComplete();
                return true;
            }
        }
        return false;
    }
}
