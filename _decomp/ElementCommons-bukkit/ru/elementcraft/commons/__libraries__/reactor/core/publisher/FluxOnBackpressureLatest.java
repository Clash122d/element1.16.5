// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxOnBackpressureLatest<T> extends InternalFluxOperator<T, T>
{
    FluxOnBackpressureLatest(final Flux<? extends T> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new LatestSubscriber<Object>(actual);
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class LatestSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        volatile long requested;
        static final AtomicLongFieldUpdater<LatestSubscriber> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<LatestSubscriber> WIP;
        Subscription s;
        Throwable error;
        volatile boolean done;
        volatile boolean cancelled;
        volatile T value;
        static final AtomicReferenceFieldUpdater<LatestSubscriber, Object> VALUE;
        
        LatestSubscriber(final CoreSubscriber<? super T> actual) {
            this.actual = actual;
            this.ctx = actual.currentContext();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(LatestSubscriber.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.s.cancel();
                if (LatestSubscriber.WIP.getAndIncrement(this) == 0) {
                    final Object toDiscard = LatestSubscriber.VALUE.getAndSet(this, null);
                    if (toDiscard != null) {
                        Operators.onDiscard(toDiscard, this.ctx);
                    }
                }
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final Object toDiscard = LatestSubscriber.VALUE.getAndSet(this, t);
            if (toDiscard != null) {
                Operators.onDiscard(toDiscard, this.ctx);
            }
            this.drain();
        }
        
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
        
        void drain() {
            if (LatestSubscriber.WIP.getAndIncrement(this) != 0) {
                return;
            }
            final Subscriber<? super T> a = this.actual;
            int missed = 1;
            while (!this.checkTerminated(this.done, this.value == null, a)) {
                long r;
                long e;
                for (r = this.requested, e = 0L; r != e; ++e) {
                    final boolean d = this.done;
                    final T v = (T)LatestSubscriber.VALUE.getAndSet(this, null);
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                }
                if (r == e && this.checkTerminated(this.done, this.value == null, a)) {
                    return;
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    Operators.produced(LatestSubscriber.REQUESTED, this, e);
                }
                missed = LatestSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<? super T> a) {
            if (this.cancelled) {
                final Object toDiscard = LatestSubscriber.VALUE.getAndSet(this, null);
                if (toDiscard != null) {
                    Operators.onDiscard(toDiscard, this.ctx);
                }
                return true;
            }
            if (d) {
                final Throwable e = this.error;
                if (e != null) {
                    final Object toDiscard2 = LatestSubscriber.VALUE.getAndSet(this, null);
                    if (toDiscard2 != null) {
                        Operators.onDiscard(toDiscard2, this.ctx);
                    }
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
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.value != null) ? 1 : 0;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(LatestSubscriber.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(LatestSubscriber.class, "wip");
            VALUE = AtomicReferenceFieldUpdater.newUpdater(LatestSubscriber.class, Object.class, "value");
        }
    }
}
