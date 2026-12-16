// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelMergeReduce<T> extends Mono<T> implements Scannable, Fuseable
{
    final ParallelFlux<? extends T> source;
    final BiFunction<T, T, T> reducer;
    
    ParallelMergeReduce(final ParallelFlux<? extends T> source, final BiFunction<T, T, T> reducer) {
        this.source = ParallelFlux.from(source);
        this.reducer = reducer;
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
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final MergeReduceMain<T> parent = new MergeReduceMain<T>(this.source, actual, this.source.parallelism(), this.reducer);
        actual.onSubscribe(parent);
    }
    
    static final class MergeReduceMain<T> implements InnerProducer<T>, Fuseable, QueueSubscription<T>
    {
        final ParallelFlux<? extends T> source;
        final CoreSubscriber<? super T> actual;
        final MergeReduceInner<T>[] subscribers;
        final BiFunction<T, T, T> reducer;
        volatile SlotPair<T> current;
        static final AtomicReferenceFieldUpdater<MergeReduceMain, SlotPair> CURRENT;
        volatile int remaining;
        static final AtomicIntegerFieldUpdater<MergeReduceMain> REMAINING;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<MergeReduceMain, Throwable> ERROR;
        
        MergeReduceMain(final ParallelFlux<? extends T> source, final CoreSubscriber<? super T> actual, final int n, final BiFunction<T, T, T> reducer) {
            this.actual = actual;
            this.source = source;
            final MergeReduceInner<T>[] a = new MergeReduceInner[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new MergeReduceInner<T>(this, reducer);
            }
            this.subscribers = a;
            this.reducer = reducer;
            MergeReduceMain.REMAINING.lazySet(this, n | Integer.MIN_VALUE);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.TERMINATED) {
                return this.remaining == 0;
            }
            if (key == Attr.CANCELLED) {
                return this.remaining == Integer.MIN_VALUE;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Nullable
        SlotPair<T> addValue(final T value) {
            SlotPair<T> curr;
            int c;
            while (true) {
                curr = this.current;
                if (curr == null) {
                    curr = new SlotPair<T>();
                    if (!MergeReduceMain.CURRENT.compareAndSet(this, null, curr)) {
                        continue;
                    }
                }
                c = curr.tryAcquireSlot();
                if (c >= 0) {
                    break;
                }
                MergeReduceMain.CURRENT.compareAndSet(this, curr, null);
            }
            if (c == 0) {
                curr.first = value;
            }
            else {
                curr.second = value;
            }
            if (curr.releaseSlot()) {
                MergeReduceMain.CURRENT.compareAndSet(this, curr, null);
                return curr;
            }
            return null;
        }
        
        @Override
        public void cancel() {
            final int r = MergeReduceMain.REMAINING.getAndSet(this, Integer.MIN_VALUE);
            if ((r & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
                for (final MergeReduceInner<T> inner : this.subscribers) {
                    inner.cancel();
                }
            }
        }
        
        @Override
        public void request(final long n) {
            final int r = this.remaining;
            if ((r & Integer.MIN_VALUE) != Integer.MIN_VALUE) {
                return;
            }
            if (MergeReduceMain.REMAINING.compareAndSet(this, r, r & Integer.MAX_VALUE)) {
                this.source.subscribe(this.subscribers);
            }
        }
        
        void innerError(final Throwable ex) {
            if (MergeReduceMain.ERROR.compareAndSet(this, null, ex)) {
                this.cancel();
                this.actual.onError(ex);
            }
            else if (this.error != ex) {
                Operators.onErrorDropped(ex, this.actual.currentContext());
            }
        }
        
        void innerComplete(@Nullable T value) {
            if (value != null) {
                while (true) {
                    final SlotPair<T> sp = this.addValue(value);
                    if (sp == null) {
                        break;
                    }
                    try {
                        value = Objects.requireNonNull(this.reducer.apply(sp.first, sp.second), "The reducer returned a null value");
                    }
                    catch (final Throwable ex) {
                        this.innerError(Operators.onOperatorError(this, ex, this.actual.currentContext()));
                        return;
                    }
                }
            }
            if (decrementAndGet((MergeReduceMain<Object>)this) == 0) {
                final SlotPair<T> sp = this.current;
                MergeReduceMain.CURRENT.lazySet(this, null);
                if (sp != null) {
                    this.actual.onNext(sp.first);
                    this.actual.onComplete();
                }
                else {
                    this.actual.onComplete();
                }
            }
        }
        
        static <T> int decrementAndGet(final MergeReduceMain<T> instance) {
            int prev;
            int next;
            do {
                prev = instance.remaining;
                if (prev == Integer.MIN_VALUE) {
                    return Integer.MIN_VALUE;
                }
                next = prev - 1;
            } while (!MergeReduceMain.REMAINING.compareAndSet(instance, prev, next));
            return next;
        }
        
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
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
        
        static {
            CURRENT = AtomicReferenceFieldUpdater.newUpdater(MergeReduceMain.class, SlotPair.class, "current");
            REMAINING = AtomicIntegerFieldUpdater.newUpdater(MergeReduceMain.class, "remaining");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(MergeReduceMain.class, Throwable.class, "error");
        }
    }
    
    static final class MergeReduceInner<T> implements InnerConsumer<T>
    {
        final MergeReduceMain<T> parent;
        final BiFunction<T, T, T> reducer;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<MergeReduceInner, Subscription> S;
        T value;
        boolean done;
        
        MergeReduceInner(final MergeReduceMain<T> parent, final BiFunction<T, T, T> reducer) {
            this.parent = parent;
            this.reducer = reducer;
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
            if (key == Attr.TERMINATED) {
                return this.done;
            }
            if (key == Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Attr.BUFFERED) {
                return (this.value != null) ? 1 : 0;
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
            if (Operators.setOnce(MergeReduceInner.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            T v = this.value;
            if (v == null) {
                this.value = t;
            }
            else {
                try {
                    v = Objects.requireNonNull(this.reducer.apply(v, t), "The reducer returned a null value");
                }
                catch (final Throwable ex) {
                    this.onError(Operators.onOperatorError(this.s, ex, t, this.currentContext()));
                    return;
                }
                this.value = v;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.parent.actual.currentContext());
                return;
            }
            this.done = true;
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.innerComplete(this.value);
        }
        
        void cancel() {
            Operators.terminate(MergeReduceInner.S, this);
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(MergeReduceInner.class, Subscription.class, "s");
        }
    }
    
    static final class SlotPair<T>
    {
        T first;
        T second;
        volatile int acquireIndex;
        static final AtomicIntegerFieldUpdater<SlotPair> ACQ;
        volatile int releaseIndex;
        static final AtomicIntegerFieldUpdater<SlotPair> REL;
        
        int tryAcquireSlot() {
            while (true) {
                final int acquired = this.acquireIndex;
                if (acquired >= 2) {
                    return -1;
                }
                if (SlotPair.ACQ.compareAndSet(this, acquired, acquired + 1)) {
                    return acquired;
                }
            }
        }
        
        boolean releaseSlot() {
            return SlotPair.REL.incrementAndGet(this) == 2;
        }
        
        static {
            ACQ = AtomicIntegerFieldUpdater.newUpdater(SlotPair.class, "acquireIndex");
            REL = AtomicIntegerFieldUpdater.newUpdater(SlotPair.class, "releaseIndex");
        }
    }
}
