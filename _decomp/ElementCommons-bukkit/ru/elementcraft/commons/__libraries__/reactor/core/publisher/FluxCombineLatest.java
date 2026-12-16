// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxCombineLatest<T, R> extends Flux<R> implements Fuseable, SourceProducer<R>
{
    final Publisher<? extends T>[] array;
    final Iterable<? extends Publisher<? extends T>> iterable;
    final Function<Object[], R> combiner;
    final Supplier<? extends Queue<SourceAndArray>> queueSupplier;
    final int prefetch;
    
    FluxCombineLatest(final Publisher<? extends T>[] array, final Function<Object[], R> combiner, final Supplier<? extends Queue<SourceAndArray>> queueSupplier, final int prefetch) {
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.array = Objects.requireNonNull(array, "array");
        this.iterable = null;
        this.combiner = Objects.requireNonNull(combiner, "combiner");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.prefetch = prefetch;
    }
    
    FluxCombineLatest(final Iterable<? extends Publisher<? extends T>> iterable, final Function<Object[], R> combiner, final Supplier<? extends Queue<SourceAndArray>> queueSupplier, final int prefetch) {
        if (prefetch < 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.array = null;
        this.iterable = Objects.requireNonNull(iterable, "iterable");
        this.combiner = Objects.requireNonNull(combiner, "combiner");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.prefetch = prefetch;
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super R> actual) {
        Publisher<? extends T>[] a = this.array;
        int n;
        if (a == null) {
            n = 0;
            a = new Publisher[8];
            Iterator<? extends Publisher<? extends T>> it;
            try {
                it = Objects.requireNonNull(this.iterable.iterator(), "The iterator returned is null");
            }
            catch (final Throwable e) {
                Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
                return;
            }
            while (true) {
                boolean b;
                try {
                    b = it.hasNext();
                }
                catch (final Throwable e2) {
                    Operators.error(actual, Operators.onOperatorError(e2, actual.currentContext()));
                    return;
                }
                if (!b) {
                    break;
                }
                Publisher<? extends T> p;
                try {
                    p = Objects.requireNonNull((Publisher<? extends T>)it.next(), "The Publisher returned by the iterator is null");
                }
                catch (final Throwable e3) {
                    Operators.error(actual, Operators.onOperatorError(e3, actual.currentContext()));
                    return;
                }
                if (n == a.length) {
                    final Publisher<? extends T>[] c = new Publisher[n + (n >> 2)];
                    System.arraycopy(a, 0, c, 0, n);
                    a = c;
                }
                a[n++] = p;
            }
        }
        else {
            n = a.length;
        }
        if (n == 0) {
            Operators.complete(actual);
            return;
        }
        if (n == 1) {
            final Function<T, R> f = (Function<T, R>)(t -> this.combiner.apply(new Object[] { t }));
            if (a[0] instanceof Fuseable) {
                new FluxMapFuseable(Flux.from((Publisher<? extends T>)a[0]), f).subscribe((CoreSubscriber)actual);
                return;
            }
            if (!(actual instanceof QueueSubscription)) {
                new FluxMap(Flux.from((Publisher<? extends T>)a[0]), f).subscribe((CoreSubscriber)actual);
                return;
            }
        }
        Operators.toFluxOrMono((Publisher<?>[])a);
        final Queue<SourceAndArray> queue = (Queue<SourceAndArray>)this.queueSupplier.get();
        final CombineLatestCoordinator<T, R> coordinator = new CombineLatestCoordinator<T, R>(actual, this.combiner, n, queue, this.prefetch);
        actual.onSubscribe(coordinator);
        coordinator.subscribe(a, n);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PREFETCH) {
            return this.prefetch;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class CombineLatestCoordinator<T, R> implements QueueSubscription<R>, InnerProducer<R>
    {
        final Function<Object[], R> combiner;
        final CombineLatestInner<T>[] subscribers;
        final Queue<SourceAndArray> queue;
        final Object[] latest;
        final CoreSubscriber<? super R> actual;
        boolean outputFused;
        int nonEmptySources;
        int completedSources;
        volatile boolean cancelled;
        volatile long requested;
        static final AtomicLongFieldUpdater<CombineLatestCoordinator> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<CombineLatestCoordinator> WIP;
        volatile boolean done;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<CombineLatestCoordinator, Throwable> ERROR;
        
        CombineLatestCoordinator(final CoreSubscriber<? super R> actual, final Function<Object[], R> combiner, final int n, final Queue<SourceAndArray> queue, final int prefetch) {
            this.actual = actual;
            this.combiner = combiner;
            final CombineLatestInner<T>[] a = new CombineLatestInner[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new CombineLatestInner<T>(this, i, prefetch);
            }
            this.subscribers = a;
            this.latest = new Object[n];
            this.queue = queue;
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(CombineLatestCoordinator.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.cancelAll();
            if (CombineLatestCoordinator.WIP.getAndIncrement(this) == 0) {
                this.clear();
            }
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            return super.scanUnsafe(key);
        }
        
        void subscribe(final Publisher<? extends T>[] sources, final int n) {
            final CombineLatestInner<T>[] a = this.subscribers;
            for (int i = 0; i < n; ++i) {
                if (this.done || this.cancelled) {
                    return;
                }
                sources[i].subscribe(a[i]);
            }
        }
        
        void innerValue(final int index, final T value) {
            boolean replenishInsteadOfDrain;
            synchronized (this) {
                final Object[] os = this.latest;
                int localNonEmptySources = this.nonEmptySources;
                if (os[index] == null) {
                    ++localNonEmptySources;
                    this.nonEmptySources = localNonEmptySources;
                }
                os[index] = value;
                if (os.length == localNonEmptySources) {
                    final SourceAndArray sa = new SourceAndArray(this.subscribers[index], os.clone());
                    if (!this.queue.offer(sa)) {
                        this.innerError(Operators.onOperatorError(this, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), this.actual.currentContext()));
                        return;
                    }
                    replenishInsteadOfDrain = false;
                }
                else {
                    replenishInsteadOfDrain = true;
                }
            }
            if (replenishInsteadOfDrain) {
                this.subscribers[index].requestOne();
            }
            else {
                this.drain();
            }
        }
        
        void innerComplete(final int index) {
            synchronized (this) {
                final Object[] os = this.latest;
                if (os[index] != null) {
                    final int localCompletedSources = this.completedSources + 1;
                    if (localCompletedSources != os.length) {
                        this.completedSources = localCompletedSources;
                        return;
                    }
                    this.done = true;
                }
                else {
                    this.done = true;
                }
            }
            this.drain();
        }
        
        void innerError(final Throwable e) {
            if (Exceptions.addThrowable(CombineLatestCoordinator.ERROR, this, e)) {
                this.done = true;
                this.drain();
            }
            else {
                this.discardQueue(this.queue);
                Operators.onErrorDropped(e, this.actual.currentContext());
            }
        }
        
        void drainOutput() {
            final CoreSubscriber<? super R> a = this.actual;
            final Queue<SourceAndArray> q = this.queue;
            int missed = 1;
            while (!this.cancelled) {
                final Throwable ex = this.error;
                if (ex != null) {
                    this.discardQueue(q);
                    a.onError(ex);
                    return;
                }
                final boolean d = this.done;
                final boolean empty = q.isEmpty();
                if (!empty) {
                    a.onNext(null);
                }
                if (d && empty) {
                    a.onComplete();
                    return;
                }
                missed = CombineLatestCoordinator.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            this.discardQueue(q);
        }
        
        void drainAsync() {
            final Queue<SourceAndArray> q = this.queue;
            int missed = 1;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; e != r; ++e) {
                    final boolean d = this.done;
                    final SourceAndArray v = q.poll();
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    R w;
                    try {
                        w = Objects.requireNonNull(this.combiner.apply(v.array), "Combiner returned null");
                    }
                    catch (Throwable ex) {
                        final Context ctx = this.actual.currentContext();
                        Operators.onDiscardMultiple(Stream.of(v.array), ctx);
                        ex = Operators.onOperatorError(this, ex, v.array, ctx);
                        Exceptions.addThrowable(CombineLatestCoordinator.ERROR, this, ex);
                        ex = Exceptions.terminate(CombineLatestCoordinator.ERROR, this);
                        this.actual.onError(ex);
                        return;
                    }
                    this.actual.onNext(w);
                    v.source.requestOne();
                }
                if (e == r && this.checkTerminated(this.done, q.isEmpty(), q)) {
                    return;
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    CombineLatestCoordinator.REQUESTED.addAndGet(this, -e);
                }
                missed = CombineLatestCoordinator.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drain() {
            if (CombineLatestCoordinator.WIP.getAndIncrement(this) != 0) {
                return;
            }
            if (this.outputFused) {
                this.drainOutput();
            }
            else {
                this.drainAsync();
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Queue<SourceAndArray> q) {
            if (this.cancelled) {
                this.cancelAll();
                this.discardQueue(q);
                return true;
            }
            if (d) {
                final Throwable e = Exceptions.terminate(CombineLatestCoordinator.ERROR, this);
                if (e != null && e != Exceptions.TERMINATED) {
                    this.cancelAll();
                    this.discardQueue(q);
                    this.actual.onError(e);
                    return true;
                }
                if (empty) {
                    this.cancelAll();
                    this.actual.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        void cancelAll() {
            for (final CombineLatestInner<T> inner : this.subscribers) {
                inner.cancel();
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = requestedMode & 0x2;
            this.outputFused = (m != 0);
            return m;
        }
        
        @Nullable
        @Override
        public R poll() {
            final SourceAndArray e = this.queue.poll();
            if (e == null) {
                return null;
            }
            final R r = this.combiner.apply(e.array);
            e.source.requestOne();
            return r;
        }
        
        private void discardQueue(final Queue<SourceAndArray> q) {
            Operators.onDiscardQueueWithClear(q, this.actual.currentContext(), SourceAndArray::toStream);
        }
        
        @Override
        public void clear() {
            this.discardQueue(this.queue);
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(CombineLatestCoordinator.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(CombineLatestCoordinator.class, "wip");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(CombineLatestCoordinator.class, Throwable.class, "error");
        }
    }
    
    static final class CombineLatestInner<T> implements InnerConsumer<T>
    {
        final CombineLatestCoordinator<T, ?> parent;
        final int index;
        final int prefetch;
        final int limit;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<CombineLatestInner, Subscription> S;
        int produced;
        
        CombineLatestInner(final CombineLatestCoordinator<T, ?> parent, final int index, final int prefetch) {
            this.parent = parent;
            this.index = index;
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
        }
        
        @Override
        public Context currentContext() {
            return this.parent.actual.currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(CombineLatestInner.S, this, s)) {
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.parent.innerValue(this.index, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }
        
        public void cancel() {
            Operators.terminate(CombineLatestInner.S, this);
        }
        
        void requestOne() {
            final int p = this.produced + 1;
            if (p == this.limit) {
                this.produced = 0;
                this.s.request(p);
            }
            else {
                this.produced = p;
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(CombineLatestInner.class, Subscription.class, "s");
        }
    }
    
    static final class SourceAndArray
    {
        final CombineLatestInner<?> source;
        final Object[] array;
        
        SourceAndArray(final CombineLatestInner<?> source, final Object[] array) {
            this.source = source;
            this.array = array;
        }
        
        final Stream<?> toStream() {
            return Stream.of((Object[])this.array);
        }
    }
}
