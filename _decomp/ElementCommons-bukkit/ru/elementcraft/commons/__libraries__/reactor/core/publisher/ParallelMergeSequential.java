// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelMergeSequential<T> extends Flux<T> implements Scannable
{
    final ParallelFlux<? extends T> source;
    final int prefetch;
    final Supplier<Queue<T>> queueSupplier;
    
    ParallelMergeSequential(final ParallelFlux<? extends T> source, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.source = ParallelFlux.from(source);
        this.prefetch = prefetch;
        this.queueSupplier = queueSupplier;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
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
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final MergeSequentialMain<T> parent = new MergeSequentialMain<T>(actual, this.source.parallelism(), this.prefetch, this.queueSupplier);
        actual.onSubscribe(parent);
        this.source.subscribe(parent.subscribers);
    }
    
    static final class MergeSequentialMain<T> implements InnerProducer<T>
    {
        final MergeSequentialInner<T>[] subscribers;
        final Supplier<Queue<T>> queueSupplier;
        final CoreSubscriber<? super T> actual;
        static final AtomicReferenceFieldUpdater<MergeSequentialMain, Throwable> ERROR;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<MergeSequentialMain> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<MergeSequentialMain> REQUESTED;
        volatile boolean cancelled;
        volatile int done;
        static final AtomicIntegerFieldUpdater<MergeSequentialMain> DONE;
        volatile Throwable error;
        
        MergeSequentialMain(final CoreSubscriber<? super T> actual, final int n, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
            this.actual = actual;
            this.queueSupplier = queueSupplier;
            final MergeSequentialInner<T>[] a = new MergeSequentialInner[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new MergeSequentialInner<T>(this, prefetch);
            }
            this.subscribers = a;
            MergeSequentialMain.DONE.lazySet(this, n);
        }
        
        @Override
        public final CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Attr.TERMINATED) {
                return this.done == 0;
            }
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(MergeSequentialMain.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.cancelAll();
                if (MergeSequentialMain.WIP.getAndIncrement(this) == 0) {
                    this.cleanup();
                }
            }
        }
        
        void cancelAll() {
            for (final MergeSequentialInner<T> s : this.subscribers) {
                s.cancel();
            }
        }
        
        void cleanup() {
            for (final MergeSequentialInner<T> s : this.subscribers) {
                s.queue = null;
            }
        }
        
        void onNext(final MergeSequentialInner<T> inner, final T value) {
            if (this.wip == 0 && MergeSequentialMain.WIP.compareAndSet(this, 0, 1)) {
                if (this.requested != 0L) {
                    this.actual.onNext(value);
                    if (this.requested != Long.MAX_VALUE) {
                        MergeSequentialMain.REQUESTED.decrementAndGet(this);
                    }
                    inner.requestOne();
                }
                else {
                    final Queue<T> q = inner.getQueue(this.queueSupplier);
                    if (!q.offer(value)) {
                        this.onError(Operators.onOperatorError(this, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), value, this.actual.currentContext()));
                        return;
                    }
                }
                if (MergeSequentialMain.WIP.decrementAndGet(this) == 0) {
                    return;
                }
            }
            else {
                final Queue<T> q = inner.getQueue(this.queueSupplier);
                if (!q.offer(value)) {
                    this.onError(Operators.onOperatorError(this, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), value, this.actual.currentContext()));
                    return;
                }
                if (MergeSequentialMain.WIP.getAndIncrement(this) != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        void onError(final Throwable ex) {
            if (MergeSequentialMain.ERROR.compareAndSet(this, null, ex)) {
                this.cancelAll();
                this.drain();
            }
            else if (this.error != ex) {
                Operators.onErrorDropped(ex, this.actual.currentContext());
            }
        }
        
        void onComplete() {
            if (MergeSequentialMain.DONE.decrementAndGet(this) < 0) {
                return;
            }
            this.drain();
        }
        
        void drain() {
            if (MergeSequentialMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            this.drainLoop();
        }
        
        void drainLoop() {
            int missed = 1;
            final MergeSequentialInner<T>[] s = this.subscribers;
            final int n = s.length;
            final Subscriber<? super T> a = this.actual;
            while (true) {
                final long r = this.requested;
                long e = 0L;
            Label_0196:
                while (e != r) {
                    if (this.cancelled) {
                        this.cleanup();
                        return;
                    }
                    final Throwable ex = this.error;
                    if (ex != null) {
                        this.cleanup();
                        a.onError(ex);
                        return;
                    }
                    final boolean d = this.done == 0;
                    boolean empty = true;
                    for (final MergeSequentialInner<T> inner : s) {
                        final Queue<T> q = inner.queue;
                        if (q != null) {
                            final T v = q.poll();
                            if (v != null) {
                                empty = false;
                                a.onNext(v);
                                inner.requestOne();
                                if (++e == r) {
                                    break Label_0196;
                                }
                            }
                        }
                    }
                    if (d && empty) {
                        a.onComplete();
                        return;
                    }
                    if (empty) {
                        break;
                    }
                }
                if (e == r) {
                    if (this.cancelled) {
                        this.cleanup();
                        return;
                    }
                    final Throwable ex = this.error;
                    if (ex != null) {
                        this.cleanup();
                        a.onError(ex);
                        return;
                    }
                    final boolean d = this.done == 0;
                    boolean empty = true;
                    for (final MergeSequentialInner<T> inner : s) {
                        final Queue<T> q = inner.queue;
                        if (q != null && !q.isEmpty()) {
                            empty = false;
                            break;
                        }
                    }
                    if (d && empty) {
                        a.onComplete();
                        return;
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    MergeSequentialMain.REQUESTED.addAndGet(this, -e);
                }
                final int w = this.wip;
                if (w == missed) {
                    missed = MergeSequentialMain.WIP.addAndGet(this, -missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialMain.class, Throwable.class, "error");
            WIP = AtomicIntegerFieldUpdater.newUpdater(MergeSequentialMain.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(MergeSequentialMain.class, "requested");
            DONE = AtomicIntegerFieldUpdater.newUpdater(MergeSequentialMain.class, "done");
        }
    }
    
    static final class MergeSequentialInner<T> implements InnerConsumer<T>
    {
        final MergeSequentialMain<T> parent;
        final int prefetch;
        final int limit;
        long produced;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<MergeSequentialInner, Subscription> S;
        volatile Queue<T> queue;
        volatile boolean done;
        
        MergeSequentialInner(final MergeSequentialMain<T> parent, final int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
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
                return this.prefetch;
            }
            if (key == Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Attr.TERMINATED) {
                return this.done;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(MergeSequentialInner.S, this, s)) {
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.parent.onNext(this, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.onComplete();
        }
        
        void requestOne() {
            final long p = this.produced + 1L;
            if (p == this.limit) {
                this.produced = 0L;
                this.s.request(p);
            }
            else {
                this.produced = p;
            }
        }
        
        public void cancel() {
            Operators.terminate(MergeSequentialInner.S, this);
        }
        
        Queue<T> getQueue(final Supplier<Queue<T>> queueSupplier) {
            Queue<T> q = this.queue;
            if (q == null) {
                q = queueSupplier.get();
                this.queue = q;
            }
            return q;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialInner.class, Subscription.class, "s");
        }
    }
}
