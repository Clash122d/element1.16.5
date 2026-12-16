// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class MonoDelay extends Mono<Long> implements Scannable, SourceProducer<Long>
{
    final Scheduler timedScheduler;
    final long delay;
    final TimeUnit unit;
    static final String CONTEXT_OPT_OUT_NOBACKPRESSURE = "ru.elementcraft.commons.__libraries__.reactor.core.publisher.MonoDelay.failOnBackpressure";
    
    MonoDelay(final long delay, final TimeUnit unit, final Scheduler timedScheduler) {
        this.delay = delay;
        this.unit = Objects.requireNonNull(unit, "unit");
        this.timedScheduler = Objects.requireNonNull(timedScheduler, "timedScheduler");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Long> actual) {
        final boolean failOnBackpressure = actual.currentContext().getOrDefault("ru.elementcraft.commons.__libraries__.reactor.core.publisher.MonoDelay.failOnBackpressure", false) == Boolean.TRUE;
        final MonoDelayRunnable r = new MonoDelayRunnable(actual, failOnBackpressure);
        actual.onSubscribe(r);
        try {
            r.setCancel(this.timedScheduler.schedule(r, this.delay, this.unit));
        }
        catch (final RejectedExecutionException ree) {
            if (!MonoDelayRunnable.wasCancelled(r.state)) {
                actual.onError(Operators.onRejectedExecution(ree, r, null, null, actual.currentContext()));
            }
        }
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.RUN_ON) {
            return this.timedScheduler;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MonoDelayRunnable implements Runnable, InnerProducer<Long>
    {
        final CoreSubscriber<? super Long> actual;
        final boolean failOnBackpressure;
        Disposable cancel;
        volatile int state;
        static final AtomicIntegerFieldUpdater<MonoDelayRunnable> STATE;
        static final byte FLAG_CANCELLED = 64;
        static final byte FLAG_REQUESTED = 32;
        static final byte FLAG_REQUESTED_EARLY = 16;
        static final byte FLAG_CANCEL_SET = 1;
        static final byte FLAG_DELAY_DONE = 2;
        static final byte FLAG_PROPAGATED = 4;
        
        MonoDelayRunnable(final CoreSubscriber<? super Long> actual, final boolean failOnBackpressure) {
            this.actual = actual;
            this.failOnBackpressure = failOnBackpressure;
        }
        
        static int markCancelFutureSet(final MonoDelayRunnable instance) {
            while (true) {
                final int state = instance.state;
                if (wasCancelled(state) || wasCancelFutureSet(state)) {
                    return state;
                }
                if (MonoDelayRunnable.STATE.compareAndSet(instance, state, state | 0x1)) {
                    return state;
                }
            }
        }
        
        static boolean wasCancelFutureSet(final int state) {
            return (state & 0x1) == 0x1;
        }
        
        static int markCancelled(final MonoDelayRunnable instance) {
            while (true) {
                final int state = instance.state;
                if (wasCancelled(state) || wasPropagated(state)) {
                    return state;
                }
                if (MonoDelayRunnable.STATE.compareAndSet(instance, state, state | 0x40)) {
                    return state;
                }
            }
        }
        
        static boolean wasCancelled(final int state) {
            return (state & 0x40) == 0x40;
        }
        
        static int markDelayDone(final MonoDelayRunnable instance) {
            while (true) {
                final int state = instance.state;
                if (wasCancelled(state) || wasDelayDone(state)) {
                    return state;
                }
                if (MonoDelayRunnable.STATE.compareAndSet(instance, state, state | 0x2)) {
                    return state;
                }
            }
        }
        
        static boolean wasDelayDone(final int state) {
            return (state & 0x2) == 0x2;
        }
        
        static int markRequested(final MonoDelayRunnable instance) {
            while (true) {
                final int state = instance.state;
                if (wasCancelled(state) || wasRequested(state)) {
                    return state;
                }
                int newFlag = 32;
                if (!wasDelayDone(state)) {
                    newFlag |= 0x10;
                }
                if (MonoDelayRunnable.STATE.compareAndSet(instance, state, state | newFlag)) {
                    return state;
                }
            }
        }
        
        static boolean wasRequested(final int state) {
            return (state & 0x20) == 0x20;
        }
        
        static int markPropagated(final MonoDelayRunnable instance) {
            while (true) {
                final int state = instance.state;
                if (wasCancelled(state)) {
                    return state;
                }
                if (MonoDelayRunnable.STATE.compareAndSet(instance, state, state | 0x4)) {
                    return state;
                }
            }
        }
        
        static boolean wasPropagated(final int state) {
            return (state & 0x4) == 0x4;
        }
        
        @Override
        public CoreSubscriber<? super Long> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.TERMINATED) {
                return wasDelayDone(this.state) && wasRequested(this.state);
            }
            if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
                return wasRequested(this.state) ? 1 : 0;
            }
            if (key == Attr.CANCELLED) {
                return wasCancelled(this.state);
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        void setCancel(final Disposable cancel) {
            final Disposable c = this.cancel;
            this.cancel = cancel;
            final int previousState = markCancelFutureSet(this);
            if (wasCancelFutureSet(previousState)) {
                if (c != null) {
                    c.dispose();
                }
                return;
            }
            if (wasCancelled(previousState)) {
                cancel.dispose();
            }
        }
        
        private void propagateDelay() {
            final int previousState = markPropagated(this);
            if (wasCancelled(previousState)) {
                return;
            }
            try {
                this.actual.onNext(0L);
                this.actual.onComplete();
            }
            catch (final Throwable t) {
                this.actual.onError(Operators.onOperatorError(t, this.actual.currentContext()));
            }
        }
        
        @Override
        public void run() {
            final int previousState = markDelayDone(this);
            if (wasCancelled(previousState) || wasDelayDone(previousState)) {
                return;
            }
            if (wasRequested(previousState)) {
                this.propagateDelay();
            }
            else if (this.failOnBackpressure) {
                this.actual.onError(Exceptions.failWithOverflow("Could not emit value due to lack of requests"));
            }
        }
        
        @Override
        public void cancel() {
            final int previousState = markCancelled(this);
            if (wasCancelled(previousState) || wasPropagated(previousState)) {
                return;
            }
            if (wasCancelFutureSet(previousState)) {
                this.cancel.dispose();
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                final int previousState = markRequested(this);
                if (wasCancelled(previousState) || wasRequested(previousState)) {
                    return;
                }
                if (wasDelayDone(previousState) && !this.failOnBackpressure) {
                    this.propagateDelay();
                }
            }
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(MonoDelayRunnable.class, "state");
        }
    }
}
