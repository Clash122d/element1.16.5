// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxFlatMap<T, R> extends InternalFluxOperator<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final boolean delayError;
    final int maxConcurrency;
    final Supplier<? extends Queue<R>> mainQueueSupplier;
    final int prefetch;
    final Supplier<? extends Queue<R>> innerQueueSupplier;
    
    FluxFlatMap(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError, final int maxConcurrency, final Supplier<? extends Queue<R>> mainQueueSupplier, final int prefetch, final Supplier<? extends Queue<R>> innerQueueSupplier) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        if (maxConcurrency <= 0) {
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + maxConcurrency);
        }
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.delayError = delayError;
        this.prefetch = prefetch;
        this.maxConcurrency = maxConcurrency;
        this.mainQueueSupplier = Objects.requireNonNull(mainQueueSupplier, "mainQueueSupplier");
        this.innerQueueSupplier = Objects.requireNonNull(innerQueueSupplier, "innerQueueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, false, true)) {
            return null;
        }
        return new FlatMapMain<Object, Object>(actual, this.mapper, this.delayError, this.maxConcurrency, this.mainQueueSupplier, this.prefetch, this.innerQueueSupplier);
    }
    
    static <T, R> boolean trySubscribeScalarMap(final Publisher<? extends T> source, final CoreSubscriber<? super R> s, final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean fuseableExpected, final boolean errorContinueExpected) {
        if (!(source instanceof Callable)) {
            return false;
        }
        T t;
        try {
            t = ((Callable)source).call();
        }
        catch (final Throwable e) {
            final Context ctx = s.currentContext();
            final Throwable e_ = errorContinueExpected ? Operators.onNextError((Object)null, e, ctx) : Operators.onOperatorError(e, ctx);
            if (e_ != null) {
                Operators.error(s, e_);
            }
            else {
                Operators.complete(s);
            }
            return true;
        }
        if (t == null) {
            Operators.complete(s);
            return true;
        }
        Publisher<? extends R> p;
        try {
            p = Objects.requireNonNull((Publisher<? extends R>)mapper.apply(t), "The mapper returned a null Publisher");
        }
        catch (final Throwable e2) {
            final Context ctx2 = s.currentContext();
            final Throwable e_2 = errorContinueExpected ? Operators.onNextError(t, e2, ctx2) : Operators.onOperatorError(null, e2, t, ctx2);
            if (e_2 != null) {
                Operators.error(s, e_2);
            }
            else {
                Operators.complete(s);
            }
            return true;
        }
        if (p instanceof Callable) {
            R v;
            try {
                v = ((Callable)p).call();
            }
            catch (final Throwable e3) {
                final Context ctx3 = s.currentContext();
                final Throwable e_3 = errorContinueExpected ? Operators.onNextError(t, e3, ctx3) : Operators.onOperatorError(null, e3, t, ctx3);
                if (e_3 != null) {
                    Operators.error(s, e_3);
                }
                else {
                    Operators.complete(s);
                }
                return true;
            }
            if (v != null) {
                s.onSubscribe(Operators.scalarSubscription(s, v));
            }
            else {
                Operators.complete(s);
            }
        }
        else {
            p = Operators.toFluxOrMono(p);
            if (!fuseableExpected || p instanceof Fuseable) {
                p.subscribe(s);
            }
            else {
                p.subscribe(new FluxHide.SuppressFuseableSubscriber<Object>(s));
            }
        }
        return true;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FlatMapMain<T, R> extends FlatMapTracker<FlatMapInner<R>> implements InnerOperator<T, R>
    {
        final boolean delayError;
        final int maxConcurrency;
        final int prefetch;
        final int limit;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final Supplier<? extends Queue<R>> mainQueueSupplier;
        final Supplier<? extends Queue<R>> innerQueueSupplier;
        final CoreSubscriber<? super R> actual;
        volatile Queue<R> scalarQueue;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<FlatMapMain, Throwable> ERROR;
        volatile boolean done;
        volatile boolean cancelled;
        Subscription s;
        volatile long requested;
        static final AtomicLongFieldUpdater<FlatMapMain> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<FlatMapMain> WIP;
        static final FlatMapInner[] EMPTY;
        static final FlatMapInner[] TERMINATED;
        int lastIndex;
        int produced;
        
        FlatMapMain(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError, final int maxConcurrency, final Supplier<? extends Queue<R>> mainQueueSupplier, final int prefetch, final Supplier<? extends Queue<R>> innerQueueSupplier) {
            this.actual = actual;
            this.mapper = mapper;
            this.delayError = delayError;
            this.maxConcurrency = maxConcurrency;
            this.mainQueueSupplier = mainQueueSupplier;
            this.prefetch = prefetch;
            this.innerQueueSupplier = innerQueueSupplier;
            this.limit = Operators.unboundedOrLimit(maxConcurrency);
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return (Stream<? extends Scannable>)Stream.of(this.array).filter(Objects::nonNull);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done && (this.scalarQueue == null || this.scalarQueue.isEmpty());
            }
            if (key == Scannable.Attr.DELAY_ERROR) {
                return this.delayError;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.maxConcurrency;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.LARGE_BUFFERED) {
                return ((this.scalarQueue != null) ? this.scalarQueue.size() : 0L) + this.size;
            }
            if (key == Scannable.Attr.BUFFERED) {
                final long realBuffered = ((this.scalarQueue != null) ? this.scalarQueue.size() : 0L) + this.size;
                if (realBuffered <= 2147483647L) {
                    return (int)realBuffered;
                }
                return Integer.MIN_VALUE;
            }
            else {
                if (key == Scannable.Attr.RUN_STYLE) {
                    return Scannable.Attr.RunStyle.SYNC;
                }
                return super.scanUnsafe(key);
            }
        }
        
        @Override
        FlatMapInner<R>[] empty() {
            return FlatMapMain.EMPTY;
        }
        
        @Override
        FlatMapInner<R>[] terminated() {
            return FlatMapMain.TERMINATED;
        }
        
        @Override
        FlatMapInner<R>[] newArray(final int size) {
            return new FlatMapInner[size];
        }
        
        @Override
        void setIndex(final FlatMapInner<R> entry, final int index) {
            entry.index = index;
        }
        
        @Override
        void unsubscribeEntry(final FlatMapInner<R> entry) {
            entry.cancel();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(FlatMapMain.REQUESTED, this, n);
                this.drain(null);
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (FlatMapMain.WIP.getAndIncrement(this) == 0) {
                    Operators.onDiscardQueueWithClear(this.scalarQueue, this.actual.currentContext(), null);
                    this.scalarQueue = null;
                    this.s.cancel();
                    this.unsubscribe();
                }
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request(Operators.unboundedOrPrefetch(this.maxConcurrency));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            Publisher<? extends R> p;
            try {
                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(t), "The mapper returned a null Publisher");
            }
            catch (final Throwable e) {
                final Context ctx = this.actual.currentContext();
                final Throwable e_ = Operators.onNextError(t, e, ctx, this.s);
                Operators.onDiscard(t, ctx);
                if (e_ != null) {
                    this.onError(e_);
                }
                else {
                    this.tryEmitScalar(null);
                }
                return;
            }
            if (p instanceof Callable) {
                R v;
                try {
                    v = ((Callable)p).call();
                }
                catch (final Throwable e2) {
                    final Context ctx2 = this.actual.currentContext();
                    final Throwable e_2 = Operators.onNextError(t, e2, ctx2);
                    if (e_2 == null) {
                        this.tryEmitScalar(null);
                    }
                    else if (!this.delayError || !Exceptions.addThrowable(FlatMapMain.ERROR, this, e_2)) {
                        this.onError(Operators.onOperatorError(this.s, e_2, t, ctx2));
                    }
                    Operators.onDiscard(t, ctx2);
                    this.tryEmitScalar(null);
                    return;
                }
                this.tryEmitScalar(v);
            }
            else {
                final FlatMapInner<R> inner = new FlatMapInner<R>(this, this.prefetch);
                if (this.add(inner)) {
                    p = Operators.toFluxOrMono(p);
                    p.subscribe(inner);
                }
                else {
                    Operators.onDiscard(t, this.actual.currentContext());
                }
            }
        }
        
        Queue<R> getOrCreateScalarQueue() {
            Queue<R> q = this.scalarQueue;
            if (q == null) {
                q = (Queue)this.mainQueueSupplier.get();
                this.scalarQueue = q;
            }
            return q;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            if (Exceptions.addThrowable(FlatMapMain.ERROR, this, t)) {
                this.done = true;
                this.drain(null);
            }
            else {
                Operators.onErrorDropped(t, this.actual.currentContext());
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain(null);
        }
        
        void tryEmitScalar(@Nullable final R v) {
            if (v == null) {
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    final int p = this.produced + 1;
                    if (p == this.limit) {
                        this.produced = 0;
                        this.s.request(p);
                    }
                    else {
                        this.produced = p;
                    }
                }
                return;
            }
            if (this.wip == 0 && FlatMapMain.WIP.compareAndSet(this, 0, 1)) {
                final long r = this.requested;
                Queue<R> q = this.scalarQueue;
                if (r != 0L && (q == null || q.isEmpty())) {
                    this.actual.onNext(v);
                    if (r != Long.MAX_VALUE) {
                        FlatMapMain.REQUESTED.decrementAndGet(this);
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        final int p2 = this.produced + 1;
                        if (p2 == this.limit) {
                            this.produced = 0;
                            this.s.request(p2);
                        }
                        else {
                            this.produced = p2;
                        }
                    }
                }
                else {
                    if (q == null) {
                        q = this.getOrCreateScalarQueue();
                    }
                    if (!q.offer(v) && this.failOverflow(v, this.s)) {
                        this.done = true;
                        this.drainLoop();
                        return;
                    }
                }
                if (FlatMapMain.WIP.decrementAndGet(this) == 0) {
                    if (this.cancelled) {
                        Operators.onDiscard(v, this.actual.currentContext());
                    }
                    return;
                }
                this.drainLoop();
            }
            else {
                final Queue<R> q2 = this.getOrCreateScalarQueue();
                if (!q2.offer(v) && this.failOverflow(v, this.s)) {
                    this.done = true;
                }
                this.drain(v);
            }
        }
        
        void tryEmit(final FlatMapInner<R> inner, final R v) {
            if (this.wip == 0 && FlatMapMain.WIP.compareAndSet(this, 0, 1)) {
                final long r = this.requested;
                Queue<R> q = inner.queue;
                if (r != 0L && (q == null || q.isEmpty())) {
                    this.actual.onNext(v);
                    if (r != Long.MAX_VALUE) {
                        FlatMapMain.REQUESTED.decrementAndGet(this);
                    }
                    inner.request(1L);
                }
                else {
                    if (q == null) {
                        q = this.getOrCreateInnerQueue(inner);
                    }
                    if (!q.offer(v) && this.failOverflow(v, inner)) {
                        inner.done = true;
                        this.drainLoop();
                        return;
                    }
                }
                if (FlatMapMain.WIP.decrementAndGet(this) == 0) {
                    if (this.cancelled) {
                        Operators.onDiscard(v, this.actual.currentContext());
                    }
                    return;
                }
                this.drainLoop();
            }
            else {
                final Queue<R> q2 = this.getOrCreateInnerQueue(inner);
                if (!q2.offer(v) && this.failOverflow(v, inner)) {
                    inner.done = true;
                }
                this.drain(v);
            }
        }
        
        void drain(@Nullable final R dataSignal) {
            if (FlatMapMain.WIP.getAndIncrement(this) != 0) {
                if (dataSignal != null && this.cancelled) {
                    Operators.onDiscard(dataSignal, this.actual.currentContext());
                }
                return;
            }
            this.drainLoop();
        }
        
        void drainLoop() {
            int missed = 1;
            final Subscriber<? super R> a = this.actual;
            while (true) {
                boolean d = this.done;
                FlatMapInner<R>[] as = this.get();
                int n = as.length;
                final Queue<R> sq = this.scalarQueue;
                final boolean noSources = this.isEmpty();
                if (this.checkTerminated(d, noSources && (sq == null || sq.isEmpty()), a, null)) {
                    return;
                }
                boolean again = false;
                long r = this.requested;
                long e = 0L;
                long replenishMain = 0L;
                if (r != 0L && sq != null) {
                    while (e != r) {
                        d = this.done;
                        final R v = sq.poll();
                        final boolean empty = v == null;
                        if (this.checkTerminated(d, false, a, v)) {
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        a.onNext(v);
                        ++e;
                    }
                    if (e != 0L) {
                        replenishMain += e;
                        if (r != Long.MAX_VALUE) {
                            r = FlatMapMain.REQUESTED.addAndGet(this, -e);
                        }
                        e = 0L;
                        again = true;
                    }
                }
                if (r != 0L && !noSources) {
                    int j = this.lastIndex;
                    for (int i = 0; i < n; ++i) {
                        if (this.cancelled) {
                            Operators.onDiscardQueueWithClear(this.scalarQueue, this.actual.currentContext(), null);
                            this.scalarQueue = null;
                            this.s.cancel();
                            this.unsubscribe();
                            return;
                        }
                        final FlatMapInner<R> inner = as[j];
                        if (inner != null) {
                            d = inner.done;
                            final Queue<R> q = inner.queue;
                            if (d && q == null) {
                                this.remove(inner.index);
                                again = true;
                                ++replenishMain;
                            }
                            else if (q != null) {
                                while (e != r) {
                                    d = inner.done;
                                    R v2;
                                    try {
                                        v2 = q.poll();
                                    }
                                    catch (Throwable ex) {
                                        ex = Operators.onOperatorError(inner, ex, this.actual.currentContext());
                                        if (!Exceptions.addThrowable(FlatMapMain.ERROR, this, ex)) {
                                            Operators.onErrorDropped(ex, this.actual.currentContext());
                                        }
                                        v2 = null;
                                        d = true;
                                    }
                                    final boolean empty2 = v2 == null;
                                    if (this.checkTerminated(d, false, a, v2)) {
                                        return;
                                    }
                                    if (d && empty2) {
                                        this.remove(inner.index);
                                        again = true;
                                        ++replenishMain;
                                        break;
                                    }
                                    if (empty2) {
                                        break;
                                    }
                                    a.onNext(v2);
                                    ++e;
                                }
                                if (e == r) {
                                    d = inner.done;
                                    final boolean empty3 = q.isEmpty();
                                    if (d && empty3) {
                                        this.remove(inner.index);
                                        again = true;
                                        ++replenishMain;
                                    }
                                }
                                if (e != 0L) {
                                    if (!inner.done) {
                                        inner.request(e);
                                    }
                                    if (r != Long.MAX_VALUE) {
                                        r = FlatMapMain.REQUESTED.addAndGet(this, -e);
                                        if (r == 0L) {
                                            break;
                                        }
                                    }
                                    e = 0L;
                                }
                            }
                        }
                        if (r == 0L) {
                            break;
                        }
                        if (++j == n) {
                            j = 0;
                        }
                    }
                    this.lastIndex = j;
                }
                if (r == 0L && !noSources) {
                    as = this.get();
                    n = as.length;
                    for (int k = 0; k < n; ++k) {
                        if (this.cancelled) {
                            Operators.onDiscardQueueWithClear(this.scalarQueue, this.actual.currentContext(), null);
                            this.scalarQueue = null;
                            this.s.cancel();
                            this.unsubscribe();
                            return;
                        }
                        final FlatMapInner<R> inner2 = as[k];
                        if (inner2 != null) {
                            d = inner2.done;
                            final Queue<R> q2 = inner2.queue;
                            final boolean empty4 = q2 == null || q2.isEmpty();
                            if (!empty4) {
                                break;
                            }
                            if (d && empty4) {
                                this.remove(inner2.index);
                                again = true;
                                ++replenishMain;
                            }
                        }
                    }
                }
                if (replenishMain != 0L && !this.done && !this.cancelled) {
                    this.s.request(replenishMain);
                }
                if (again) {
                    continue;
                }
                missed = FlatMapMain.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, @Nullable final R value) {
            if (this.cancelled) {
                final Context ctx = this.actual.currentContext();
                Operators.onDiscard(value, ctx);
                Operators.onDiscardQueueWithClear(this.scalarQueue, ctx, null);
                this.scalarQueue = null;
                this.s.cancel();
                this.unsubscribe();
                return true;
            }
            if (this.delayError) {
                if (d && empty) {
                    Throwable e = this.error;
                    if (e != null && e != Exceptions.TERMINATED) {
                        e = Exceptions.terminate(FlatMapMain.ERROR, this);
                        a.onError(e);
                    }
                    else {
                        a.onComplete();
                    }
                    return true;
                }
            }
            else if (d) {
                Throwable e = this.error;
                if (e != null && e != Exceptions.TERMINATED) {
                    e = Exceptions.terminate(FlatMapMain.ERROR, this);
                    final Context ctx2 = this.actual.currentContext();
                    Operators.onDiscard(value, ctx2);
                    Operators.onDiscardQueueWithClear(this.scalarQueue, ctx2, null);
                    this.scalarQueue = null;
                    this.s.cancel();
                    this.unsubscribe();
                    a.onError(e);
                    return true;
                }
                if (empty) {
                    a.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        void innerError(final FlatMapInner<R> inner, Throwable e) {
            e = Operators.onNextInnerError(e, this.currentContext(), this.s);
            if (e != null) {
                if (Exceptions.addThrowable(FlatMapMain.ERROR, this, e)) {
                    if (!this.delayError) {
                        this.done = true;
                    }
                    inner.done = true;
                    this.drain(null);
                }
                else {
                    inner.done = true;
                    Operators.onErrorDropped(e, this.actual.currentContext());
                }
            }
            else {
                inner.done = true;
                this.drain(null);
            }
        }
        
        boolean failOverflow(final R v, final Subscription toCancel) {
            final Throwable e = Operators.onOperatorError(toCancel, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), v, this.actual.currentContext());
            Operators.onDiscard(v, this.actual.currentContext());
            if (!Exceptions.addThrowable(FlatMapMain.ERROR, this, e)) {
                Operators.onErrorDropped(e, this.actual.currentContext());
                return false;
            }
            return true;
        }
        
        void innerComplete(final FlatMapInner<R> inner) {
            if (FlatMapMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            this.drainLoop();
        }
        
        Queue<R> getOrCreateInnerQueue(final FlatMapInner<R> inner) {
            Queue<R> q = inner.queue;
            if (q == null) {
                q = (Queue)this.innerQueueSupplier.get();
                inner.queue = q;
            }
            return q;
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(FlatMapMain.class, Throwable.class, "error");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(FlatMapMain.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(FlatMapMain.class, "wip");
            EMPTY = new FlatMapInner[0];
            TERMINATED = new FlatMapInner[0];
        }
    }
    
    static final class FlatMapInner<R> implements InnerConsumer<R>, Subscription
    {
        final FlatMapMain<?, R> parent;
        final int prefetch;
        final int limit;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<FlatMapInner, Subscription> S;
        long produced;
        volatile Queue<R> queue;
        volatile boolean done;
        int sourceMode;
        int index;
        
        FlatMapInner(final FlatMapMain<?, R> parent, final int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(FlatMapInner.S, this, s)) {
                if (s instanceof Fuseable.QueueSubscription) {
                    final Fuseable.QueueSubscription<R> f = (Fuseable.QueueSubscription<R>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.parent.drain(null);
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                    }
                }
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final R t) {
            if (this.sourceMode == 2) {
                this.parent.drain(t);
            }
            else {
                if (this.done) {
                    Operators.onNextDropped(t, this.parent.currentContext());
                    return;
                }
                if (this.s == Operators.cancelledSubscription()) {
                    Operators.onDiscard(t, this.parent.currentContext());
                    return;
                }
                this.parent.tryEmit(this, t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this, t);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.innerComplete(this);
        }
        
        @Override
        public void request(final long n) {
            if (this.sourceMode == 1) {
                return;
            }
            final long p = this.produced + n;
            if (p >= this.limit) {
                this.produced = 0L;
                this.s.request(p);
            }
            else {
                this.produced = p;
            }
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Override
        public void cancel() {
            Operators.terminate(FlatMapInner.S, this);
            Operators.onDiscardQueueWithClear(this.queue, this.parent.currentContext(), null);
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
            if (key == Scannable.Attr.TERMINATED) {
                return this.done && (this.queue == null || this.queue.isEmpty());
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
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
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(FlatMapInner.class, Subscription.class, "s");
        }
    }
}
