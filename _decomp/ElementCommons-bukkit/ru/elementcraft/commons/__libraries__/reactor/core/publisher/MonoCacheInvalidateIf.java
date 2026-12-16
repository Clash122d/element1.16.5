// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Predicate;

final class MonoCacheInvalidateIf<T> extends InternalMonoOperator<T, T>
{
    static final State<?> EMPTY_STATE;
    final Predicate<? super T> shouldInvalidatePredicate;
    volatile State<T> state;
    static final AtomicReferenceFieldUpdater<MonoCacheInvalidateIf, State> STATE;
    
    MonoCacheInvalidateIf(final Mono<T> source, final Predicate<? super T> invalidationPredicate) {
        super(source);
        this.shouldInvalidatePredicate = Objects.requireNonNull(invalidationPredicate, "invalidationPredicate");
        final State<T> state = (State<T>)MonoCacheInvalidateIf.EMPTY_STATE;
        this.state = state;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final CacheMonoSubscriber<T> inner = new CacheMonoSubscriber<T>(actual);
        while (true) {
            final State<T> state = this.state;
            if (state != MonoCacheInvalidateIf.EMPTY_STATE && !(state instanceof CoordinatorSubscriber)) {
                final T cached = state.get();
                try {
                    final boolean invalidated = this.shouldInvalidatePredicate.test(cached);
                    if (invalidated) {
                        if (!MonoCacheInvalidateIf.STATE.compareAndSet(this, state, MonoCacheInvalidateIf.EMPTY_STATE)) {
                            continue;
                        }
                        Operators.onDiscard(cached, actual.currentContext());
                        continue;
                    }
                }
                catch (final Throwable error) {
                    if (MonoCacheInvalidateIf.STATE.compareAndSet(this, state, MonoCacheInvalidateIf.EMPTY_STATE)) {
                        Operators.onDiscard(cached, actual.currentContext());
                        Operators.error(actual, error);
                        return null;
                    }
                }
                actual.onSubscribe(inner);
                inner.complete((T)state.get());
                return null;
            }
            boolean connectToUpstream = false;
            CoordinatorSubscriber<T> coordinator;
            if (state == MonoCacheInvalidateIf.EMPTY_STATE) {
                coordinator = new CoordinatorSubscriber<T>(this, (Mono<? extends T>)this.source);
                if (!MonoCacheInvalidateIf.STATE.compareAndSet(this, MonoCacheInvalidateIf.EMPTY_STATE, coordinator)) {
                    continue;
                }
                connectToUpstream = true;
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
                    actual.onSubscribe(inner);
                }
                if (connectToUpstream) {
                    coordinator.delayedSubscribe();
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
        EMPTY_STATE = new State<Object>() {
            @Nullable
            @Override
            public Object get() {
                return null;
            }
            
            @Override
            public void clear() {
            }
        };
        STATE = AtomicReferenceFieldUpdater.newUpdater(MonoCacheInvalidateIf.class, State.class, "state");
    }
    
    static final class ValueState<T> implements State<T>
    {
        @Nullable
        T value;
        
        ValueState(final T value) {
            this.value = value;
        }
        
        @Nullable
        @Override
        public T get() {
            return this.value;
        }
        
        @Override
        public void clear() {
            this.value = null;
        }
    }
    
    static final class CoordinatorSubscriber<T> implements InnerConsumer<T>, State<T>
    {
        final MonoCacheInvalidateIf<T> main;
        final Mono<? extends T> source;
        boolean done;
        volatile Subscription upstream;
        static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, Subscription> UPSTREAM;
        volatile CacheMonoSubscriber<T>[] subscribers;
        static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, CacheMonoSubscriber[]> SUBSCRIBERS;
        private static final CacheMonoSubscriber[] COORDINATOR_DONE;
        private static final CacheMonoSubscriber[] COORDINATOR_INIT;
        
        CoordinatorSubscriber(final MonoCacheInvalidateIf<T> main, final Mono<? extends T> source) {
            this.done = false;
            this.main = main;
            this.source = source;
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
        
        final boolean add(final CacheMonoSubscriber<T> toAdd) {
            while (true) {
                final CacheMonoSubscriber<T>[] a = this.subscribers;
                if (a == CoordinatorSubscriber.COORDINATOR_DONE) {
                    return false;
                }
                final int n = a.length;
                final CacheMonoSubscriber<T>[] b = new CacheMonoSubscriber[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = toAdd;
                if (CoordinatorSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return true;
                }
            }
        }
        
        final void remove(final CacheMonoSubscriber<T> toRemove) {
            while (true) {
                final CacheMonoSubscriber<T>[] a = this.subscribers;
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
                        this.upstream.cancel();
                        MonoCacheInvalidateIf.STATE.compareAndSet(this.main, this, MonoCacheInvalidateIf.EMPTY_STATE);
                        return;
                    }
                    continue;
                }
                else {
                    final CacheMonoSubscriber<?>[] b = new CacheMonoSubscriber[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                    if (CoordinatorSubscriber.SUBSCRIBERS.compareAndSet(this, a, b)) {
                        return;
                    }
                    continue;
                }
            }
        }
        
        void delayedSubscribe() {
            final Subscription old = CoordinatorSubscriber.UPSTREAM.getAndSet(this, null);
            if (old != null && old != Operators.cancelledSubscription()) {
                old.cancel();
            }
            this.source.subscribe(this);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (CoordinatorSubscriber.UPSTREAM.compareAndSet(this, null, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.main.state != this || this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            this.done = true;
            final State<T> valueState = new ValueState<T>(t);
            if (MonoCacheInvalidateIf.STATE.compareAndSet(this.main, this, valueState)) {
                for (final CacheMonoSubscriber<T> inner : CoordinatorSubscriber.SUBSCRIBERS.getAndSet(this, CoordinatorSubscriber.COORDINATOR_DONE)) {
                    inner.complete((T)t);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.main.state != this || this.done) {
                Operators.onErrorDropped(t, this.currentContext());
                return;
            }
            if (MonoCacheInvalidateIf.STATE.compareAndSet(this.main, this, MonoCacheInvalidateIf.EMPTY_STATE)) {
                for (final CacheMonoSubscriber<T> inner : CoordinatorSubscriber.SUBSCRIBERS.getAndSet(this, CoordinatorSubscriber.COORDINATOR_DONE)) {
                    inner.onError(t);
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                this.done = false;
                return;
            }
            if (MonoCacheInvalidateIf.STATE.compareAndSet(this.main, this, MonoCacheInvalidateIf.EMPTY_STATE)) {
                for (final CacheMonoSubscriber<T> inner : CoordinatorSubscriber.SUBSCRIBERS.getAndSet(this, CoordinatorSubscriber.COORDINATOR_DONE)) {
                    inner.onError(new NoSuchElementException("cacheInvalidateWhen expects a value, source completed empty"));
                }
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
            UPSTREAM = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, Subscription.class, "upstream");
            SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, (Class<CacheMonoSubscriber[]>)CacheMonoSubscriber[].class, "subscribers");
            COORDINATOR_DONE = new CacheMonoSubscriber[0];
            COORDINATOR_INIT = new CacheMonoSubscriber[0];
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
    
    interface State<T>
    {
        @Nullable
        T get();
        
        void clear();
    }
}
