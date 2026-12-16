// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxRange extends Flux<Integer> implements Fuseable, SourceProducer<Integer>
{
    final long start;
    final long end;
    
    FluxRange(final int start, final int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= required but it was " + count);
        }
        final long e = start + (long)count;
        if (e - 1L > 2147483647L) {
            throw new IllegalArgumentException("start + count must be less than Integer.MAX_VALUE + 1");
        }
        this.start = start;
        this.end = e;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Integer> actual) {
        final long st = this.start;
        final long en = this.end;
        if (st == en) {
            Operators.complete(actual);
            return;
        }
        if (st + 1L == en) {
            actual.onSubscribe(Operators.scalarSubscription(actual, (int)st));
            return;
        }
        if (actual instanceof ConditionalSubscriber) {
            actual.onSubscribe(new RangeSubscriptionConditional((ConditionalSubscriber)actual, st, en));
            return;
        }
        actual.onSubscribe(new RangeSubscription(actual, st, en));
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class RangeSubscription implements InnerProducer<Integer>, SynchronousSubscription<Integer>
    {
        final CoreSubscriber<? super Integer> actual;
        final long end;
        volatile boolean cancelled;
        long index;
        volatile long requested;
        static final AtomicLongFieldUpdater<RangeSubscription> REQUESTED;
        
        RangeSubscription(final CoreSubscriber<? super Integer> actual, final long start, final long end) {
            this.actual = actual;
            this.index = start;
            this.end = end;
        }
        
        @Override
        public CoreSubscriber<? super Integer> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCap(RangeSubscription.REQUESTED, this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
        }
        
        void fastPath() {
            final long e = this.end;
            final Subscriber<? super Integer> a = this.actual;
            for (long i = this.index; i != e; ++i) {
                if (this.cancelled) {
                    return;
                }
                a.onNext((int)i);
            }
            if (this.cancelled) {
                return;
            }
            a.onComplete();
        }
        
        void slowPath(long n) {
            final Subscriber<? super Integer> a = this.actual;
            final long f = this.end;
            long e = 0L;
            long i = this.index;
            while (!this.cancelled) {
                while (e != n && i != f) {
                    a.onNext((int)i);
                    if (this.cancelled) {
                        return;
                    }
                    ++e;
                    ++i;
                }
                if (this.cancelled) {
                    return;
                }
                if (i == f) {
                    a.onComplete();
                    return;
                }
                n = this.requested;
                if (n != e) {
                    continue;
                }
                this.index = i;
                n = RangeSubscription.REQUESTED.addAndGet(this, -e);
                if (n == 0L) {
                    return;
                }
                e = 0L;
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.isEmpty();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Nullable
        @Override
        public Integer poll() {
            final long i = this.index;
            if (i == this.end) {
                return null;
            }
            this.index = i + 1L;
            return (int)i;
        }
        
        @Override
        public boolean isEmpty() {
            return this.index == this.end;
        }
        
        @Override
        public void clear() {
            this.index = this.end;
        }
        
        @Override
        public int size() {
            return (int)(this.end - this.index);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(RangeSubscription.class, "requested");
        }
    }
    
    static final class RangeSubscriptionConditional implements InnerProducer<Integer>, SynchronousSubscription<Integer>
    {
        final ConditionalSubscriber<? super Integer> actual;
        final long end;
        volatile boolean cancelled;
        long index;
        volatile long requested;
        static final AtomicLongFieldUpdater<RangeSubscriptionConditional> REQUESTED;
        
        RangeSubscriptionConditional(final ConditionalSubscriber<? super Integer> actual, final long start, final long end) {
            this.actual = actual;
            this.index = start;
            this.end = end;
        }
        
        @Override
        public CoreSubscriber<? super Integer> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && Operators.addCap(RangeSubscriptionConditional.REQUESTED, this, n) == 0L) {
                if (n == Long.MAX_VALUE) {
                    this.fastPath();
                }
                else {
                    this.slowPath(n);
                }
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
        }
        
        void fastPath() {
            final long e = this.end;
            final ConditionalSubscriber<? super Integer> a = this.actual;
            for (long i = this.index; i != e; ++i) {
                if (this.cancelled) {
                    return;
                }
                a.tryOnNext((int)i);
            }
            if (this.cancelled) {
                return;
            }
            a.onComplete();
        }
        
        void slowPath(long n) {
            final ConditionalSubscriber<? super Integer> a = this.actual;
            final long f = this.end;
            long e = 0L;
            long i = this.index;
            while (!this.cancelled) {
                while (e != n && i != f) {
                    final boolean b = a.tryOnNext((int)i);
                    if (this.cancelled) {
                        return;
                    }
                    if (b) {
                        ++e;
                    }
                    ++i;
                }
                if (this.cancelled) {
                    return;
                }
                if (i == f) {
                    a.onComplete();
                    return;
                }
                n = this.requested;
                if (n != e) {
                    continue;
                }
                this.index = i;
                n = RangeSubscriptionConditional.REQUESTED.addAndGet(this, -e);
                if (n == 0L) {
                    return;
                }
                e = 0L;
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.isEmpty();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Nullable
        @Override
        public Integer poll() {
            final long i = this.index;
            if (i == this.end) {
                return null;
            }
            this.index = i + 1L;
            return (int)i;
        }
        
        @Override
        public boolean isEmpty() {
            return this.index == this.end;
        }
        
        @Override
        public void clear() {
            this.index = this.end;
        }
        
        @Override
        public int size() {
            return (int)(this.end - this.index);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(RangeSubscriptionConditional.class, "requested");
        }
    }
}
