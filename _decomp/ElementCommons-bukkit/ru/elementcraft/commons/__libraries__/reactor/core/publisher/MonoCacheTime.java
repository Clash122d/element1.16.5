// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import java.time.Duration;

class MonoCacheTime<T> extends InternalMonoOperator<T, T> implements Runnable
{
    private static final Duration DURATION_INFINITE;
    private static final Logger LOGGER;
    final Function<? super Signal<T>, Duration> ttlGenerator;
    final Scheduler clock;
    volatile Signal<T> state;
    static final AtomicReferenceFieldUpdater<MonoCacheTime, Signal> STATE;
    static final Signal<?> EMPTY;
    
    MonoCacheTime(final Mono<? extends T> source, final Duration ttl, final Scheduler clock) {
        super(source);
        Objects.requireNonNull(ttl, "ttl must not be null");
        Objects.requireNonNull(clock, "clock must not be null");
        this.ttlGenerator = (ignoredSignal -> ttl);
        this.clock = clock;
        final Signal<T> state = (Signal<T>)MonoCacheTime.EMPTY;
        this.state = state;
    }
    
    MonoCacheTime(final Mono<? extends T> source) {
        this(source, sig -> MonoCacheTime.DURATION_INFINITE, Schedulers.immediate());
    }
    
    MonoCacheTime(final Mono<? extends T> source, final Function<? super Signal<T>, Duration> ttlGenerator, final Scheduler clock) {
        super(source);
        this.ttlGenerator = ttlGenerator;
        this.clock = clock;
        final Signal<T> state = (Signal<T>)MonoCacheTime.EMPTY;
        this.state = state;
    }
    
    MonoCacheTime(final Mono<? extends T> source, final Function<? super T, Duration> valueTtlGenerator, final Function<Throwable, Duration> errorTtlGenerator, final Supplier<Duration> emptyTtlGenerator, final Scheduler clock) {
        super(source);
        Objects.requireNonNull(valueTtlGenerator, "valueTtlGenerator must not be null");
        Objects.requireNonNull(errorTtlGenerator, "errorTtlGenerator must not be null");
        Objects.requireNonNull(emptyTtlGenerator, "emptyTtlGenerator must not be null");
        Objects.requireNonNull(clock, "clock must not be null");
        this.ttlGenerator = (sig -> {
            if (sig.isOnNext()) {
                return (Duration)valueTtlGenerator.apply(sig.get());
            }
            else if (sig.isOnError()) {
                return (Duration)errorTtlGenerator.apply(sig.getThrowable());
            }
            else {
                return (Duration)emptyTtlGenerator.get();
            }
        });
        this.clock = clock;
        final Signal<T> emptyState = (Signal<T>)MonoCacheTime.EMPTY;
        this.state = emptyState;
    }
    
    @Override
    public void run() {
        MonoCacheTime.LOGGER.debug("expired {}", this.state);
        final Signal<T> emptyState = (Signal<T>)MonoCacheTime.EMPTY;
        this.state = emptyState;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final CacheMonoSubscriber<T> inner = new CacheMonoSubscriber<T>(actual);
        actual.onSubscribe(inner);
        while (true) {
            final Signal<T> state = this.state;
            if (state == MonoCacheTime.EMPTY || state instanceof CoordinatorSubscriber) {
                boolean subscribe = false;
                CoordinatorSubscriber<T> coordinator;
                if (state == MonoCacheTime.EMPTY) {
                    coordinator = new CoordinatorSubscriber<T>(this);
                    if (!MonoCacheTime.STATE.compareAndSet(this, MonoCacheTime.EMPTY, coordinator)) {
                        continue;
                    }
                    subscribe = true;
                }
                else {
                    coordinator = (CoordinatorSubscriber)state;
                }
                if (!coordinator.add((Operators.MonoSubscriber<T, T>)inner)) {
                    continue;
                }
                if (inner.isCancelled()) {
                    coordinator.remove((Operators.MonoSubscriber<T, T>)inner);
                }
                else {
                    inner.coordinator = coordinator;
                }
                if (subscribe) {
                    this.source.subscribe((CoreSubscriber<? super I>)coordinator);
                    break;
                }
                break;
            }
            else {
                if (state.isOnNext()) {
                    inner.complete((T)state.get());
                    break;
                }
                if (state.isOnComplete()) {
                    inner.onComplete();
                    break;
                }
                inner.onError(state.getThrowable());
                break;
            }
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        DURATION_INFINITE = Duration.ofMillis(Long.MAX_VALUE);
        LOGGER = Loggers.getLogger(MonoCacheTime.class);
        STATE = AtomicReferenceFieldUpdater.newUpdater(MonoCacheTime.class, Signal.class, "state");
        EMPTY = new ImmutableSignal<Object>(Context.empty(), SignalType.ON_NEXT, null, null, null);
    }
    
    static final class CoordinatorSubscriber<T> implements InnerConsumer<T>, Signal<T>
    {
        final MonoCacheTime<T> main;
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, Subscription> S;
        volatile Operators.MonoSubscriber<T, T>[] subscribers;
        static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, Operators.MonoSubscriber[]> SUBSCRIBERS;
        private static final Operators.MonoSubscriber[] TERMINATED;
        private static final Operators.MonoSubscriber[] EMPTY;
        
        CoordinatorSubscriber(final MonoCacheTime<T> main) {
            this.main = main;
            this.subscribers = CoordinatorSubscriber.EMPTY;
        }
        
        @Override
        public Throwable getThrowable() {
            throw new UnsupportedOperationException("illegal signal use");
        }
        
        @Override
        public Subscription getSubscription() {
            throw new UnsupportedOperationException("illegal signal use");
        }
        
        @Override
        public T get() {
            throw new UnsupportedOperationException("illegal signal use");
        }
        
        @Override
        public SignalType getType() {
            throw new UnsupportedOperationException("illegal signal use");
        }
        
        @Override
        public ContextView getContextView() {
            throw new UnsupportedOperationException("illegal signal use: getContextView");
        }
        
        final boolean add(final Operators.MonoSubscriber<T, T> toAdd) {
            while (true) {
                final Operators.MonoSubscriber<T, T>[] a = this.subscribers;
                if (a == CoordinatorSubscriber.TERMINATED) {
                    return false;
                }
                final int n = a.length;
                final Operators.MonoSubscriber<T, T>[] b = new Operators.MonoSubscriber[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = toAdd;
                if (CoordinatorSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return true;
                }
            }
        }
        
        final void remove(final Operators.MonoSubscriber<T, T> toRemove) {
            while (true) {
                final Operators.MonoSubscriber<T, T>[] a = this.subscribers;
                if (a == CoordinatorSubscriber.TERMINATED || a == CoordinatorSubscriber.EMPTY) {
                    return;
                }
                final int n = a.length;
                int j = -1;
                for (int i = 0; i < n; ++i) {
                    if (a[i] == toRemove) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                Operators.MonoSubscriber<?, ?>[] b;
                if (n == 1) {
                    b = CoordinatorSubscriber.EMPTY;
                }
                else {
                    b = new Operators.MonoSubscriber[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                if (CoordinatorSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return;
                }
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.subscription, s)) {
                (this.subscription = s).request(Long.MAX_VALUE);
            }
        }
        
        private void signalCached(final Signal<T> signal) {
            Signal<T> signalToPropagate = signal;
            if (MonoCacheTime.STATE.compareAndSet(this.main, this, signal)) {
                Duration ttl = null;
                try {
                    ttl = this.main.ttlGenerator.apply(signal);
                }
                catch (final Throwable generatorError) {
                    signalToPropagate = Signal.error(generatorError);
                    MonoCacheTime.STATE.set(this.main, signalToPropagate);
                    if (signal.isOnError()) {
                        Exceptions.addSuppressed(generatorError, signal.getThrowable());
                    }
                }
                if (ttl != null) {
                    if (ttl.isZero()) {
                        this.main.run();
                    }
                    else if (!ttl.equals(MonoCacheTime.DURATION_INFINITE)) {
                        this.main.clock.schedule(this.main, ttl.toNanos(), TimeUnit.NANOSECONDS);
                    }
                }
                else {
                    if (signal.isOnNext()) {
                        Operators.onNextDropped(signal.get(), this.currentContext());
                    }
                    this.main.run();
                }
            }
            for (final Operators.MonoSubscriber<T, T> inner : CoordinatorSubscriber.SUBSCRIBERS.getAndSet(this, CoordinatorSubscriber.TERMINATED)) {
                if (signalToPropagate.isOnNext()) {
                    inner.complete(signalToPropagate.get());
                }
                else if (signalToPropagate.isOnError()) {
                    inner.onError(signalToPropagate.getThrowable());
                }
                else {
                    inner.onComplete();
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.main.state != this) {
                Operators.onNextDroppedMulticast(t, this.subscribers);
                return;
            }
            this.signalCached(Signal.next(t));
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.main.state != this) {
                Operators.onErrorDroppedMulticast(t, this.subscribers);
                return;
            }
            this.signalCached(Signal.error(t));
        }
        
        @Override
        public void onComplete() {
            this.signalCached(Signal.complete());
        }
        
        @Override
        public Context currentContext() {
            return Operators.multiSubscribersContext(this.subscribers);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, Subscription.class, "subscription");
            SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, (Class<Operators.MonoSubscriber[]>)Operators.MonoSubscriber[].class, "subscribers");
            TERMINATED = new Operators.MonoSubscriber[0];
            EMPTY = new Operators.MonoSubscriber[0];
        }
    }
    
    static final class CacheMonoSubscriber<T> extends Operators.MonoSubscriber<T, T>
    {
        CoordinatorSubscriber<T> coordinator;
        
        CacheMonoSubscriber(final CoreSubscriber<? super T> actual) {
            super(actual);
        }
        
        @Override
        public void cancel() {
            super.cancel();
            final CoordinatorSubscriber<T> coordinator = this.coordinator;
            if (coordinator != null) {
                coordinator.remove(this);
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
