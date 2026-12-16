// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.util.concurrent.TimeUnit;

final class FluxWindowTimeout<T> extends InternalFluxOperator<T, Flux<T>>
{
    final int maxSize;
    final long timespan;
    final TimeUnit unit;
    final Scheduler timer;
    final boolean fairBackpressure;
    
    FluxWindowTimeout(final Flux<T> source, final int maxSize, final long timespan, final TimeUnit unit, final Scheduler timer, final boolean fairBackpressure) {
        super(Flux.from((Publisher<? extends I>)source));
        if (timespan <= 0L) {
            throw new IllegalArgumentException("Timeout period must be strictly positive");
        }
        if (maxSize <= 0) {
            throw new IllegalArgumentException("maxSize must be strictly positive");
        }
        this.fairBackpressure = fairBackpressure;
        this.timer = Objects.requireNonNull(timer, "Timer");
        this.timespan = timespan;
        this.unit = Objects.requireNonNull(unit, "unit");
        this.maxSize = maxSize;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Flux<T>> actual) {
        if (this.fairBackpressure) {
            return new WindowTimeoutWithBackpressureSubscriber<Object>((CoreSubscriber<? super Flux<? super T>>)actual, this.maxSize, this.timespan, this.unit, this.timer, null);
        }
        return new WindowTimeoutSubscriber<Object>((CoreSubscriber<? super Flux<? super T>>)actual, this.maxSize, this.timespan, this.unit, this.timer);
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
    
    static final class WindowTimeoutWithBackpressureSubscriber<T> implements InnerOperator<T, Flux<T>>
    {
        @Nullable
        final StateLogger logger;
        final CoreSubscriber<? super Flux<T>> actual;
        final long timespan;
        final TimeUnit unit;
        final Scheduler scheduler;
        final int maxSize;
        final Scheduler.Worker worker;
        final int limit;
        volatile long requested;
        static final AtomicLongFieldUpdater<WindowTimeoutWithBackpressureSubscriber> REQUESTED;
        volatile long state;
        static final AtomicLongFieldUpdater<WindowTimeoutWithBackpressureSubscriber> STATE;
        static final long CANCELLED_FLAG = Long.MIN_VALUE;
        static final long TERMINATED_FLAG = 4611686018427387904L;
        static final long HAS_UNSENT_WINDOW = 2305843009213693952L;
        static final long HAS_WORK_IN_PROGRESS = 1152921504606846976L;
        static final long REQUEST_INDEX_MASK = 1152920405095219200L;
        static final long ACTIVE_WINDOW_INDEX_MASK = 1099510579200L;
        static final long NEXT_WINDOW_INDEX_MASK = 1048575L;
        static final int ACTIVE_WINDOW_INDEX_SHIFT = 20;
        static final int REQUEST_INDEX_SHIFT = 40;
        boolean done;
        Throwable error;
        Subscription s;
        InnerWindow<T> window;
        
        WindowTimeoutWithBackpressureSubscriber(final CoreSubscriber<? super Flux<T>> actual, final int maxSize, final long timespan, final TimeUnit unit, final Scheduler scheduler, @Nullable final StateLogger logger) {
            this.actual = actual;
            this.timespan = timespan;
            this.unit = unit;
            this.scheduler = scheduler;
            this.maxSize = maxSize;
            this.limit = Operators.unboundedOrLimit(maxSize);
            this.worker = scheduler.createWorker();
            this.logger = logger;
            WindowTimeoutWithBackpressureSubscriber.STATE.lazySet(this, 1L);
        }
        
        @Override
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            while (!isCancelled(this.state)) {
                final InnerWindow<T> window = this.window;
                if (window.sendNext(t)) {
                    return;
                }
            }
            Operators.onDiscard(t, this.actual.currentContext());
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.error = t;
            this.done = true;
            final long previousState = markTerminated((WindowTimeoutWithBackpressureSubscriber<Object>)this);
            if (isCancelled(previousState) || isTerminated(previousState)) {
                return;
            }
            final InnerWindow<T> window = this.window;
            if (window != null) {
                window.sendError(Exceptions.wrapSource(t));
                if (hasUnsentWindow(previousState)) {
                    return;
                }
            }
            if (hasWorkInProgress(previousState)) {
                return;
            }
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final long previousState = markTerminated((WindowTimeoutWithBackpressureSubscriber<Object>)this);
            if (isCancelled(previousState) || isTerminated(previousState)) {
                return;
            }
            final InnerWindow<T> window = this.window;
            if (window != null) {
                window.sendComplete();
                if (hasUnsentWindow(previousState)) {
                    return;
                }
            }
            if (hasWorkInProgress(previousState)) {
                return;
            }
            this.actual.onComplete();
        }
        
        @Override
        public void request(final long n) {
            final long previousRequested = Operators.addCap(WindowTimeoutWithBackpressureSubscriber.REQUESTED, this, n);
            if (previousRequested == Long.MAX_VALUE) {
                return;
            }
            while (true) {
                final long previousState = this.state;
                if (isCancelled(previousState)) {
                    return;
                }
                if (hasWorkInProgress(previousState)) {
                    final long nextState = (previousState & 0xF00000FFFFFFFFFFL) | incrementRequestIndex(previousState);
                    if (WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(this, previousState, nextState)) {
                        if (this.logger != null) {
                            this.logger.log(this.toString(), "mre", previousState, nextState);
                        }
                        return;
                    }
                    continue;
                }
                else {
                    final boolean hasUnsentWindow = hasUnsentWindow(previousState);
                    if (!hasUnsentWindow && (isTerminated(previousState) || activeWindowIndex(previousState) == nextWindowIndex(previousState))) {
                        return;
                    }
                    final long expectedState = (previousState & 0xDFFFFFFFFFFFFFFFL) | 0x1000000000000000L;
                    if (WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(this, previousState, expectedState)) {
                        if (this.logger != null) {
                            this.logger.log(this.toString(), "mre", previousState, expectedState);
                        }
                        this.drain(previousState, expectedState);
                        return;
                    }
                    continue;
                }
            }
        }
        
        void tryCreateNextWindow(final int windowIndex) {
            while (true) {
                final long previousState = this.state;
                if (isCancelled(previousState)) {
                    return;
                }
                if (nextWindowIndex(previousState) != windowIndex) {
                    return;
                }
                final boolean hasWorkInProgress = hasWorkInProgress(previousState);
                if (!hasWorkInProgress && isTerminated(previousState) && !hasUnsentWindow(previousState)) {
                    return;
                }
                final long expectedState = (previousState & 0xFFFFFFFFFFF00000L) | incrementNextWindowIndex(previousState) | 0x1000000000000000L;
                if (!WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(this, previousState, expectedState)) {
                    continue;
                }
                if (hasWorkInProgress) {
                    return;
                }
                this.drain(previousState, expectedState);
            }
        }
        
        void drain(long previousState, long expectedState) {
            while (true) {
                long n = this.requested;
                if (this.logger != null) {
                    this.logger.log(this.toString(), "dr" + n, previousState, expectedState);
                }
                final boolean hasUnsentWindow = hasUnsentWindow(previousState);
                final int activeWindowIndex = activeWindowIndex(expectedState);
                final int nextWindowIndex = nextWindowIndex(expectedState);
                if (activeWindowIndex == nextWindowIndex && !hasUnsentWindow) {
                    expectedState = markWorkDone((WindowTimeoutWithBackpressureSubscriber<Object>)this, expectedState);
                    previousState = (expectedState | 0x1000000000000000L);
                    if (isCancelled(expectedState)) {
                        return;
                    }
                    if (isTerminated(expectedState)) {
                        final Throwable e = this.error;
                        if (e != null) {
                            this.actual.onError(e);
                        }
                        else {
                            this.actual.onComplete();
                        }
                        return;
                    }
                    if (!hasWorkInProgress(expectedState)) {
                        return;
                    }
                    continue;
                }
                else if (n > 0L) {
                    if (hasUnsentWindow) {
                        final InnerWindow<T> currentUnsentWindow = this.window;
                        this.actual.onNext(currentUnsentWindow);
                        if (n != Long.MAX_VALUE) {
                            n = WindowTimeoutWithBackpressureSubscriber.REQUESTED.decrementAndGet(this);
                            if (this.logger != null) {
                                this.logger.log(this.toString(), "dec", n, n);
                            }
                        }
                        final long previousInnerWindowState = currentUnsentWindow.sendSent();
                        if (isTerminated(expectedState)) {
                            final Throwable e2 = this.error;
                            if (e2 != null) {
                                if (!isTerminated(previousInnerWindowState)) {
                                    currentUnsentWindow.sendError(e2);
                                }
                                this.actual.onError(e2);
                            }
                            else {
                                if (!isTerminated(previousInnerWindowState)) {
                                    currentUnsentWindow.sendComplete();
                                }
                                this.actual.onComplete();
                            }
                            return;
                        }
                        if (nextWindowIndex > activeWindowIndex && (InnerWindow.isTimeout(previousInnerWindowState) || InnerWindow.isTerminated(previousInnerWindowState))) {
                            final boolean shouldBeUnsent = n == 0L;
                            final InnerWindow<T> nextWindow = new InnerWindow<T>(this.maxSize, this, nextWindowIndex, shouldBeUnsent, this.logger);
                            this.window = nextWindow;
                            if (!shouldBeUnsent) {
                                this.actual.onNext(nextWindow);
                                if (n != Long.MAX_VALUE) {
                                    WindowTimeoutWithBackpressureSubscriber.REQUESTED.decrementAndGet(this);
                                }
                            }
                            previousState = commitWork((WindowTimeoutWithBackpressureSubscriber<Object>)this, expectedState, shouldBeUnsent);
                            expectedState = (((previousState & 0xFFFFFF00000FFFFFL & 0xDFFFFFFFFFFFFFFFL) ^ ((expectedState == previousState) ? 1152921504606846976L : 0L)) | incrementActiveWindowIndex(previousState) | (shouldBeUnsent ? 2305843009213693952L : 0L));
                            previousState = ((previousState & 0xDFFFFFFFFFFFFFFFL) | (shouldBeUnsent ? 2305843009213693952L : 0L));
                            if (isCancelled(expectedState)) {
                                nextWindow.sendCancel();
                                if (shouldBeUnsent) {
                                    nextWindow.cancel();
                                }
                                return;
                            }
                            if (isTerminated(expectedState) && !shouldBeUnsent) {
                                final Throwable e3 = this.error;
                                if (e3 != null) {
                                    nextWindow.sendError(e3);
                                    this.actual.onError(e3);
                                }
                                else {
                                    nextWindow.sendComplete();
                                    this.actual.onComplete();
                                }
                                return;
                            }
                            try {
                                nextWindow.scheduleTimeout();
                            }
                            catch (final Exception e4) {
                                if (hasWorkInProgress(expectedState)) {
                                    this.actual.onError(Operators.onOperatorError(this.s, e4, this.actual.currentContext()));
                                }
                                else {
                                    this.onError(Operators.onOperatorError(this.s, e4, this.actual.currentContext()));
                                }
                                return;
                            }
                            final long nextRequest = InnerWindow.received(previousInnerWindowState);
                            if (nextRequest > 0L) {
                                this.s.request(nextRequest);
                            }
                            if (!hasWorkInProgress(expectedState)) {
                                return;
                            }
                            continue;
                        }
                        else {
                            previousState = commitSent((WindowTimeoutWithBackpressureSubscriber<Object>)this, expectedState);
                            expectedState = ((previousState & 0xDFFFFFFFFFFFFFFFL) ^ ((expectedState == previousState) ? 1152921504606846976L : 0L));
                            previousState &= 0xDFFFFFFFFFFFFFFFL;
                            if (isCancelled(expectedState)) {
                                return;
                            }
                            if (isTerminated(expectedState)) {
                                final Throwable e2 = this.error;
                                if (e2 != null) {
                                    this.actual.onError(e2);
                                }
                                else {
                                    this.actual.onComplete();
                                }
                                return;
                            }
                            if (!hasWorkInProgress(expectedState)) {
                                return;
                            }
                            continue;
                        }
                    }
                    else {
                        final InnerWindow<T> nextWindow2 = new InnerWindow<T>(this.maxSize, this, nextWindowIndex, false, this.logger);
                        final InnerWindow<T> previousWindow = this.window;
                        this.window = nextWindow2;
                        this.actual.onNext(nextWindow2);
                        if (n != Long.MAX_VALUE) {
                            WindowTimeoutWithBackpressureSubscriber.REQUESTED.decrementAndGet(this);
                        }
                        previousState = commitWork((WindowTimeoutWithBackpressureSubscriber<Object>)this, expectedState, false);
                        expectedState = (((previousState & 0xFFFFFF00000FFFFFL & 0xDFFFFFFFFFFFFFFFL) ^ ((expectedState == previousState) ? 1152921504606846976L : 0L)) | incrementActiveWindowIndex(previousState));
                        if (isCancelled(expectedState)) {
                            previousWindow.sendCancel();
                            nextWindow2.sendCancel();
                            return;
                        }
                        if (isTerminated(expectedState)) {
                            final Throwable e5 = this.error;
                            if (e5 != null) {
                                previousWindow.sendError(e5);
                                nextWindow2.sendError(e5);
                                this.actual.onError(e5);
                            }
                            else {
                                previousWindow.sendComplete();
                                nextWindow2.sendComplete();
                                this.actual.onComplete();
                            }
                            return;
                        }
                        try {
                            nextWindow2.scheduleTimeout();
                        }
                        catch (final Exception e6) {
                            if (hasWorkInProgress(expectedState)) {
                                this.actual.onError(Operators.onOperatorError(this.s, e6, this.actual.currentContext()));
                            }
                            else {
                                this.onError(Operators.onOperatorError(this.s, e6, this.actual.currentContext()));
                            }
                            return;
                        }
                        long nextRequest2;
                        if (previousWindow == null) {
                            nextRequest2 = this.maxSize;
                        }
                        else {
                            final long previousActiveWindowState = previousWindow.sendComplete();
                            nextRequest2 = InnerWindow.received(previousActiveWindowState);
                        }
                        if (nextRequest2 > 0L) {
                            this.s.request(nextRequest2);
                        }
                        if (!hasWorkInProgress(expectedState)) {
                            return;
                        }
                        continue;
                    }
                }
                else if (n == 0L && !hasUnsentWindow) {
                    final InnerWindow<T> nextWindow2 = new InnerWindow<T>(this.maxSize, this, nextWindowIndex, true, this.logger);
                    final InnerWindow<T> previousWindow = this.window;
                    this.window = nextWindow2;
                    previousState = commitWork((WindowTimeoutWithBackpressureSubscriber<Object>)this, expectedState, true);
                    expectedState = (((previousState & 0xFFFFFF00000FFFFFL & 0xDFFFFFFFFFFFFFFFL) ^ ((expectedState == previousState) ? 1152921504606846976L : 0L)) | incrementActiveWindowIndex(previousState) | 0x2000000000000000L);
                    previousState |= 0x2000000000000000L;
                    if (isCancelled(expectedState)) {
                        previousWindow.sendCancel();
                        nextWindow2.sendCancel();
                        nextWindow2.cancel();
                        return;
                    }
                    try {
                        nextWindow2.scheduleTimeout();
                    }
                    catch (final Exception e6) {
                        if (hasWorkInProgress(expectedState)) {
                            this.actual.onError(Operators.onOperatorError(this.s, e6, this.actual.currentContext()));
                        }
                        else {
                            this.onError(Operators.onOperatorError(this.s, e6, this.actual.currentContext()));
                        }
                        return;
                    }
                    final long previousActiveWindowState2 = previousWindow.sendComplete();
                    final long nextRequest3 = InnerWindow.received(previousActiveWindowState2);
                    if (nextRequest3 > 0L) {
                        this.s.request(nextRequest3);
                    }
                    if (!hasWorkInProgress(expectedState)) {
                        return;
                    }
                    continue;
                }
                else {
                    expectedState = markWorkDone((WindowTimeoutWithBackpressureSubscriber<Object>)this, expectedState);
                    previousState = (expectedState | 0x1000000000000000L);
                    if (isCancelled(expectedState)) {
                        final InnerWindow<T> currentWindow = this.window;
                        final long previousWindowState = currentWindow.sendCancel();
                        if (!InnerWindow.isSent(previousWindowState)) {
                            currentWindow.cancel();
                        }
                        return;
                    }
                    if (isTerminated(expectedState) && !hasUnsentWindow(expectedState)) {
                        final Throwable e = this.error;
                        if (e != null) {
                            this.actual.onError(e);
                        }
                        else {
                            this.actual.onComplete();
                        }
                        return;
                    }
                    if (!hasWorkInProgress(expectedState)) {
                        return;
                    }
                    continue;
                }
            }
        }
        
        @Override
        public void cancel() {
            final long previousState = markCancelled((WindowTimeoutWithBackpressureSubscriber<Object>)this);
            if ((!hasWorkInProgress(previousState) && isTerminated(previousState) && !hasUnsentWindow(previousState)) || isCancelled(previousState)) {
                return;
            }
            this.s.cancel();
            final InnerWindow<T> currentActiveWindow = this.window;
            if (currentActiveWindow != null && !InnerWindow.isSent(currentActiveWindow.sendCancel()) && !hasWorkInProgress(previousState)) {
                currentActiveWindow.cancel();
            }
        }
        
        Disposable schedule(final Runnable runnable, final long createTime) {
            final long delayedNanos = this.scheduler.now(TimeUnit.NANOSECONDS) - createTime;
            final long timeSpanInNanos = this.unit.toNanos(this.timespan);
            final long newTimeSpanInNanos = timeSpanInNanos - delayedNanos;
            if (newTimeSpanInNanos > 0L) {
                return this.worker.schedule(runnable, this.timespan, this.unit);
            }
            runnable.run();
            return InnerWindow.DISPOSED;
        }
        
        long now() {
            return this.scheduler.now(TimeUnit.NANOSECONDS);
        }
        
        static boolean hasUnsentWindow(final long state) {
            return (state & 0x2000000000000000L) == 0x2000000000000000L;
        }
        
        static boolean isCancelled(final long state) {
            return (state & Long.MIN_VALUE) == Long.MIN_VALUE;
        }
        
        static boolean isTerminated(final long state) {
            return (state & 0x4000000000000000L) == 0x4000000000000000L;
        }
        
        static boolean hasWorkInProgress(final long state) {
            return (state & 0x1000000000000000L) == 0x1000000000000000L;
        }
        
        static long incrementRequestIndex(final long state) {
            return ((state & 0xFFFFF0000000000L) >> 40) + 1L << 40 & 0xFFFFF0000000000L;
        }
        
        static long incrementActiveWindowIndex(final long state) {
            return ((state & 0xFFFFF00000L) >> 20) + 1L << 20 & 0xFFFFF00000L;
        }
        
        static int activeWindowIndex(final long state) {
            return (int)((state & 0xFFFFF00000L) >> 20);
        }
        
        static long incrementNextWindowIndex(final long state) {
            return (state & 0xFFFFFL) + 1L & 0xFFFFFL;
        }
        
        static int nextWindowIndex(final long state) {
            return (int)(state & 0xFFFFFL);
        }
        
        static <T> long markTerminated(final WindowTimeoutWithBackpressureSubscriber<T> instance) {
            while (true) {
                final long previousState = instance.state;
                if (isTerminated(previousState) || isCancelled(previousState)) {
                    return previousState;
                }
                final long nextState = previousState | 0x4000000000000000L;
                if (WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(instance, previousState, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mtd", previousState, nextState);
                    }
                    return previousState;
                }
            }
        }
        
        static <T> long markCancelled(final WindowTimeoutWithBackpressureSubscriber<T> instance) {
            while (true) {
                final long previousState = instance.state;
                if ((!hasWorkInProgress(previousState) && isTerminated(previousState) && !hasUnsentWindow(previousState)) || isCancelled(previousState)) {
                    return previousState;
                }
                final long nextState = previousState | Long.MIN_VALUE;
                if (WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(instance, previousState, nextState)) {
                    return previousState;
                }
            }
        }
        
        static <T> long markWorkDone(final WindowTimeoutWithBackpressureSubscriber<T> instance, final long expectedState) {
            while (true) {
                final long currentState = instance.state;
                if (expectedState != currentState) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "fwd", currentState, currentState);
                    }
                    return currentState;
                }
                final long nextState = currentState ^ 0x1000000000000000L;
                if (WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(instance, currentState, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mwd", currentState, nextState);
                    }
                    return nextState;
                }
            }
        }
        
        static <T> long commitSent(final WindowTimeoutWithBackpressureSubscriber<T> instance, final long expectedState) {
            long currentState;
            long nextState;
            do {
                currentState = instance.state;
                final long clearState = currentState & 0xDFFFFFFFFFFFFFFFL;
                nextState = (clearState ^ ((expectedState == currentState) ? 1152921504606846976L : 0L));
            } while (!WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(instance, currentState, nextState));
            if (instance.logger != null) {
                instance.logger.log(instance.toString(), "cts", currentState, nextState);
            }
            return currentState;
        }
        
        static <T> long commitWork(final WindowTimeoutWithBackpressureSubscriber<T> instance, final long expectedState, final boolean setUnsentFlag) {
            long currentState;
            long nextState;
            do {
                currentState = instance.state;
                final long clearState = currentState & 0xFFFFFF00000FFFFFL & 0xDFFFFFFFFFFFFFFFL;
                nextState = ((clearState ^ ((expectedState == currentState) ? 1152921504606846976L : 0L)) | incrementActiveWindowIndex(currentState) | (setUnsentFlag ? 2305843009213693952L : 0L));
            } while (!WindowTimeoutWithBackpressureSubscriber.STATE.compareAndSet(instance, currentState, nextState));
            if (instance.logger != null) {
                instance.logger.log(instance.toString(), "ctw", currentState, nextState);
            }
            return currentState;
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(WindowTimeoutWithBackpressureSubscriber.class, "requested");
            STATE = AtomicLongFieldUpdater.newUpdater(WindowTimeoutWithBackpressureSubscriber.class, "state");
        }
    }
    
    static final class InnerWindow<T> extends Flux<T> implements InnerProducer<T>, Runnable
    {
        static final Disposable DISPOSED;
        @Nullable
        final StateLogger logger;
        final WindowTimeoutWithBackpressureSubscriber<T> parent;
        final int max;
        final Queue<T> queue;
        final long createTime;
        final int index;
        volatile long requested;
        static final AtomicLongFieldUpdater<InnerWindow> REQUESTED;
        volatile long state;
        static final AtomicLongFieldUpdater<InnerWindow> STATE;
        volatile Disposable timer;
        static final AtomicReferenceFieldUpdater<InnerWindow, Disposable> TIMER;
        CoreSubscriber<? super T> actual;
        Throwable error;
        int received;
        int produced;
        static final long FINALIZED_STATE = Long.MIN_VALUE;
        static final long TERMINATED_STATE = 4611686018427387904L;
        static final long PARENT_CANCELLED_STATE = 2305843009213693952L;
        static final long CANCELLED_STATE = 1152921504606846976L;
        static final long TIMEOUT_STATE = 576460752303423488L;
        static final long HAS_VALUES_STATE = 288230376151711744L;
        static final long HAS_SUBSCRIBER_STATE = 144115188075855872L;
        static final long HAS_SUBSCRIBER_SET_STATE = 72057594037927936L;
        static final long UNSENT_STATE = 36028797018963968L;
        static final long RECEIVED_MASK = 36028797002186752L;
        static final long WORK_IN_PROGRESS_MAX = 16777215L;
        static final long RECEIVED_SHIFT_BITS = 24L;
        
        InnerWindow(final int max, final WindowTimeoutWithBackpressureSubscriber<T> parent, final int index, final boolean markUnsent, @Nullable final StateLogger logger) {
            this.received = 0;
            this.produced = 0;
            this.max = max;
            this.parent = parent;
            this.queue = (Queue)Queues.get(max).get();
            this.index = index;
            this.logger = logger;
            if (markUnsent) {
                InnerWindow.STATE.lazySet(this, 36028797018963968L);
                if (this.logger != null) {
                    this.logger.log(this.toString(), "mct", 0L, 36028797018963968L);
                }
            }
            else if (this.logger != null) {
                this.logger.log(this.toString(), "mct", 0, 0);
            }
            this.createTime = parent.now();
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super T> actual) {
            long previousState = markSubscribedOnce((InnerWindow<Object>)this);
            if (hasSubscribedOnce(previousState)) {
                Operators.error(actual, new IllegalStateException("Only one subscriber allowed"));
                return;
            }
            (this.actual = actual).onSubscribe(this);
            previousState = markSubscriberSet((InnerWindow<Object>)this);
            if (isFinalized(previousState) || hasWorkInProgress(previousState)) {
                return;
            }
            if (!hasValues(previousState) && isTerminated(previousState)) {
                final Throwable t = this.error;
                if (t != null) {
                    actual.onError(t);
                }
                else {
                    actual.onComplete();
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            Operators.addCap(InnerWindow.REQUESTED, this, n);
            final long previousState = markHasRequest((InnerWindow<Object>)this);
            if (hasWorkInProgress(previousState) || isCancelled(previousState) || isFinalized(previousState)) {
                return;
            }
            if (hasValues(previousState)) {
                this.drain((previousState | 0x100000000000000L) + 1L);
            }
        }
        
        @Override
        public void cancel() {
            final long previousState = markCancelled((InnerWindow<Object>)this);
            if (isCancelled(previousState) || isFinalized(previousState) || hasWorkInProgress(previousState)) {
                return;
            }
            this.clearAndFinalize();
        }
        
        long sendCancel() {
            while (true) {
                final long state = this.state;
                if (isCancelledByParent(state)) {
                    return state;
                }
                final long cleanState = state & 0xFFFFFFFFFF000000L;
                final long nextState = cleanState | 0x4000000000000000L | 0x2000000000000000L | (hasSubscriberSet(state) ? (hasValues(state) ? incrementWork(state & 0xFFFFFFL) : Long.MIN_VALUE) : 0L);
                if (!InnerWindow.STATE.compareAndSet(this, state, nextState)) {
                    continue;
                }
                if (isFinalized(state)) {
                    return state;
                }
                if (!isTimeout(state)) {
                    final Disposable timer = InnerWindow.TIMER.getAndSet(this, InnerWindow.DISPOSED);
                    if (timer != null) {
                        timer.dispose();
                    }
                }
                if (hasSubscriberSet(state)) {
                    if (hasWorkInProgress(state)) {
                        return state;
                    }
                    if (isCancelled(state)) {
                        this.clearAndFinalize();
                        return state;
                    }
                    if (hasValues(state)) {
                        this.drain(nextState);
                    }
                    else {
                        this.actual.onComplete();
                    }
                }
                return state;
            }
        }
        
        boolean sendNext(final T t) {
            final int received = this.received + 1;
            if (received > this.max) {
                return false;
            }
            this.received = received;
            this.queue.offer(t);
            long previousState;
            long nextState;
            if (received == this.max) {
                previousState = markHasValuesAndTerminated((InnerWindow<Object>)this);
                nextState = (previousState | 0x4000000000000000L | 0x400000000000000L) + 1L;
                if (!isTimeout(previousState)) {
                    final Disposable timer = InnerWindow.TIMER.getAndSet(this, InnerWindow.DISPOSED);
                    if (timer != null) {
                        timer.dispose();
                    }
                    if (!isCancelledByParent(previousState)) {
                        this.parent.tryCreateNextWindow(this.index);
                    }
                }
            }
            else {
                previousState = markHasValues((InnerWindow<Object>)this);
                nextState = (previousState | 0x400000000000000L) + 1L;
            }
            if (!isFinalized(previousState)) {
                if (isTimeout(previousState) && isTerminated(previousState)) {
                    this.parent.s.request(1L);
                }
                if (hasSubscriberSet(previousState)) {
                    if (hasWorkInProgress(previousState)) {
                        return true;
                    }
                    if (isCancelled(previousState)) {
                        this.clearAndFinalize();
                        return true;
                    }
                    this.drain(nextState);
                }
                return true;
            }
            if (isCancelledByParent(previousState)) {
                this.clearQueue();
                return true;
            }
            if (isCancelled(previousState)) {
                this.clearQueue();
                this.parent.s.request(1L);
                return true;
            }
            if (this.queue.poll() != t) {
                this.parent.s.request(1L);
                return true;
            }
            return false;
        }
        
        long sendComplete() {
            final long previousState = markTerminated((InnerWindow<Object>)this);
            if (isFinalized(previousState) || isTerminated(previousState)) {
                return previousState;
            }
            if (!isTimeout(previousState)) {
                final Disposable timer = InnerWindow.TIMER.getAndSet(this, InnerWindow.DISPOSED);
                if (timer != null) {
                    timer.dispose();
                }
            }
            if (hasSubscriberSet(previousState)) {
                if (hasWorkInProgress(previousState)) {
                    return previousState;
                }
                if (isCancelled(previousState)) {
                    this.clearAndFinalize();
                    return previousState;
                }
                if (hasValues(previousState)) {
                    this.drain((previousState | 0x4000000000000000L) + 1L);
                }
                else {
                    this.actual.onComplete();
                }
            }
            return previousState;
        }
        
        long sendError(final Throwable error) {
            this.error = error;
            final long previousState = markTerminated((InnerWindow<Object>)this);
            if (isFinalized(previousState) || isTerminated(previousState)) {
                return previousState;
            }
            if (!isTimeout(previousState)) {
                final Disposable timer = InnerWindow.TIMER.getAndSet(this, InnerWindow.DISPOSED);
                if (timer != null) {
                    timer.dispose();
                }
            }
            if (hasSubscriberSet(previousState)) {
                if (hasWorkInProgress(previousState)) {
                    return previousState;
                }
                if (isCancelled(previousState)) {
                    this.clearAndFinalize();
                    return previousState;
                }
                if (hasValues(previousState)) {
                    this.drain((previousState | 0x4000000000000000L) + 1L);
                }
                else {
                    this.actual.onError(error);
                }
            }
            return previousState;
        }
        
        long sendSent() {
            final long previousState = markSent((InnerWindow<Object>)this);
            if (isFinalized(previousState) || (!isTerminated(previousState) && !isTimeout(previousState))) {
                return previousState;
            }
            if (hasSubscriberSet(previousState)) {
                if (hasWorkInProgress(previousState)) {
                    return previousState;
                }
                if (isCancelled(previousState)) {
                    this.clearAndFinalize();
                    return previousState;
                }
                if (hasValues(previousState)) {
                    this.drain(((previousState ^ 0x80000000000000L) | 0x4000000000000000L) + 1L);
                }
                else {
                    this.actual.onComplete();
                }
            }
            return previousState;
        }
        
        void drain(long expectedState) {
            final Queue<T> q = this.queue;
            final CoreSubscriber<? super T> a = this.actual;
            while (true) {
                final long r = this.requested;
                int e = 0;
                boolean empty = false;
                while (e < r) {
                    final T v = q.poll();
                    empty = (v == null);
                    if (this.checkTerminated(this.produced + e, a, v)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                    ++e;
                }
                this.produced += e;
                if (this.checkTerminated(this.produced, a, null)) {
                    return;
                }
                if (e != 0 && r != Long.MAX_VALUE) {
                    InnerWindow.REQUESTED.addAndGet(this, -e);
                }
                expectedState = markWorkDone((InnerWindow<Object>)this, expectedState, !empty);
                if (isCancelled(expectedState)) {
                    this.clearAndFinalize();
                    return;
                }
                if (!hasWorkInProgress(expectedState)) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final int totalProduced, final CoreSubscriber<? super T> actual, @Nullable final T value) {
            final long state = this.state;
            if (isCancelled(state)) {
                if (value != null) {
                    Operators.onDiscard(value, actual.currentContext());
                }
                this.clearAndFinalize();
                return true;
            }
            if (value != null || received(state) > totalProduced || !isTerminated(state)) {
                return false;
            }
            if (!this.markFinalized(state)) {
                return false;
            }
            final Throwable e = this.error;
            if (e != null) {
                actual.onError(e);
            }
            else {
                actual.onComplete();
            }
            return true;
        }
        
        void scheduleTimeout() {
            final Disposable nextTimer = this.parent.schedule(this, this.createTime);
            if (!InnerWindow.TIMER.compareAndSet(this, null, nextTimer)) {
                nextTimer.dispose();
            }
        }
        
        @Override
        public void run() {
            final long previousState = markTimeout((InnerWindow<Object>)this);
            if (isTerminated(previousState) || isCancelledByParent(previousState)) {
                return;
            }
            this.parent.tryCreateNextWindow(this.index);
        }
        
        void clearAndFinalize() {
            while (true) {
                final long state = this.state;
                this.clearQueue();
                if (isFinalized(state)) {
                    return;
                }
                final long nextState = ((state | Long.MIN_VALUE) & 0xFFFFFFFFFF000000L) ^ (hasValues(state) ? 288230376151711744L : 0L);
                if (InnerWindow.STATE.compareAndSet(this, state, nextState)) {
                    return;
                }
            }
        }
        
        boolean markFinalized(final long state) {
            final long nextState = ((state | Long.MIN_VALUE) & 0xFFFFFFFFFF000000L) ^ (hasValues(state) ? 288230376151711744L : 0L);
            return InnerWindow.STATE.compareAndSet(this, state, nextState);
        }
        
        void clearQueue() {
            final Queue<T> q = this.queue;
            final Context context = (this.actual != null) ? this.actual.currentContext() : this.parent.currentContext();
            T v;
            while ((v = q.poll()) != null) {
                Operators.onDiscard(v, context);
            }
        }
        
        static <T> long markSent(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isCancelled(state)) {
                    return state;
                }
                final long nextState = (state ^ 0x80000000000000L) | ((isTimeout(state) || isTerminated(state)) ? (0x4000000000000000L | (hasSubscriberSet(state) ? (hasValues(state) ? incrementWork(state & 0xFFFFFFL) : Long.MIN_VALUE) : 0L)) : 0L);
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mst", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static boolean isSent(final long state) {
            return (state & 0x80000000000000L) == 0x0L;
        }
        
        static <T> long markTimeout(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isTerminated(state)) {
                    return state;
                }
                final long nextState = state | 0x800000000000000L;
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mtt", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static boolean isTimeout(final long state) {
            return (state & 0x800000000000000L) == 0x800000000000000L;
        }
        
        static <T> long markCancelled(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isCancelled(state) || isFinalized(state)) {
                    return state;
                }
                final long cleanState = state & 0xFFFFFFFFFF000000L;
                final long nextState = cleanState | 0x1000000000000000L | 0x100000000000000L | incrementWork(state & 0xFFFFFFL);
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mcd", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static boolean isCancelled(final long state) {
            return (state & 0x1000000000000000L) == 0x1000000000000000L;
        }
        
        static boolean isCancelledByParent(final long state) {
            return (state & 0x2000000000000000L) == 0x2000000000000000L;
        }
        
        static <T> long markHasValues(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isFinalized(state)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "fhv", state, state);
                    }
                    return state;
                }
                long nextState;
                if (hasSubscriberSet(state)) {
                    final long cleanState = state & 0xFFFFFFFFFF000000L & 0xFF80000000FFFFFFL;
                    nextState = (cleanState | 0x400000000000000L | incrementReceived(state & 0x7FFFFFFF000000L) | incrementWork(state & 0xFFFFFFL));
                }
                else {
                    final long cleanState = state & 0xFFFFFFFFFF000000L & 0xFF80000000FFFFFFL;
                    nextState = (cleanState | 0x400000000000000L | incrementReceived(state & 0x7FFFFFFF000000L) | (hasWorkInProgress(state) ? incrementWork(state & 0xFFFFFFL) : 0L));
                }
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mhv", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static <T> long markHasValuesAndTerminated(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isFinalized(state)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "fht", state, state);
                    }
                    return state;
                }
                final long cleanState = state & 0xFFFFFFFFFF000000L & 0xFF80000000FFFFFFL;
                long nextState;
                if (hasSubscriberSet(state)) {
                    nextState = (cleanState | 0x400000000000000L | 0x4000000000000000L | incrementReceived(state & 0x7FFFFFFF000000L) | incrementWork(state & 0xFFFFFFL));
                }
                else {
                    nextState = (cleanState | 0x400000000000000L | 0x4000000000000000L | incrementReceived(state & 0x7FFFFFFF000000L) | (hasWorkInProgress(state) ? incrementWork(state & 0xFFFFFFL) : 0L));
                }
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "hvt", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static boolean hasValues(final long state) {
            return (state & 0x400000000000000L) == 0x400000000000000L;
        }
        
        static long received(final long state) {
            return (state & 0x7FFFFFFF000000L) >> 24;
        }
        
        static <T> long markHasRequest(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isCancelled(state) || isFinalized(state)) {
                    return state;
                }
                final long cleanState = state & 0xFFFFFFFFFF000000L;
                final long nextState = cleanState | 0x100000000000000L | (hasValues(state) ? incrementWork(state & 0xFFFFFFL) : 0L);
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mhr", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static <T> long markTerminated(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isFinalized(state) || isTerminated(state)) {
                    return state;
                }
                final long cleanState = state & 0xFFFFFFFFFF000000L;
                final long nextState = cleanState | 0x4000000000000000L | (hasSubscriberSet(state) ? (hasValues(state) ? incrementWork(state & 0xFFFFFFL) : Long.MIN_VALUE) : 0L);
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mtd", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static boolean isTerminated(final long state) {
            return (state & 0x4000000000000000L) == 0x4000000000000000L;
        }
        
        static long incrementWork(final long currentWork) {
            return (currentWork == 16777215L) ? 1L : (currentWork + 1L);
        }
        
        static long incrementReceived(final long currentWork) {
            return (currentWork >> 24) + 1L << 24;
        }
        
        static <T> long markSubscribedOnce(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (hasSubscribedOnce(state)) {
                    return state;
                }
                final long nextState = state | 0x200000000000000L;
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mso", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static boolean hasSubscribedOnce(final long state) {
            return (state & 0x200000000000000L) == 0x200000000000000L;
        }
        
        static <T> long markSubscriberSet(final InnerWindow<T> instance) {
            while (true) {
                final long state = instance.state;
                if (isFinalized(state) || hasWorkInProgress(state)) {
                    return state;
                }
                final long nextState = state | 0x100000000000000L | ((isTerminated(state) && !hasValues(state)) ? Long.MIN_VALUE : 0L);
                if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                    if (instance.logger != null) {
                        instance.logger.log(instance.toString(), "mss", state, nextState);
                    }
                    return state;
                }
            }
        }
        
        static boolean hasSubscriberSet(final long state) {
            return (state & 0x100000000000000L) == 0x100000000000000L;
        }
        
        static <T> long markWorkDone(final InnerWindow<T> instance, final long expectedState, final boolean hasValues) {
            final long state = instance.state;
            if (expectedState != state) {
                return state;
            }
            final long nextState = (state ^ (hasValues ? 0L : 288230376151711744L)) & 0xFFFFFFFFFF000000L;
            if (InnerWindow.STATE.compareAndSet(instance, state, nextState)) {
                if (instance.logger != null) {
                    instance.logger.log(instance.toString(), "mwd", state, nextState);
                }
                return nextState;
            }
            return instance.state;
        }
        
        static boolean hasWorkInProgress(final long state) {
            return (state & 0xFFFFFFL) > 0L;
        }
        
        static boolean isFinalized(final long state) {
            return (state & Long.MIN_VALUE) == Long.MIN_VALUE;
        }
        
        @Override
        public String toString() {
            return super.toString() + " " + this.index;
        }
        
        static {
            DISPOSED = Disposables.disposed();
            REQUESTED = AtomicLongFieldUpdater.newUpdater(InnerWindow.class, "requested");
            STATE = AtomicLongFieldUpdater.newUpdater(InnerWindow.class, "state");
            TIMER = AtomicReferenceFieldUpdater.newUpdater(InnerWindow.class, Disposable.class, "timer");
        }
    }
    
    static final class WindowTimeoutSubscriber<T> implements InnerOperator<T, Flux<T>>
    {
        final CoreSubscriber<? super Flux<T>> actual;
        final long timespan;
        final TimeUnit unit;
        final Scheduler scheduler;
        final int maxSize;
        final Scheduler.Worker worker;
        final Queue<Object> queue;
        Throwable error;
        volatile boolean done;
        volatile boolean cancelled;
        volatile long requested;
        static final AtomicLongFieldUpdater<WindowTimeoutSubscriber> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<WindowTimeoutSubscriber> WIP;
        int count;
        long producerIndex;
        Subscription s;
        Sinks.Many<T> window;
        volatile boolean terminated;
        volatile Disposable timer;
        static final AtomicReferenceFieldUpdater<WindowTimeoutSubscriber, Disposable> TIMER;
        
        WindowTimeoutSubscriber(final CoreSubscriber<? super Flux<T>> actual, final int maxSize, final long timespan, final TimeUnit unit, final Scheduler scheduler) {
            this.actual = actual;
            this.queue = Queues.unboundedMultiproducer().get();
            this.timespan = timespan;
            this.unit = unit;
            this.scheduler = scheduler;
            this.maxSize = maxSize;
            this.worker = scheduler.createWorker();
        }
        
        @Override
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            final Sinks.Many<T> w = this.window;
            return (w == null) ? Stream.empty() : Stream.of(Scannable.from(w));
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.CAPACITY) {
                return this.maxSize;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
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
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                final Subscriber<? super Flux<T>> a = this.actual;
                a.onSubscribe(this);
                if (this.cancelled) {
                    return;
                }
                final Sinks.Many<T> w = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                this.window = w;
                final long r = this.requested;
                if (r == 0L) {
                    a.onError(Operators.onOperatorError(s, Exceptions.failWithOverflow(), this.actual.currentContext()));
                    return;
                }
                a.onNext(w.asFlux());
                if (r != Long.MAX_VALUE) {
                    WindowTimeoutSubscriber.REQUESTED.decrementAndGet(this);
                }
                if (OperatorDisposables.replace(WindowTimeoutSubscriber.TIMER, this, this.newPeriod())) {
                    s.request(Long.MAX_VALUE);
                }
            }
        }
        
        Disposable newPeriod() {
            try {
                return this.worker.schedulePeriodically(new ConsumerIndexHolder(this.producerIndex, this), this.timespan, this.timespan, this.unit);
            }
            catch (final Exception e) {
                this.actual.onError(Operators.onRejectedExecution(e, this.s, null, null, this.actual.currentContext()));
                return Disposables.disposed();
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.terminated) {
                return;
            }
            if (WindowTimeoutSubscriber.WIP.get(this) == 0 && WindowTimeoutSubscriber.WIP.compareAndSet(this, 0, 1)) {
                Sinks.Many<T> w = this.window;
                w.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
                final int c = this.count + 1;
                if (c >= this.maxSize) {
                    ++this.producerIndex;
                    this.count = 0;
                    w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    final long r = this.requested;
                    if (r == 0L) {
                        this.window = null;
                        this.actual.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow(), t, this.actual.currentContext()));
                        this.timer.dispose();
                        this.worker.dispose();
                        return;
                    }
                    w = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                    this.window = w;
                    this.actual.onNext(w.asFlux());
                    if (r != Long.MAX_VALUE) {
                        WindowTimeoutSubscriber.REQUESTED.decrementAndGet(this);
                    }
                    final Disposable tm = this.timer;
                    tm.dispose();
                    final Disposable task = this.newPeriod();
                    if (!WindowTimeoutSubscriber.TIMER.compareAndSet(this, tm, task)) {
                        task.dispose();
                    }
                }
                else {
                    this.count = c;
                }
                if (WindowTimeoutSubscriber.WIP.decrementAndGet(this) == 0) {
                    return;
                }
            }
            else {
                this.queue.offer(t);
                if (!this.enter()) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            if (this.enter()) {
                this.drainLoop();
            }
            this.actual.onError(t);
            this.timer.dispose();
            this.worker.dispose();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            if (this.enter()) {
                this.drainLoop();
            }
            this.actual.onComplete();
            this.timer.dispose();
            this.worker.dispose();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(WindowTimeoutSubscriber.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
        }
        
        void drainLoop() {
            final Queue<Object> q = this.queue;
            final Subscriber<? super Flux<T>> a = this.actual;
            Sinks.Many<T> w = this.window;
            int missed = 1;
            while (!this.terminated) {
                final boolean d = this.done;
                final Object o = q.poll();
                final boolean empty = o == null;
                final boolean isHolder = o instanceof ConsumerIndexHolder;
                if (d && (empty || isHolder)) {
                    this.window = null;
                    q.clear();
                    final Throwable err = this.error;
                    if (err != null) {
                        w.emitError(err, Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    else {
                        w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    this.timer.dispose();
                    this.worker.dispose();
                    return;
                }
                if (empty) {
                    missed = WindowTimeoutSubscriber.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else if (isHolder) {
                    w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    this.count = 0;
                    w = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                    this.window = w;
                    final long r = this.requested;
                    if (r == 0L) {
                        this.window = null;
                        this.queue.clear();
                        a.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow(), this.actual.currentContext()));
                        this.timer.dispose();
                        this.worker.dispose();
                        return;
                    }
                    a.onNext(w.asFlux());
                    if (r == Long.MAX_VALUE) {
                        continue;
                    }
                    WindowTimeoutSubscriber.REQUESTED.decrementAndGet(this);
                }
                else {
                    w.emitNext((T)o, Sinks.EmitFailureHandler.FAIL_FAST);
                    final int c = this.count + 1;
                    if (c >= this.maxSize) {
                        ++this.producerIndex;
                        this.count = 0;
                        w.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        final long r2 = this.requested;
                        if (r2 == 0L) {
                            this.window = null;
                            a.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow(), o, this.actual.currentContext()));
                            this.timer.dispose();
                            this.worker.dispose();
                            return;
                        }
                        w = Sinks.unsafe().many().unicast().onBackpressureBuffer();
                        this.window = w;
                        this.actual.onNext(w.asFlux());
                        if (r2 != Long.MAX_VALUE) {
                            WindowTimeoutSubscriber.REQUESTED.decrementAndGet(this);
                        }
                        final Disposable tm = this.timer;
                        tm.dispose();
                        final Disposable task = this.newPeriod();
                        if (WindowTimeoutSubscriber.TIMER.compareAndSet(this, tm, task)) {
                            continue;
                        }
                        task.dispose();
                    }
                    else {
                        this.count = c;
                    }
                }
            }
            this.s.cancel();
            q.clear();
            this.timer.dispose();
            this.worker.dispose();
        }
        
        boolean enter() {
            return WindowTimeoutSubscriber.WIP.getAndIncrement(this) == 0;
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(WindowTimeoutSubscriber.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(WindowTimeoutSubscriber.class, "wip");
            TIMER = AtomicReferenceFieldUpdater.newUpdater(WindowTimeoutSubscriber.class, Disposable.class, "timer");
        }
        
        static final class ConsumerIndexHolder implements Runnable
        {
            final long index;
            final WindowTimeoutSubscriber<?> parent;
            
            ConsumerIndexHolder(final long index, final WindowTimeoutSubscriber<?> parent) {
                this.index = index;
                this.parent = parent;
            }
            
            @Override
            public void run() {
                final WindowTimeoutSubscriber<?> p = this.parent;
                if (!p.cancelled) {
                    p.queue.offer(this);
                }
                else {
                    p.terminated = true;
                    p.timer.dispose();
                    p.worker.dispose();
                }
                if (p.enter()) {
                    p.drainLoop();
                }
            }
        }
    }
}
