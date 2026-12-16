// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxOnBackpressureBuffer<O> extends InternalFluxOperator<O, O> implements Fuseable
{
    final Consumer<? super O> onOverflow;
    final int bufferSize;
    final boolean unbounded;
    
    FluxOnBackpressureBuffer(final Flux<? extends O> source, final int bufferSize, final boolean unbounded, @Nullable final Consumer<? super O> onOverflow) {
        super(source);
        if (bufferSize < 1) {
            throw new IllegalArgumentException("Buffer Size must be strictly positive");
        }
        this.bufferSize = bufferSize;
        this.unbounded = unbounded;
        this.onOverflow = onOverflow;
    }
    
    @Override
    public CoreSubscriber<? super O> subscribeOrReturn(final CoreSubscriber<? super O> actual) {
        return new BackpressureBufferSubscriber<Object>(actual, this.bufferSize, this.unbounded, this.onOverflow);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    static final class BackpressureBufferSubscriber<T> implements QueueSubscription<T>, InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final Queue<T> queue;
        final int capacityOrSkip;
        final Consumer<? super T> onOverflow;
        Subscription s;
        volatile boolean cancelled;
        volatile boolean enabledFusion;
        volatile boolean done;
        Throwable error;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<BackpressureBufferSubscriber> WIP;
        volatile int discardGuard;
        static final AtomicIntegerFieldUpdater<BackpressureBufferSubscriber> DISCARD_GUARD;
        volatile long requested;
        static final AtomicLongFieldUpdater<BackpressureBufferSubscriber> REQUESTED;
        
        BackpressureBufferSubscriber(final CoreSubscriber<? super T> actual, final int bufferSize, final boolean unbounded, @Nullable final Consumer<? super T> onOverflow) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.onOverflow = onOverflow;
            Queue<T> q;
            if (unbounded) {
                q = (Queue)Queues.unbounded(bufferSize).get();
            }
            else {
                q = (Queue)Queues.get(bufferSize).get();
            }
            if (!unbounded && Queues.capacity(q) > bufferSize) {
                this.capacityOrSkip = bufferSize;
            }
            else {
                this.capacityOrSkip = Integer.MAX_VALUE;
            }
            this.queue = q;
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
                return this.done && this.queue.isEmpty();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return true;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return (this.capacityOrSkip == Integer.MAX_VALUE) ? Queues.capacity(this.queue) : this.capacityOrSkip;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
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
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return;
            }
            if (this.cancelled) {
                Operators.onDiscard(t, this.ctx);
            }
            if ((this.capacityOrSkip != Integer.MAX_VALUE && this.queue.size() >= this.capacityOrSkip) || !this.queue.offer(t)) {
                final Throwable ex = Operators.onOperatorError(this.s, Exceptions.failWithOverflow(), t, this.ctx);
                if (this.onOverflow != null) {
                    try {
                        this.onOverflow.accept(t);
                    }
                    catch (final Throwable e) {
                        Exceptions.throwIfFatal(e);
                        ex.initCause(e);
                    }
                }
                Operators.onDiscard(t, this.ctx);
                this.onError(ex);
                return;
            }
            this.drain(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.ctx);
                return;
            }
            this.error = t;
            this.done = true;
            this.drain(null);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain(null);
        }
        
        void drain(@Nullable final T dataSignal) {
            if (BackpressureBufferSubscriber.WIP.getAndIncrement(this) != 0) {
                if (dataSignal != null && this.cancelled) {
                    Operators.onDiscard(dataSignal, this.actual.currentContext());
                }
                return;
            }
            int missed = 1;
            while (true) {
                final Subscriber<? super T> a = this.actual;
                if (a != null) {
                    if (this.enabledFusion) {
                        this.drainFused(a);
                    }
                    else {
                        this.drainRegular(a);
                    }
                    return;
                }
                missed = BackpressureBufferSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drainRegular(final Subscriber<? super T> a) {
            int missed = 1;
            final Queue<T> q = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; r != e; ++e) {
                    final boolean d = this.done;
                    final T t = q.poll();
                    final boolean empty = t == null;
                    if (this.checkTerminated(d, empty, a, t)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(t);
                }
                if (r == e && this.checkTerminated(this.done, q.isEmpty(), a, null)) {
                    return;
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    BackpressureBufferSubscriber.REQUESTED.addAndGet(this, -e);
                }
                missed = BackpressureBufferSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drainFused(final Subscriber<? super T> a) {
            int missed = 1;
            final Queue<T> q = this.queue;
            while (!this.cancelled) {
                final boolean d = this.done;
                a.onNext(null);
                if (d) {
                    final Throwable ex = this.error;
                    if (ex != null) {
                        a.onError(ex);
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = BackpressureBufferSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            this.clear();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(BackpressureBufferSubscriber.REQUESTED, this, n);
                this.drain(null);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.s.cancel();
                if (BackpressureBufferSubscriber.WIP.getAndIncrement(this) == 0 && !this.enabledFusion) {
                    Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
                }
            }
        }
        
        @Nullable
        @Override
        public T poll() {
            return this.queue.poll();
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
        
        @Override
        public void clear() {
            if (BackpressureBufferSubscriber.DISCARD_GUARD.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            while (true) {
                Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
                final int dg = this.discardGuard;
                if (missed == dg) {
                    missed = BackpressureBufferSubscriber.DISCARD_GUARD.addAndGet(this, -missed);
                    if (missed == 0) {
                        break;
                    }
                    continue;
                }
                else {
                    missed = dg;
                }
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.enabledFusion = true;
                return 2;
            }
            return 0;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<? super T> a, @Nullable final T v) {
            if (this.cancelled) {
                this.s.cancel();
                Operators.onDiscard(v, this.ctx);
                Operators.onDiscardQueueWithClear(this.queue, this.ctx, null);
                return true;
            }
            if (d && empty) {
                final Throwable e = this.error;
                if (e != null) {
                    a.onError(e);
                }
                else {
                    a.onComplete();
                }
                return true;
            }
            return false;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferSubscriber.class, "wip");
            DISCARD_GUARD = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferSubscriber.class, "discardGuard");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BackpressureBufferSubscriber.class, "requested");
        }
    }
}
