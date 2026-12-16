// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelThen extends Mono<Void> implements Scannable, Fuseable
{
    final ParallelFlux<?> source;
    
    ParallelThen(final ParallelFlux<?> source) {
        this.source = ParallelFlux.from(source);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Void> actual) {
        final ThenMain parent = new ThenMain(actual, this.source);
        actual.onSubscribe(parent);
    }
    
    static final class ThenMain implements InnerProducer<Void>, Fuseable, QueueSubscription<Void>
    {
        final ThenInner[] subscribers;
        final CoreSubscriber<? super Void> actual;
        final ParallelFlux<?> source;
        volatile long state;
        static final AtomicLongFieldUpdater<ThenMain> STATE;
        static final long CANCELLED_FLAG = Long.MIN_VALUE;
        static final long REQUESTED_FLAG = 4611686018427387904L;
        static final long INNER_COMPLETED_MAX = 2147483647L;
        
        ThenMain(final CoreSubscriber<? super Void> actual, final ParallelFlux<?> source) {
            this.actual = actual;
            this.source = source;
            final int n = source.parallelism();
            final ThenInner[] a = new ThenInner[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new ThenInner(this);
            }
            this.subscribers = a;
        }
        
        @Override
        public CoreSubscriber<? super Void> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.TERMINATED) {
                return innersCompletedCount(this.state) == this.source.parallelism();
            }
            if (key == Attr.CANCELLED) {
                return isCancelled(this.state) && innersCompletedCount(this.state) != this.source.parallelism();
            }
            if (key == Attr.PREFETCH) {
                return 0;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void cancel() {
            final long previousState = markCancelled(this);
            if (isCancelled(previousState) || !isRequestedOnce(previousState)) {
                return;
            }
            for (final ThenInner inner : this.subscribers) {
                inner.cancel();
            }
        }
        
        @Override
        public void request(final long n) {
            if (!ThenMain.STATE.compareAndSet(this, 0L, 4611686018427387904L)) {
                return;
            }
            this.source.subscribe(this.subscribers);
        }
        
        void innerError(final Throwable ex, final ThenInner innerCaller) {
            final long previousState = markForceTerminated(this);
            final int n = this.source.parallelism();
            if (isCancelled(previousState) || innersCompletedCount(previousState) == n) {
                return;
            }
            for (final ThenInner inner : this.subscribers) {
                if (inner != innerCaller) {
                    inner.cancel();
                }
            }
            this.actual.onError(ex);
        }
        
        void innerComplete() {
            final long previousState = markInnerCompleted(this);
            final int n = this.source.parallelism();
            final int innersCompletedCount = innersCompletedCount(previousState);
            if (isCancelled(previousState) || innersCompletedCount == n) {
                return;
            }
            if (innersCompletedCount + 1 == n) {
                this.actual.onComplete();
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public Void poll() {
            return null;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public void clear() {
        }
        
        static long markForceTerminated(final ThenMain instance) {
            final int n = instance.source.parallelism();
            while (true) {
                final long state = instance.state;
                if (isCancelled(state) || innersCompletedCount(state) == n) {
                    return state;
                }
                final long nextState = (state & 0xFFFFFFFF80000000L) | Long.MIN_VALUE | (long)n;
                if (ThenMain.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static boolean isRequestedOnce(final long state) {
            return (state & 0x4000000000000000L) == 0x4000000000000000L;
        }
        
        static long markCancelled(final ThenMain instance) {
            final int n = instance.source.parallelism();
            while (true) {
                final long state = instance.state;
                if (isCancelled(state) || innersCompletedCount(state) == n) {
                    return state;
                }
                final long nextState = state | Long.MIN_VALUE;
                if (ThenMain.STATE.weakCompareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static boolean isCancelled(final long state) {
            return (state & Long.MIN_VALUE) == Long.MIN_VALUE;
        }
        
        static int innersCompletedCount(final long state) {
            return (int)(state & 0x7FFFFFFFL);
        }
        
        static long markInnerCompleted(final ThenMain instance) {
            final int n = instance.source.parallelism();
            while (true) {
                final long state = instance.state;
                if (isCancelled(state) || innersCompletedCount(state) == n) {
                    return state;
                }
                final long nextState = state + 1L;
                if (ThenMain.STATE.compareAndSet(instance, state, nextState)) {
                    return state;
                }
            }
        }
        
        static {
            STATE = AtomicLongFieldUpdater.newUpdater(ThenMain.class, "state");
        }
    }
    
    static final class ThenInner implements InnerConsumer<Object>
    {
        final ThenMain parent;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<ThenInner, Subscription> S;
        
        ThenInner(final ThenMain parent) {
            this.parent = parent;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(ThenInner.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final Object t) {
            Operators.onDiscard(t, this.parent.actual.currentContext());
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(t, this);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete();
        }
        
        void cancel() {
            Operators.terminate(ThenInner.S, this);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(ThenInner.class, Subscription.class, "s");
        }
    }
}
