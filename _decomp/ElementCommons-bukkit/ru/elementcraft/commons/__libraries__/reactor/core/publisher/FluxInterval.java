// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;

final class FluxInterval extends Flux<Long> implements SourceProducer<Long>
{
    final Scheduler timedScheduler;
    final long initialDelay;
    final long period;
    final TimeUnit unit;
    
    FluxInterval(final long initialDelay, final long period, final TimeUnit unit, final Scheduler timedScheduler) {
        if (period < 0L) {
            throw new IllegalArgumentException("period >= 0 required but it was " + period);
        }
        this.initialDelay = initialDelay;
        this.period = period;
        this.unit = Objects.requireNonNull(unit, "unit");
        this.timedScheduler = Objects.requireNonNull(timedScheduler, "timedScheduler");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Long> actual) {
        final Scheduler.Worker w = this.timedScheduler.createWorker();
        final IntervalRunnable r = new IntervalRunnable(actual, w);
        actual.onSubscribe(r);
        try {
            w.schedulePeriodically(r, this.initialDelay, this.period, this.unit);
        }
        catch (final RejectedExecutionException ree) {
            if (!r.cancelled) {
                actual.onError(Operators.onRejectedExecution(ree, r, null, null, actual.currentContext()));
            }
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.timedScheduler;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class IntervalRunnable implements Runnable, Subscription, InnerProducer<Long>
    {
        final CoreSubscriber<? super Long> actual;
        final Scheduler.Worker worker;
        volatile long requested;
        static final AtomicLongFieldUpdater<IntervalRunnable> REQUESTED;
        long count;
        volatile boolean cancelled;
        
        IntervalRunnable(final CoreSubscriber<? super Long> actual, final Scheduler.Worker worker) {
            this.actual = actual;
            this.worker = worker;
        }
        
        @Override
        public CoreSubscriber<? super Long> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.worker;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void run() {
            if (!this.cancelled) {
                if (this.requested != 0L) {
                    this.actual.onNext(this.count++);
                    if (this.requested != Long.MAX_VALUE) {
                        IntervalRunnable.REQUESTED.decrementAndGet(this);
                    }
                }
                else {
                    this.cancel();
                    this.actual.onError(Exceptions.failWithOverflow("Could not emit tick " + this.count + " due to lack of requests (interval doesn't support small downstream requests that replenish slower than the ticks)"));
                }
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(IntervalRunnable.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.worker.dispose();
            }
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(IntervalRunnable.class, "requested");
        }
    }
}
