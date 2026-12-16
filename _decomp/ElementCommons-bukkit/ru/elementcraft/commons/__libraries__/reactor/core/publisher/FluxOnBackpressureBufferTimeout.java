// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;

final class FluxOnBackpressureBufferTimeout<O> extends InternalFluxOperator<O, O>
{
    private static final Logger LOGGER;
    final Duration ttl;
    final Scheduler ttlScheduler;
    final int bufferSize;
    final Consumer<? super O> onBufferEviction;
    
    FluxOnBackpressureBufferTimeout(final Flux<? extends O> source, final Duration ttl, final Scheduler ttlScheduler, final int bufferSize, final Consumer<? super O> onBufferEviction) {
        super(source);
        this.ttl = ttl;
        this.ttlScheduler = ttlScheduler;
        this.bufferSize = bufferSize;
        this.onBufferEviction = onBufferEviction;
    }
    
    @Override
    public CoreSubscriber<? super O> subscribeOrReturn(final CoreSubscriber<? super O> actual) {
        return new BackpressureBufferTimeoutSubscriber<Object>(actual, this.ttl, this.ttlScheduler, this.bufferSize, this.onBufferEviction);
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.ttlScheduler;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        LOGGER = Loggers.getLogger(FluxOnBackpressureBufferTimeout.class);
    }
    
    static final class BackpressureBufferTimeoutSubscriber<T> extends ArrayDeque<Object> implements InnerOperator<T, T>, Runnable
    {
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        final Duration ttl;
        final Scheduler ttlScheduler;
        final Scheduler.Worker worker;
        final int bufferSizeDouble;
        final Consumer<? super T> onBufferEviction;
        Subscription s;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<BackpressureBufferTimeoutSubscriber> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<BackpressureBufferTimeoutSubscriber> REQUESTED;
        
        BackpressureBufferTimeoutSubscriber(final CoreSubscriber<? super T> actual, final Duration ttl, final Scheduler ttlScheduler, final int bufferSize, final Consumer<? super T> onBufferEviction) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.onBufferEviction = Objects.requireNonNull(onBufferEviction, "buffer eviction callback must not be null");
            this.bufferSizeDouble = bufferSize << 1;
            this.ttl = ttl;
            this.ttlScheduler = Objects.requireNonNull(ttlScheduler, "ttl Scheduler must not be null");
            this.worker = ttlScheduler.createWorker();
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
                return this.done && this.isEmpty();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.size();
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return false;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.ttlScheduler;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(BackpressureBufferTimeoutSubscriber.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.s.cancel();
            this.worker.dispose();
            if (BackpressureBufferTimeoutSubscriber.WIP.getAndIncrement(this) == 0) {
                this.clearQueue();
            }
        }
        
        void clearQueue() {
            while (true) {
                final T evicted;
                synchronized (this) {
                    if (this.isEmpty()) {
                        break;
                    }
                    this.poll();
                    evicted = (T)this.poll();
                }
                this.evict(evicted);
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
            T evicted = null;
            synchronized (this) {
                if (this.size() == this.bufferSizeDouble) {
                    this.poll();
                    evicted = (T)this.poll();
                }
                this.offer(this.ttlScheduler.now(TimeUnit.NANOSECONDS));
                this.offer(t);
            }
            this.evict(evicted);
            try {
                this.worker.schedule(this, this.ttl.toNanos(), TimeUnit.NANOSECONDS);
            }
            catch (final RejectedExecutionException re) {
                this.done = true;
                this.error = Operators.onRejectedExecution(re, this, null, t, this.actual.currentContext());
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
        
        @Override
        public void run() {
            while (!this.cancelled) {
                final boolean d = this.done;
                T evicted = null;
                final boolean empty;
                synchronized (this) {
                    final Long ts = this.peek();
                    empty = (ts == null);
                    if (!empty) {
                        if (ts > this.ttlScheduler.now(TimeUnit.NANOSECONDS) - this.ttl.toNanos()) {
                            break;
                        }
                        this.poll();
                        evicted = (T)this.poll();
                    }
                }
                this.evict(evicted);
                if (!empty) {
                    continue;
                }
                if (d) {
                    this.drain();
                }
            }
        }
        
        void evict(@Nullable final T evicted) {
            if (evicted != null) {
                try {
                    this.onBufferEviction.accept(evicted);
                }
                catch (final Throwable ex) {
                    if (FluxOnBackpressureBufferTimeout.LOGGER.isDebugEnabled()) {
                        FluxOnBackpressureBufferTimeout.LOGGER.debug("value [{}] couldn't be evicted due to a callback error. This error will be dropped: {}", evicted, ex);
                    }
                    Operators.onErrorDropped(ex, this.actual.currentContext());
                }
                Operators.onDiscard(evicted, this.actual.currentContext());
            }
        }
        
        void drain() {
            if (BackpressureBufferTimeoutSubscriber.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; e != r; ++e) {
                    if (this.cancelled) {
                        this.clearQueue();
                        return;
                    }
                    final boolean d = this.done;
                    T v;
                    synchronized (this) {
                        if (this.poll() != null) {
                            v = (T)this.poll();
                        }
                        else {
                            v = null;
                        }
                    }
                    final boolean empty = v == null;
                    if (d && empty) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            this.actual.onError(ex);
                        }
                        else {
                            this.actual.onComplete();
                        }
                        this.worker.dispose();
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    this.actual.onNext(v);
                }
                if (e == r) {
                    if (this.cancelled) {
                        this.clearQueue();
                        return;
                    }
                    final boolean d = this.done;
                    final boolean empty2;
                    synchronized (this) {
                        empty2 = this.isEmpty();
                    }
                    if (d && empty2) {
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            this.actual.onError(ex2);
                        }
                        else {
                            this.actual.onComplete();
                        }
                        this.worker.dispose();
                        return;
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    BackpressureBufferTimeoutSubscriber.REQUESTED.addAndGet(this, -e);
                }
                missed = BackpressureBufferTimeoutSubscriber.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferTimeoutSubscriber.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BackpressureBufferTimeoutSubscriber.class, "requested");
        }
    }
}
