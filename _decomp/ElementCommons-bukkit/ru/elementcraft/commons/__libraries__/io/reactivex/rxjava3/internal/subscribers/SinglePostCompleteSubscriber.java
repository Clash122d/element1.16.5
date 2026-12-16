// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicLong;

public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements FlowableSubscriber<T>, Subscription
{
    private static final long serialVersionUID = 7917814472626990048L;
    protected final Subscriber<? super R> downstream;
    protected Subscription upstream;
    protected R value;
    protected long produced;
    static final long COMPLETE_MASK = Long.MIN_VALUE;
    static final long REQUEST_MASK = Long.MAX_VALUE;
    
    public SinglePostCompleteSubscriber(final Subscriber<? super R> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (SubscriptionHelper.validate(this.upstream, s)) {
            this.upstream = s;
            this.downstream.onSubscribe(this);
        }
    }
    
    protected final void complete(final R n) {
        final long p = this.produced;
        if (p != 0L) {
            BackpressureHelper.produced(this, p);
        }
        while (true) {
            final long r = this.get();
            if ((r & Long.MIN_VALUE) != 0x0L) {
                this.onDrop(n);
                return;
            }
            if ((r & Long.MAX_VALUE) != 0x0L) {
                this.lazySet(-9223372036854775807L);
                this.downstream.onNext(n);
                this.downstream.onComplete();
                return;
            }
            this.value = n;
            if (this.compareAndSet(0L, Long.MIN_VALUE)) {
                return;
            }
            this.value = null;
        }
    }
    
    protected void onDrop(final R n) {
    }
    
    @Override
    public final void request(final long n) {
        if (SubscriptionHelper.validate(n)) {
            while (true) {
                final long r = this.get();
                if ((r & Long.MIN_VALUE) != 0x0L) {
                    if (this.compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                        this.downstream.onNext(this.value);
                        this.downstream.onComplete();
                        break;
                    }
                    break;
                }
                else {
                    final long u = BackpressureHelper.addCap(r, n);
                    if (this.compareAndSet(r, u)) {
                        this.upstream.request(n);
                        break;
                    }
                    continue;
                }
            }
        }
    }
    
    @Override
    public void cancel() {
        this.upstream.cancel();
    }
}
