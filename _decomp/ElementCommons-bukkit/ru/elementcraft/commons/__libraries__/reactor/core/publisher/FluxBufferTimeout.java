// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.util.function.Supplier;
import java.util.Collection;

final class FluxBufferTimeout<T, C extends Collection<? super T>> extends InternalFluxOperator<T, C>
{
    final int batchSize;
    final Supplier<C> bufferSupplier;
    final Scheduler timer;
    final long timespan;
    final TimeUnit unit;
    final boolean fairBackpressure;
    
    FluxBufferTimeout(final Flux<T> source, final int maxSize, final long timespan, final TimeUnit unit, final Scheduler timer, final Supplier<C> bufferSupplier, final boolean fairBackpressure) {
        super(source);
        if (timespan <= 0L) {
            throw new IllegalArgumentException("Timeout period must be strictly positive");
        }
        if (maxSize <= 0) {
            throw new IllegalArgumentException("maxSize must be strictly positive");
        }
        this.timer = Objects.requireNonNull(timer, "Timer");
        this.timespan = timespan;
        this.unit = Objects.requireNonNull(unit, "unit");
        this.batchSize = maxSize;
        this.bufferSupplier = Objects.requireNonNull(bufferSupplier, "bufferSupplier");
        this.fairBackpressure = fairBackpressure;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super C> actual) {
        if (this.fairBackpressure) {
            return new BufferTimeoutWithBackpressureSubscriber<Object, Object>(actual, this.batchSize, this.timespan, this.unit, this.timer.createWorker(), this.bufferSupplier, null);
        }
        return new BufferTimeoutSubscriber<Object, Object>(Operators.serialize((CoreSubscriber<?>)actual), this.batchSize, this.timespan, this.unit, this.timer.createWorker(), this.bufferSupplier);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.timer;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class BufferTimeoutWithBackpressureSubscriber<T, C extends Collection<? super T>> implements InnerOperator<T, C>
    {
        @Nullable
        final Logger logger;
        final CoreSubscriber<? super C> actual;
        final int batchSize;
        final int prefetch;
        final long timeSpan;
        final TimeUnit unit;
        final Scheduler.Worker timer;
        final Supplier<C> bufferSupplier;
        volatile long requested;
        private AtomicLongFieldUpdater<BufferTimeoutWithBackpressureSubscriber> REQUESTED;
        volatile int index;
        private AtomicIntegerFieldUpdater<BufferTimeoutWithBackpressureSubscriber> INDEX;
        volatile long outstanding;
        private AtomicLongFieldUpdater<BufferTimeoutWithBackpressureSubscriber> OUTSTANDING;
        volatile int wip;
        private AtomicIntegerFieldUpdater<BufferTimeoutWithBackpressureSubscriber> WIP;
        private volatile int terminated;
        private AtomicIntegerFieldUpdater<BufferTimeoutWithBackpressureSubscriber> TERMINATED;
        static final int NOT_TERMINATED = 0;
        static final int TERMINATED_WITH_SUCCESS = 1;
        static final int TERMINATED_WITH_ERROR = 2;
        static final int TERMINATED_WITH_CANCEL = 3;
        @Nullable
        private Subscription subscription;
        private Queue<T> queue;
        @Nullable
        Throwable error;
        boolean completed;
        Disposable currentTimeoutTask;
        
        public BufferTimeoutWithBackpressureSubscriber(final CoreSubscriber<? super C> actual, final int batchSize, final long timeSpan, final TimeUnit unit, final Scheduler.Worker timer, final Supplier<C> bufferSupplier, @Nullable final Logger logger) {
            this.REQUESTED = (AtomicLongFieldUpdater<BufferTimeoutWithBackpressureSubscriber>)AtomicLongFieldUpdater.newUpdater(BufferTimeoutWithBackpressureSubscriber.class, "requested");
            this.INDEX = (AtomicIntegerFieldUpdater<BufferTimeoutWithBackpressureSubscriber>)AtomicIntegerFieldUpdater.newUpdater(BufferTimeoutWithBackpressureSubscriber.class, "index");
            this.OUTSTANDING = (AtomicLongFieldUpdater<BufferTimeoutWithBackpressureSubscriber>)AtomicLongFieldUpdater.newUpdater(BufferTimeoutWithBackpressureSubscriber.class, "outstanding");
            this.WIP = (AtomicIntegerFieldUpdater<BufferTimeoutWithBackpressureSubscriber>)AtomicIntegerFieldUpdater.newUpdater(BufferTimeoutWithBackpressureSubscriber.class, "wip");
            this.terminated = 0;
            this.TERMINATED = (AtomicIntegerFieldUpdater<BufferTimeoutWithBackpressureSubscriber>)AtomicIntegerFieldUpdater.newUpdater(BufferTimeoutWithBackpressureSubscriber.class, "terminated");
            this.actual = actual;
            this.batchSize = batchSize;
            this.timeSpan = timeSpan;
            this.unit = unit;
            this.timer = timer;
            this.bufferSupplier = bufferSupplier;
            this.logger = logger;
            this.prefetch = batchSize << 2;
            this.queue = (Queue)Queues.get(this.prefetch).get();
        }
        
        private void trace(final Logger logger, final String msg) {
            logger.trace(String.format("[%s][%s]", Thread.currentThread().getId(), msg));
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.subscription, s)) {
                this.subscription = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.logger != null) {
                this.trace(this.logger, "onNext: " + t);
            }
            if (this.terminated == 0) {
                if (!this.queue.offer(t)) {
                    final Context ctx = this.currentContext();
                    final Throwable error = Operators.onOperatorError(this.subscription, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.actual.currentContext());
                    this.error = error;
                    if (!this.TERMINATED.compareAndSet(this, 0, 2)) {
                        Operators.onErrorDropped(error, ctx);
                        return;
                    }
                    Operators.onDiscard(t, ctx);
                    this.drain();
                }
                else {
                    boolean shouldDrain = false;
                    int index;
                    do {
                        index = this.index;
                    } while (!this.INDEX.compareAndSet(this, index, index + 1));
                    if (index == 0) {
                        try {
                            if (this.logger != null) {
                                this.trace(this.logger, "timerStart");
                            }
                            this.currentTimeoutTask = this.timer.schedule(this::bufferTimedOut, this.timeSpan, this.unit);
                        }
                        catch (final RejectedExecutionException ree) {
                            if (this.logger != null) {
                                this.trace(this.logger, "Timer rejected for " + t);
                            }
                            final Context ctx2 = this.actual.currentContext();
                            final Throwable error2 = Operators.onRejectedExecution(ree, this.subscription, null, t, ctx2);
                            this.error = error2;
                            if (!this.TERMINATED.compareAndSet(this, 0, 2)) {
                                Operators.onDiscard(t, ctx2);
                                Operators.onErrorDropped(error2, ctx2);
                                return;
                            }
                            if (this.logger != null) {
                                this.trace(this.logger, "Discarding upon timer rejection" + t);
                            }
                            Operators.onDiscard(t, ctx2);
                            this.drain();
                            return;
                        }
                    }
                    if ((index + 1) % this.batchSize == 0) {
                        shouldDrain = true;
                    }
                    if (shouldDrain) {
                        if (this.currentTimeoutTask != null) {
                            this.currentTimeoutTask.dispose();
                        }
                        this.index = 0;
                        this.drain();
                    }
                }
            }
            else {
                if (this.logger != null) {
                    this.trace(this.logger, "Discarding onNext: " + t);
                }
                Operators.onDiscard(t, this.currentContext());
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.currentTimeoutTask != null) {
                this.currentTimeoutTask.dispose();
            }
            this.timer.dispose();
            if (!this.TERMINATED.compareAndSet(this, 0, 2)) {
                Operators.onErrorDropped(t, this.currentContext());
                return;
            }
            this.error = t;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            if (this.currentTimeoutTask != null) {
                this.currentTimeoutTask.dispose();
            }
            this.timer.dispose();
            if (this.TERMINATED.compareAndSet(this, 0, 1)) {
                this.drain();
            }
        }
        
        @Override
        public CoreSubscriber<? super C> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                if (this.queue.isEmpty() && this.terminated != 0) {
                    return;
                }
                if (Operators.addCap(this.REQUESTED, this, n) == 0L) {
                    this.drain();
                }
                if (this.batchSize == Integer.MAX_VALUE || n == Long.MAX_VALUE) {
                    this.requestMore(Long.MAX_VALUE);
                }
                else {
                    final long requestLimit = this.prefetch;
                    if (requestLimit > this.outstanding) {
                        if (this.logger != null) {
                            this.trace(this.logger, "requestMore: " + (requestLimit - this.outstanding) + ", outstanding: " + this.outstanding);
                        }
                        this.requestMore(requestLimit - this.outstanding);
                    }
                }
            }
        }
        
        private void requestMore(final long n) {
            final Subscription s = this.subscription;
            if (s != null) {
                Operators.addCap(this.OUTSTANDING, this, n);
                s.request(n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.logger != null) {
                this.trace(this.logger, "cancel");
            }
            if (this.TERMINATED.compareAndSet(this, 0, 3) && this.subscription != null) {
                this.subscription.cancel();
            }
            if (this.currentTimeoutTask != null) {
                this.currentTimeoutTask.dispose();
            }
            this.timer.dispose();
            this.drain();
        }
        
        void bufferTimedOut() {
            if (this.logger != null) {
                this.trace(this.logger, "timerFire");
            }
            this.index = 0;
            this.drain();
        }
        
        private void drain() {
            if (this.WIP.getAndIncrement(this) == 0) {
                int wip;
                do {
                    wip = this.wip;
                    if (this.logger != null) {
                        this.trace(this.logger, "drain. wip: " + wip);
                    }
                    if (this.terminated == 0) {
                        while (this.flushABuffer()) {}
                    }
                    else {
                        if (this.completed) {
                            if (this.logger != null) {
                                this.trace(this.logger, "Discarding entire queue of " + this.queue.size());
                            }
                            Operators.onDiscardQueueWithClear(this.queue, this.currentContext(), null);
                            return;
                        }
                        if (this.terminated == 3) {
                            if (this.logger != null) {
                                this.trace(this.logger, "Discarding entire queue of " + this.queue.size());
                            }
                            Operators.onDiscardQueueWithClear(this.queue, this.currentContext(), null);
                            return;
                        }
                        while (this.flushABuffer()) {}
                        if (this.queue.isEmpty()) {
                            this.completed = true;
                            if (this.error != null) {
                                this.actual.onError(this.error);
                            }
                            else {
                                this.actual.onComplete();
                            }
                        }
                        else if (this.logger != null) {
                            this.trace(this.logger, "Queue not empty after termination");
                        }
                    }
                } while (!this.WIP.compareAndSet(this, wip, 0));
            }
        }
        
        boolean flushABuffer() {
            long requested = this.requested;
            if (requested == 0L) {
                return false;
            }
            T element = this.queue.poll();
            if (element == null) {
                return false;
            }
            final C buffer = this.bufferSupplier.get();
            int i = 0;
            do {
                buffer.add(element);
            } while (++i < this.batchSize && (element = this.queue.poll()) != null);
            if (requested != Long.MAX_VALUE) {
                requested = this.REQUESTED.decrementAndGet(this);
            }
            if (this.logger != null) {
                this.trace(this.logger, "flush: " + buffer + ", now requested: " + requested);
            }
            this.actual.onNext(buffer);
            if (requested != Long.MAX_VALUE) {
                if (this.logger != null) {
                    this.trace(this.logger, "outstanding(" + this.outstanding + ") -= " + i);
                }
                final long remaining = this.OUTSTANDING.addAndGet(this, -i);
                if (this.terminated == 0) {
                    final int replenishMark = this.prefetch >> 1;
                    if (remaining < replenishMark) {
                        if (this.logger != null) {
                            this.trace(this.logger, "replenish: " + (this.prefetch - remaining) + ", outstanding: " + this.outstanding);
                        }
                        this.requestMore(this.prefetch - remaining);
                    }
                }
                if (requested <= 0L) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.terminated == 3;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.terminated == 2 || this.terminated == 1;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.timer;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
    }
    
    static final class BufferTimeoutSubscriber<T, C extends Collection<? super T>> implements InnerOperator<T, C>
    {
        final CoreSubscriber<? super C> actual;
        static final int NOT_TERMINATED = 0;
        static final int TERMINATED_WITH_SUCCESS = 1;
        static final int TERMINATED_WITH_ERROR = 2;
        static final int TERMINATED_WITH_CANCEL = 3;
        final int batchSize;
        final long timespan;
        final TimeUnit unit;
        final Scheduler.Worker timer;
        final Runnable flushTask;
        protected Subscription subscription;
        volatile int terminated;
        static final AtomicIntegerFieldUpdater<BufferTimeoutSubscriber> TERMINATED;
        volatile long requested;
        static final AtomicLongFieldUpdater<BufferTimeoutSubscriber> REQUESTED;
        volatile long outstanding;
        static final AtomicLongFieldUpdater<BufferTimeoutSubscriber> OUTSTANDING;
        volatile int index;
        static final AtomicIntegerFieldUpdater<BufferTimeoutSubscriber> INDEX;
        volatile Disposable timespanRegistration;
        final Supplier<C> bufferSupplier;
        volatile C values;
        
        BufferTimeoutSubscriber(final CoreSubscriber<? super C> actual, final int maxSize, final long timespan, final TimeUnit unit, final Scheduler.Worker timer, final Supplier<C> bufferSupplier) {
            this.terminated = 0;
            this.index = 0;
            this.actual = actual;
            this.timespan = timespan;
            this.unit = unit;
            this.timer = timer;
            this.flushTask = (() -> {
                if (this.terminated == 0) {
                    int index;
                    do {
                        index = this.index;
                        if (index == 0) {
                            return;
                        }
                    } while (!BufferTimeoutSubscriber.INDEX.compareAndSet(this, index, 0));
                    this.flushCallback(null);
                }
                return;
            });
            this.batchSize = maxSize;
            this.bufferSupplier = bufferSupplier;
        }
        
        protected void doOnSubscribe() {
            this.values = this.bufferSupplier.get();
        }
        
        void nextCallback(final T value) {
            synchronized (this) {
                if (BufferTimeoutSubscriber.OUTSTANDING.decrementAndGet(this) < 0L) {
                    this.actual.onError(Exceptions.failWithOverflow("Unrequested element received"));
                    final Context ctx = this.actual.currentContext();
                    Operators.onDiscard(value, ctx);
                    Operators.onDiscardMultiple(this.values, ctx);
                    return;
                }
                C v = this.values;
                if (v == null) {
                    v = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
                    this.values = v;
                }
                v.add(value);
            }
        }
        
        void flushCallback(@Nullable final T ev) {
            boolean flush = false;
            final C v;
            synchronized (this) {
                v = this.values;
                if (v != null && !v.isEmpty()) {
                    this.values = this.bufferSupplier.get();
                    flush = true;
                }
            }
            if (flush) {
                long r = this.requested;
                if (r != 0L) {
                    if (r == Long.MAX_VALUE) {
                        this.actual.onNext(v);
                        return;
                    }
                    do {
                        final long next = r - 1L;
                        if (BufferTimeoutSubscriber.REQUESTED.compareAndSet(this, r, next)) {
                            this.actual.onNext(v);
                            return;
                        }
                        r = this.requested;
                    } while (r > 0L);
                }
                this.cancel();
                this.actual.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
                Operators.onDiscardMultiple(v, this.actual.currentContext());
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.terminated == 3;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.terminated == 2 || this.terminated == 1;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return this.batchSize;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.batchSize - this.index;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.timer;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final T value) {
            int index;
            boolean flush;
            do {
                index = this.index + 1;
                flush = (index % this.batchSize == 0);
            } while (!BufferTimeoutSubscriber.INDEX.compareAndSet(this, index - 1, flush ? 0 : index));
            if (index == 1) {
                try {
                    this.timespanRegistration = this.timer.schedule(this.flushTask, this.timespan, this.unit);
                }
                catch (final RejectedExecutionException ree) {
                    final Context ctx = this.actual.currentContext();
                    this.onError(Operators.onRejectedExecution(ree, this.subscription, null, value, ctx));
                    Operators.onDiscard(value, ctx);
                    return;
                }
            }
            this.nextCallback(value);
            if (flush) {
                if (this.timespanRegistration != null) {
                    this.timespanRegistration.dispose();
                    this.timespanRegistration = null;
                }
                this.flushCallback(value);
            }
        }
        
        void checkedComplete() {
            try {
                this.flushCallback(null);
            }
            finally {
                this.actual.onComplete();
            }
        }
        
        final boolean isCompleted() {
            return this.terminated == 1;
        }
        
        final boolean isFailed() {
            return this.terminated == 2;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(BufferTimeoutSubscriber.REQUESTED, this, n);
                if (this.terminated != 0) {
                    return;
                }
                if (this.batchSize == Integer.MAX_VALUE || n == Long.MAX_VALUE) {
                    this.requestMore(Long.MAX_VALUE);
                }
                else {
                    final long requestLimit = Operators.multiplyCap(this.requested, this.batchSize);
                    if (requestLimit > this.outstanding) {
                        this.requestMore(requestLimit - this.outstanding);
                    }
                }
            }
        }
        
        final void requestMore(final long n) {
            final Subscription s = this.subscription;
            if (s != null) {
                Operators.addCap(BufferTimeoutSubscriber.OUTSTANDING, this, n);
                s.request(n);
            }
        }
        
        @Override
        public CoreSubscriber<? super C> actual() {
            return this.actual;
        }
        
        @Override
        public void onComplete() {
            if (BufferTimeoutSubscriber.TERMINATED.compareAndSet(this, 0, 1)) {
                this.timer.dispose();
                this.checkedComplete();
            }
        }
        
        @Override
        public void onError(final Throwable throwable) {
            if (BufferTimeoutSubscriber.TERMINATED.compareAndSet(this, 0, 2)) {
                this.timer.dispose();
                final Context ctx = this.actual.currentContext();
                synchronized (this) {
                    final C v = this.values;
                    if (v != null) {
                        Operators.onDiscardMultiple(v, ctx);
                        v.clear();
                        this.values = null;
                    }
                }
                this.actual.onError(throwable);
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.subscription, s)) {
                this.subscription = s;
                this.doOnSubscribe();
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void cancel() {
            if (BufferTimeoutSubscriber.TERMINATED.compareAndSet(this, 0, 3)) {
                this.timer.dispose();
                final Subscription s = this.subscription;
                if (s != null) {
                    this.subscription = null;
                    s.cancel();
                }
                final C v = this.values;
                if (v != null) {
                    Operators.onDiscardMultiple(v, this.actual.currentContext());
                    v.clear();
                }
            }
        }
        
        static {
            TERMINATED = AtomicIntegerFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "terminated");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "requested");
            OUTSTANDING = AtomicLongFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "outstanding");
            INDEX = AtomicIntegerFieldUpdater.newUpdater(BufferTimeoutSubscriber.class, "index");
        }
    }
}
