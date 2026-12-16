// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxMergeSequential<T, R> extends InternalFluxOperator<T, R>
{
    final FluxConcatMap.ErrorMode errorMode;
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;
    final Supplier<Queue<MergeSequentialInner<R>>> queueSupplier;
    
    FluxMergeSequential(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch, final FluxConcatMap.ErrorMode errorMode) {
        this(source, mapper, maxConcurrency, prefetch, errorMode, Queues.get(Math.max(prefetch, maxConcurrency)));
    }
    
    FluxMergeSequential(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch, final FluxConcatMap.ErrorMode errorMode, final Supplier<Queue<MergeSequentialInner<R>>> queueSupplier) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        if (maxConcurrency <= 0) {
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + maxConcurrency);
        }
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.maxConcurrency = maxConcurrency;
        this.prefetch = prefetch;
        this.errorMode = errorMode;
        this.queueSupplier = queueSupplier;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (FluxFlatMap.trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, false, false)) {
            return null;
        }
        return new MergeSequentialMain<Object, Object>(actual, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode, (Supplier<Queue<MergeSequentialInner<?>>>)this.queueSupplier);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MergeSequentialMain<T, R> implements InnerOperator<T, R>
    {
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final int maxConcurrency;
        final int prefetch;
        final Queue<MergeSequentialInner<R>> subscribers;
        final FluxConcatMap.ErrorMode errorMode;
        final CoreSubscriber<? super R> actual;
        Subscription s;
        volatile boolean done;
        volatile boolean cancelled;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<MergeSequentialMain, Throwable> ERROR;
        MergeSequentialInner<R> current;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<MergeSequentialMain> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<MergeSequentialMain> REQUESTED;
        
        MergeSequentialMain(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch, final FluxConcatMap.ErrorMode errorMode, final Supplier<Queue<MergeSequentialInner<R>>> queueSupplier) {
            this.actual = actual;
            this.mapper = mapper;
            this.maxConcurrency = maxConcurrency;
            this.prefetch = prefetch;
            this.errorMode = errorMode;
            this.subscribers = queueSupplier.get();
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.subscribers.peek());
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done && this.subscribers.isEmpty();
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.errorMode != FluxConcatMap.ErrorMode.IMMEDIATE;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.maxConcurrency;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.subscribers.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request((this.maxConcurrency == Integer.MAX_VALUE) ? Long.MAX_VALUE : ((long)this.maxConcurrency));
            }
        }
        
        @Override
        public void onNext(final T t) {
            Publisher<? extends R> publisher;
            try {
                publisher = (Publisher<? extends R>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)this.mapper.apply(t), "publisher"));
            }
            catch (final Throwable ex) {
                this.onError(Operators.onOperatorError(this.s, ex, t, this.actual.currentContext()));
                return;
            }
            final MergeSequentialInner<R> inner = new MergeSequentialInner<R>(this, this.prefetch);
            if (this.cancelled) {
                return;
            }
            if (!this.subscribers.offer(inner)) {
                final int badSize = this.subscribers.size();
                inner.cancel();
                this.drainAndCancel();
                this.onError(Operators.onOperatorError(this.s, new IllegalStateException("Too many subscribers for fluxMergeSequential on item: " + t + "; subscribers: " + badSize), t, this.actual.currentContext()));
                return;
            }
            if (this.cancelled) {
                return;
            }
            publisher.subscribe(inner);
            if (this.cancelled) {
                inner.cancel();
                this.drainAndCancel();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (Exceptions.addThrowable(MergeSequentialMain.ERROR, this, t)) {
                this.done = true;
                this.drain();
            }
            else {
                Operators.onErrorDropped(t, this.actual.currentContext());
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.s.cancel();
            this.drainAndCancel();
        }
        
        void drainAndCancel() {
            if (MergeSequentialMain.WIP.getAndIncrement(this) == 0) {
                do {
                    this.cancelAll();
                } while (MergeSequentialMain.WIP.decrementAndGet(this) != 0);
            }
        }
        
        void cancelAll() {
            final MergeSequentialInner<R> c = this.current;
            if (c != null) {
                c.cancel();
            }
            MergeSequentialInner<R> inner;
            while ((inner = this.subscribers.poll()) != null) {
                inner.cancel();
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(MergeSequentialMain.REQUESTED, this, n);
                this.drain();
            }
        }
        
        void innerNext(final MergeSequentialInner<R> inner, final R value) {
            if (inner.queue().offer(value)) {
                this.drain();
            }
            else {
                inner.cancel();
                this.onError(Operators.onOperatorError(null, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), value, this.actual.currentContext()));
            }
        }
        
        void innerError(final MergeSequentialInner<R> inner, Throwable e) {
            e = Operators.onNextInnerError(e, this.currentContext(), this.s);
            if (e != null) {
                if (Exceptions.addThrowable(MergeSequentialMain.ERROR, this, e)) {
                    inner.setDone();
                    if (this.errorMode != FluxConcatMap.ErrorMode.END) {
                        this.s.cancel();
                    }
                    this.drain();
                }
                else {
                    Operators.onErrorDropped(e, this.actual.currentContext());
                }
            }
            else {
                inner.setDone();
                this.drain();
            }
        }
        
        void innerComplete(final MergeSequentialInner<R> inner) {
            inner.setDone();
            this.drain();
        }
        
        void drain() {
            if (MergeSequentialMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            MergeSequentialInner<R> inner = this.current;
            final Subscriber<? super R> a = this.actual;
            final FluxConcatMap.ErrorMode em = this.errorMode;
            while (true) {
                final long r = this.requested;
                long e = 0L;
                if (inner == null) {
                    if (em != FluxConcatMap.ErrorMode.END) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            this.cancelAll();
                            a.onError(ex);
                            return;
                        }
                    }
                    final boolean outerDone = this.done;
                    inner = this.subscribers.poll();
                    if (outerDone && inner == null) {
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            a.onError(ex2);
                        }
                        else {
                            a.onComplete();
                        }
                        return;
                    }
                    if (inner != null) {
                        this.current = inner;
                    }
                }
                boolean continueNextSource = false;
                if (inner != null) {
                    final Queue<R> q = inner.queue();
                    if (q != null) {
                        while (e != r) {
                            if (this.cancelled) {
                                this.cancelAll();
                                return;
                            }
                            if (em == FluxConcatMap.ErrorMode.IMMEDIATE) {
                                final Throwable ex3 = this.error;
                                if (ex3 != null) {
                                    this.current = null;
                                    inner.cancel();
                                    this.cancelAll();
                                    a.onError(ex3);
                                    return;
                                }
                            }
                            final boolean d = inner.isDone();
                            R v;
                            try {
                                v = q.poll();
                            }
                            catch (Throwable ex4) {
                                this.current = null;
                                inner.cancel();
                                ex4 = Operators.onOperatorError(ex4, this.actual.currentContext());
                                this.cancelAll();
                                a.onError(ex4);
                                return;
                            }
                            final boolean empty = v == null;
                            if (d && empty) {
                                inner = null;
                                this.current = null;
                                this.s.request(1L);
                                continueNextSource = true;
                                break;
                            }
                            if (empty) {
                                break;
                            }
                            a.onNext(v);
                            ++e;
                            inner.requestOne();
                        }
                        if (e == r) {
                            if (this.cancelled) {
                                this.cancelAll();
                                return;
                            }
                            if (em == FluxConcatMap.ErrorMode.IMMEDIATE) {
                                final Throwable ex3 = this.error;
                                if (ex3 != null) {
                                    this.current = null;
                                    inner.cancel();
                                    this.cancelAll();
                                    a.onError(ex3);
                                    return;
                                }
                            }
                            final boolean d = inner.isDone();
                            final boolean empty2 = q.isEmpty();
                            if (d && empty2) {
                                inner = null;
                                this.current = null;
                                this.s.request(1L);
                                continueNextSource = true;
                            }
                        }
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    MergeSequentialMain.REQUESTED.addAndGet(this, -e);
                }
                if (continueNextSource) {
                    continue;
                }
                missed = MergeSequentialMain.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialMain.class, Throwable.class, "error");
            WIP = AtomicIntegerFieldUpdater.newUpdater(MergeSequentialMain.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(MergeSequentialMain.class, "requested");
        }
    }
    
    static final class MergeSequentialInner<R> implements InnerConsumer<R>
    {
        final MergeSequentialMain<?, R> parent;
        final int prefetch;
        final int limit;
        volatile Queue<R> queue;
        volatile Subscription subscription;
        static final AtomicReferenceFieldUpdater<MergeSequentialInner, Subscription> SUBSCRIPTION;
        volatile boolean done;
        long produced;
        int fusionMode;
        
        MergeSequentialInner(final MergeSequentialMain<?, R> parent, final int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.subscription;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done && (this.queue == null || this.queue.isEmpty());
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.subscription == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue == null) ? 0 : this.queue.size();
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(MergeSequentialInner.SUBSCRIPTION, this, s)) {
                if (s instanceof Fuseable.QueueSubscription) {
                    final Fuseable.QueueSubscription<R> qs = (Fuseable.QueueSubscription<R>)s;
                    final int m = qs.requestFusion(7);
                    if (m == 1) {
                        this.fusionMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.parent.innerComplete(this);
                        return;
                    }
                    if (m == 2) {
                        this.fusionMode = m;
                        this.queue = qs;
                        s.request(Operators.unboundedOrPrefetch(this.prefetch));
                        return;
                    }
                }
                this.queue = (Queue)Queues.get(this.prefetch).get();
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final R t) {
            if (this.fusionMode == 0) {
                this.parent.innerNext(this, t);
            }
            else {
                this.parent.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this, t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this);
        }
        
        void requestOne() {
            if (this.fusionMode != 1) {
                final long p = this.produced + 1L;
                if (p == this.limit) {
                    this.produced = 0L;
                    this.subscription.request(p);
                }
                else {
                    this.produced = p;
                }
            }
        }
        
        void cancel() {
            Operators.set(MergeSequentialInner.SUBSCRIPTION, this, Operators.cancelledSubscription());
        }
        
        boolean isDone() {
            return this.done;
        }
        
        void setDone() {
            this.done = true;
        }
        
        Queue<R> queue() {
            return this.queue;
        }
        
        static {
            SUBSCRIPTION = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialInner.class, Subscription.class, "subscription");
        }
    }
}
