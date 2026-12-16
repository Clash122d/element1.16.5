// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.reactor.util.Loggers;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Consumer;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;

final class MonoCacheInvalidateWhen<T> extends InternalMonoOperator<T, T>
{
    private static final Logger LOGGER;
    final Function<? super T, Mono<Void>> invalidationTriggerGenerator;
    @Nullable
    final Consumer<? super T> invalidateHandler;
    volatile MonoCacheInvalidateIf.State<T> state;
    static final AtomicReferenceFieldUpdater<MonoCacheInvalidateWhen, MonoCacheInvalidateIf.State> STATE;
    
    MonoCacheInvalidateWhen(final Mono<T> source, final Function<? super T, Mono<Void>> invalidationTriggerGenerator, @Nullable final Consumer<? super T> invalidateHandler) {
        super(source);
        this.invalidationTriggerGenerator = Objects.requireNonNull(invalidationTriggerGenerator, "invalidationTriggerGenerator");
        this.invalidateHandler = invalidateHandler;
        final MonoCacheInvalidateIf.State<T> state = (MonoCacheInvalidateIf.State<T>)MonoCacheInvalidateIf.EMPTY_STATE;
        this.state = state;
    }
    
    boolean compareAndInvalidate(final MonoCacheInvalidateIf.State<T> expected) {
        if (MonoCacheInvalidateWhen.STATE.compareAndSet(this, expected, MonoCacheInvalidateIf.EMPTY_STATE)) {
            if (expected instanceof MonoCacheInvalidateIf.ValueState) {
                MonoCacheInvalidateWhen.LOGGER.trace("invalidated {}", expected.get());
                this.safeInvalidateHandler(expected.get());
            }
            return true;
        }
        return false;
    }
    
    void invalidate() {
        final MonoCacheInvalidateIf.State<T> oldState = MonoCacheInvalidateWhen.STATE.getAndSet(this, MonoCacheInvalidateIf.EMPTY_STATE);
        if (oldState instanceof MonoCacheInvalidateIf.ValueState) {
            MonoCacheInvalidateWhen.LOGGER.trace("invalidated {}", oldState.get());
            this.safeInvalidateHandler(oldState.get());
        }
    }
    
    void safeInvalidateHandler(@Nullable final T value) {
        if (value != null && this.invalidateHandler != null) {
            try {
                this.invalidateHandler.accept(value);
            }
            catch (final Throwable invalidateHandlerError) {
                MonoCacheInvalidateWhen.LOGGER.warnOrDebug(isVerbose -> {
                    String string;
                    if (isVerbose) {
                        string = "Failed to apply invalidate handler on value " + value;
                    }
                    else {
                        string = "Failed to apply invalidate handler";
                    }
                    return string;
                }, invalidateHandlerError);
            }
        }
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final CacheMonoSubscriber<T> inner = new CacheMonoSubscriber<T>(actual);
        actual.onSubscribe(inner);
        while (true) {
            final MonoCacheInvalidateIf.State<T> state = this.state;
            if (state != MonoCacheInvalidateIf.EMPTY_STATE && !(state instanceof CoordinatorSubscriber)) {
                inner.complete((T)state.get());
                return null;
            }
            boolean subscribe = false;
            CoordinatorSubscriber<T> coordinator;
            if (state == MonoCacheInvalidateIf.EMPTY_STATE) {
                coordinator = new CoordinatorSubscriber<T>(this);
                if (!MonoCacheInvalidateWhen.STATE.compareAndSet(this, MonoCacheInvalidateIf.EMPTY_STATE, coordinator)) {
                    continue;
                }
                subscribe = true;
            }
            else {
                coordinator = (CoordinatorSubscriber)state;
            }
            if (coordinator.add(inner)) {
                if (inner.isCancelled()) {
                    coordinator.remove(inner);
                }
                else {
                    inner.coordinator = coordinator;
                }
                if (subscribe) {
                    this.source.subscribe((CoreSubscriber<? super I>)coordinator);
                }
                return null;
            }
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        LOGGER = Loggers.getLogger(MonoCacheInvalidateWhen.class);
        STATE = AtomicReferenceFieldUpdater.newUpdater(MonoCacheInvalidateWhen.class, MonoCacheInvalidateIf.State.class, "state");
    }
    
    static final class CoordinatorSubscriber<T> implements InnerConsumer<T>, MonoCacheInvalidateIf.State<T>
    {
        final MonoCacheInvalidateWhen<T> main;
        Subscription subscription;
        volatile MonoCacheInvalidateWhen.CacheMonoSubscriber<T>[] subscribers;
        static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, MonoCacheInvalidateWhen.CacheMonoSubscriber[]> SUBSCRIBERS;
        private static final MonoCacheInvalidateWhen.CacheMonoSubscriber[] COORDINATOR_DONE;
        private static final MonoCacheInvalidateWhen.CacheMonoSubscriber[] COORDINATOR_INIT;
        
        CoordinatorSubscriber(final MonoCacheInvalidateWhen<T> main) {
            this.main = main;
            this.subscribers = CoordinatorSubscriber.COORDINATOR_INIT;
        }
        
        @Nullable
        @Override
        public T get() {
            throw new UnsupportedOperationException("coordinator State#get shouldn't be used");
        }
        
        @Override
        public void clear() {
        }
        
        final boolean add(final MonoCacheInvalidateWhen.CacheMonoSubscriber<T> toAdd) {
            while (true) {
                final MonoCacheInvalidateWhen.CacheMonoSubscriber<T>[] a = this.subscribers;
                if (a == CoordinatorSubscriber.COORDINATOR_DONE) {
                    return false;
                }
                final int n = a.length;
                final MonoCacheInvalidateWhen.CacheMonoSubscriber<T>[] b = new MonoCacheInvalidateWhen.CacheMonoSubscriber[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = toAdd;
                if (CoordinatorSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return true;
                }
            }
        }
        
        final void remove(final MonoCacheInvalidateWhen.CacheMonoSubscriber<T> toRemove) {
            while (true) {
                final MonoCacheInvalidateWhen.CacheMonoSubscriber<T>[] a = this.subscribers;
                if (a == CoordinatorSubscriber.COORDINATOR_DONE || a == CoordinatorSubscriber.COORDINATOR_INIT) {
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
                if (n == 1) {
                    if (CoordinatorSubscriber.SUBSCRIBERS.compareAndSet(this, a, CoordinatorSubscriber.COORDINATOR_DONE)) {
                        if (this.main.compareAndInvalidate(this)) {
                            this.subscription.cancel();
                        }
                        return;
                    }
                    continue;
                }
                else {
                    final MonoCacheInvalidateWhen.CacheMonoSubscriber<?>[] b = new MonoCacheInvalidateWhen.CacheMonoSubscriber[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                    if (CoordinatorSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                        return;
                    }
                    continue;
                }
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.subscription, s)) {
                (this.subscription = s).request(Long.MAX_VALUE);
            }
        }
        
        boolean cacheLoadFailure(final MonoCacheInvalidateIf.State<T> expected, final Throwable failure) {
            if (MonoCacheInvalidateWhen.STATE.compareAndSet(this.main, expected, MonoCacheInvalidateIf.EMPTY_STATE)) {
                for (final MonoCacheInvalidateWhen.CacheMonoSubscriber<T> inner : CoordinatorSubscriber.SUBSCRIBERS.getAndSet(this, CoordinatorSubscriber.COORDINATOR_DONE)) {
                    inner.onError(failure);
                }
                return true;
            }
            return false;
        }
        
        void cacheLoad(final T value) {
            final MonoCacheInvalidateIf.State<T> valueState = new MonoCacheInvalidateIf.ValueState<T>(value);
            if (MonoCacheInvalidateWhen.STATE.compareAndSet(this.main, this, valueState)) {
                Mono<Void> invalidateTrigger = null;
                try {
                    invalidateTrigger = Objects.requireNonNull(this.main.invalidationTriggerGenerator.apply(value), "invalidationTriggerGenerator produced a null trigger");
                }
                catch (final Throwable generatorError) {
                    if (this.cacheLoadFailure(valueState, generatorError)) {
                        this.main.safeInvalidateHandler(value);
                    }
                    return;
                }
                for (final MonoCacheInvalidateWhen.CacheMonoSubscriber<T> inner : CoordinatorSubscriber.SUBSCRIBERS.getAndSet(this, CoordinatorSubscriber.COORDINATOR_DONE)) {
                    inner.complete((T)value);
                }
                invalidateTrigger.subscribe(new TriggerSubscriber(this.main));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.main.state != this) {
                Operators.onNextDroppedMulticast(t, this.subscribers);
                return;
            }
            this.cacheLoad(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.main.state != this) {
                Operators.onErrorDroppedMulticast(t, this.subscribers);
                return;
            }
            this.cacheLoadFailure(this, t);
        }
        
        @Override
        public void onComplete() {
            if (this.main.state == this) {
                this.cacheLoadFailure(this, new NoSuchElementException("cacheInvalidateWhen expects a value, source completed empty"));
            }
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
            SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, (Class<MonoCacheInvalidateWhen.CacheMonoSubscriber[]>)MonoCacheInvalidateWhen.CacheMonoSubscriber[].class, "subscribers");
            COORDINATOR_DONE = new MonoCacheInvalidateWhen.CacheMonoSubscriber[0];
            COORDINATOR_INIT = new MonoCacheInvalidateWhen.CacheMonoSubscriber[0];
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
            if (key == Scannable.Attr.PARENT) {
                return this.coordinator.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
    
    static final class TriggerSubscriber implements InnerConsumer<Void>
    {
        final MonoCacheInvalidateWhen<?> main;
        
        TriggerSubscriber(final MonoCacheInvalidateWhen<?> main) {
            this.main = main;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            s.request(1L);
        }
        
        @Override
        public void onNext(final Void unused) {
        }
        
        @Override
        public void onError(final Throwable t) {
            MonoCacheInvalidateWhen.LOGGER.debug("Invalidation triggered by onError(" + t + ")");
            this.main.invalidate();
        }
        
        @Override
        public void onComplete() {
            this.main.invalidate();
        }
        
        @Override
        public Context currentContext() {
            return Context.empty();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.main;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.main.state == MonoCacheInvalidateIf.EMPTY_STATE || this.main.state instanceof CoordinatorSubscriber;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return 1;
            }
            return null;
        }
    }
}
