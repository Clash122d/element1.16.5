// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableRangeLong extends Flowable<Long>
{
    final long start;
    final long end;
    
    public FlowableRangeLong(final long start, final long count) {
        this.start = start;
        this.end = start + count;
    }
    
    public void subscribeActual(final Subscriber<? super Long> s) {
        if (s instanceof ConditionalSubscriber) {
            s.onSubscribe(new RangeConditionalSubscription((ConditionalSubscriber)s, this.start, this.end));
        }
        else {
            s.onSubscribe(new RangeSubscription(s, this.start, this.end));
        }
    }
    
    abstract static class BaseRangeSubscription extends BasicQueueSubscription<Long>
    {
        private static final long serialVersionUID = -2252972430506210021L;
        final long end;
        long index;
        volatile boolean cancelled;
        
        BaseRangeSubscription(final long index, final long end) {
            this.index = index;
            this.end = end;
        }
        
        @Override
        public final int requestFusion(final int mode) {
            return mode & 0x1;
        }
        
        @Nullable
        @Override
        public final Long poll() {
            final long i = this.index;
            if (i == this.end) {
                return null;
            }
            this.index = i + 1L;
            return i;
        }
        
        @Override
        public final boolean isEmpty() {
            return this.index == this.end;
        }
        
        @Override
        public final void clear() {
            this.index = this.end;
        }
        
        @Override
        public final void request(final long n) {
            if (SubscriptionHelper.validate(n) && BackpressureHelper.add(this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        @Override
        public final void cancel() {
            this.cancelled = true;
        }
        
        abstract void fastPath();
        
        abstract void slowPath(final long r);
    }
    
    static final class RangeSubscription extends BaseRangeSubscription
    {
        private static final long serialVersionUID = 2587302975077663557L;
        final Subscriber<? super Long> downstream;
        
        RangeSubscription(final Subscriber<? super Long> actual, final long index, final long end) {
            super(index, end);
            this.downstream = actual;
        }
        
        @Override
        void fastPath() {
            final long f = this.end;
            final Subscriber<? super Long> a = this.downstream;
            for (long i = this.index; i != f; ++i) {
                if (this.cancelled) {
                    return;
                }
                a.onNext(i);
            }
            if (this.cancelled) {
                return;
            }
            a.onComplete();
        }
        
        @Override
        void slowPath(long r) {
            long e = 0L;
            final long f = this.end;
            long i = this.index;
            final Subscriber<? super Long> a = this.downstream;
            while (true) {
                if (e != r && i != f) {
                    if (this.cancelled) {
                        return;
                    }
                    a.onNext(i);
                    ++e;
                    ++i;
                }
                else {
                    if (i == f) {
                        if (!this.cancelled) {
                            a.onComplete();
                        }
                        return;
                    }
                    r = this.get();
                    if (e != r) {
                        continue;
                    }
                    this.index = i;
                    r = this.addAndGet(-e);
                    if (r == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
    }
    
    static final class RangeConditionalSubscription extends BaseRangeSubscription
    {
        private static final long serialVersionUID = 2587302975077663557L;
        final ConditionalSubscriber<? super Long> downstream;
        
        RangeConditionalSubscription(final ConditionalSubscriber<? super Long> actual, final long index, final long end) {
            super(index, end);
            this.downstream = actual;
        }
        
        @Override
        void fastPath() {
            final long f = this.end;
            final ConditionalSubscriber<? super Long> a = this.downstream;
            for (long i = this.index; i != f; ++i) {
                if (this.cancelled) {
                    return;
                }
                a.tryOnNext(i);
            }
            if (this.cancelled) {
                return;
            }
            a.onComplete();
        }
        
        @Override
        void slowPath(long r) {
            long e = 0L;
            final long f = this.end;
            long i = this.index;
            final ConditionalSubscriber<? super Long> a = this.downstream;
            while (true) {
                if (e != r && i != f) {
                    if (this.cancelled) {
                        return;
                    }
                    if (a.tryOnNext(i)) {
                        ++e;
                    }
                    ++i;
                }
                else {
                    if (i == f) {
                        if (!this.cancelled) {
                            a.onComplete();
                        }
                        return;
                    }
                    r = this.get();
                    if (e != r) {
                        continue;
                    }
                    this.index = i;
                    r = this.addAndGet(-e);
                    if (r == 0L) {
                        return;
                    }
                    e = 0L;
                }
            }
        }
    }
}
