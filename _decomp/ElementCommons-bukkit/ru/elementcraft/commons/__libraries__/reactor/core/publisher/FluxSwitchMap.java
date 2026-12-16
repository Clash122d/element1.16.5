// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.BiPredicate;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxSwitchMap<T, R> extends InternalFluxOperator<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final Supplier<? extends Queue<Object>> queueSupplier;
    final int prefetch;
    static final SwitchMapInner<Object> CANCELLED_INNER;
    
    FluxSwitchMap(final Flux<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final Supplier<? extends Queue<Object>> queueSupplier, final int prefetch) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.mapper = Objects.requireNonNull(mapper, "mapper");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
        this.prefetch = prefetch;
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (FluxFlatMap.trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, false, false)) {
            return null;
        }
        return new SwitchMapMain<Object, Object>(actual, this.mapper, (Queue<Object>)this.queueSupplier.get(), this.prefetch);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        CANCELLED_INNER = new SwitchMapInner<Object>(null, 0, Long.MAX_VALUE);
    }
    
    static final class SwitchMapMain<T, R> implements InnerOperator<T, R>
    {
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final Queue<Object> queue;
        final BiPredicate<Object, Object> queueBiAtomic;
        final int prefetch;
        final CoreSubscriber<? super R> actual;
        Subscription s;
        volatile boolean done;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<SwitchMapMain, Throwable> ERROR;
        volatile boolean cancelled;
        volatile int once;
        static final AtomicIntegerFieldUpdater<SwitchMapMain> ONCE;
        volatile long requested;
        static final AtomicLongFieldUpdater<SwitchMapMain> REQUESTED;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<SwitchMapMain> WIP;
        volatile SwitchMapInner<R> inner;
        static final AtomicReferenceFieldUpdater<SwitchMapMain, SwitchMapInner> INNER;
        volatile long index;
        static final AtomicLongFieldUpdater<SwitchMapMain> INDEX;
        volatile int active;
        static final AtomicIntegerFieldUpdater<SwitchMapMain> ACTIVE;
        
        SwitchMapMain(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final Queue<Object> queue, final int prefetch) {
            this.actual = actual;
            this.mapper = mapper;
            this.queue = queue;
            this.prefetch = prefetch;
            this.active = 1;
            if (queue instanceof BiPredicate) {
                this.queueBiAtomic = (BiPredicate)queue;
            }
            else {
                this.queueBiAtomic = null;
            }
        }
        
        @Override
        public final CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.inner);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final long idx = SwitchMapMain.INDEX.incrementAndGet(this);
            final SwitchMapInner<R> si = this.inner;
            if (si != null) {
                si.deactivate();
                si.cancel();
            }
            Publisher<? extends R> p;
            try {
                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(t), "The mapper returned a null publisher");
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return;
            }
            final SwitchMapInner<R> innerSubscriber = new SwitchMapInner<R>(this, this.prefetch, idx);
            if (SwitchMapMain.INNER.compareAndSet(this, si, innerSubscriber)) {
                SwitchMapMain.ACTIVE.getAndIncrement(this);
                p = Operators.toFluxOrMono(p);
                p.subscribe(innerSubscriber);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            if (Exceptions.addThrowable(SwitchMapMain.ERROR, this, t)) {
                if (SwitchMapMain.ONCE.compareAndSet(this, 0, 1)) {
                    this.deactivate();
                }
                this.cancelInner();
                this.done = true;
                this.drain();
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
            if (SwitchMapMain.ONCE.compareAndSet(this, 0, 1)) {
                this.deactivate();
            }
            this.done = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(SwitchMapMain.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                if (SwitchMapMain.WIP.getAndIncrement(this) == 0) {
                    this.cancelAndCleanup(this.queue);
                }
            }
        }
        
        void deactivate() {
            SwitchMapMain.ACTIVE.decrementAndGet(this);
        }
        
        void cancelInner() {
            final SwitchMapInner<?> si = SwitchMapMain.INNER.getAndSet(this, FluxSwitchMap.CANCELLED_INNER);
            if (si != null && si != FluxSwitchMap.CANCELLED_INNER) {
                si.cancel();
                si.deactivate();
            }
        }
        
        void cancelAndCleanup(final Queue<?> q) {
            this.s.cancel();
            this.cancelInner();
            q.clear();
        }
        
        void drain() {
            if (SwitchMapMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            final Subscriber<? super R> a = this.actual;
            final Queue<Object> q = this.queue;
            int missed = 1;
            while (true) {
                final long r = this.requested;
                long e = 0L;
                while (r != e) {
                    final boolean d = this.active == 0;
                    final SwitchMapInner<R> si = q.poll();
                    final boolean empty = si == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    Object second;
                    while ((second = q.poll()) == null) {}
                    if (this.index != si.index) {
                        continue;
                    }
                    final R v = (R)second;
                    a.onNext(v);
                    si.requestOne();
                    ++e;
                }
                if (r == e && this.checkTerminated(this.active == 0, q.isEmpty(), a, q)) {
                    return;
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    SwitchMapMain.REQUESTED.addAndGet(this, -e);
                }
                missed = SwitchMapMain.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final Queue<?> q) {
            if (this.cancelled) {
                this.cancelAndCleanup(q);
                return true;
            }
            if (d) {
                final Throwable e = Exceptions.terminate(SwitchMapMain.ERROR, this);
                if (e != null && e != Exceptions.TERMINATED) {
                    this.cancelAndCleanup(q);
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
        
        void innerNext(final SwitchMapInner<R> inner, final R value) {
            if (this.queueBiAtomic != null) {
                this.queueBiAtomic.test(inner, value);
            }
            else {
                this.queue.offer(inner);
                this.queue.offer(value);
            }
            this.drain();
        }
        
        void innerError(final SwitchMapInner<R> inner, final Throwable e) {
            if (Exceptions.addThrowable(SwitchMapMain.ERROR, this, e)) {
                this.s.cancel();
                if (SwitchMapMain.ONCE.compareAndSet(this, 0, 1)) {
                    this.deactivate();
                }
                inner.deactivate();
                this.drain();
            }
            else {
                Operators.onErrorDropped(e, this.actual.currentContext());
            }
        }
        
        void innerComplete(final SwitchMapInner<R> inner) {
            inner.deactivate();
            this.drain();
        }
        
        static {
            ERROR = AtomicReferenceFieldUpdater.newUpdater(SwitchMapMain.class, Throwable.class, "error");
            ONCE = AtomicIntegerFieldUpdater.newUpdater(SwitchMapMain.class, "once");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "requested");
            WIP = AtomicIntegerFieldUpdater.newUpdater(SwitchMapMain.class, "wip");
            INNER = AtomicReferenceFieldUpdater.newUpdater(SwitchMapMain.class, SwitchMapInner.class, "inner");
            INDEX = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "index");
            ACTIVE = AtomicIntegerFieldUpdater.newUpdater(SwitchMapMain.class, "active");
        }
    }
    
    static final class SwitchMapInner<R> implements InnerConsumer<R>, Subscription
    {
        final SwitchMapMain<?, R> parent;
        final int prefetch;
        final int limit;
        final long index;
        volatile int once;
        static final AtomicIntegerFieldUpdater<SwitchMapInner> ONCE;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<SwitchMapInner, Subscription> S;
        int produced;
        
        SwitchMapInner(final SwitchMapMain<?, R> parent, final int prefetch, final long index) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
            this.index = index;
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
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
            Subscription a = this.s;
            if (a == Operators.cancelledSubscription()) {
                s.cancel();
            }
            if (a != null) {
                s.cancel();
                Operators.reportSubscriptionSet();
                return;
            }
            if (SwitchMapInner.S.compareAndSet(this, null, s)) {
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
                return;
            }
            a = this.s;
            if (a != Operators.cancelledSubscription()) {
                s.cancel();
                Operators.reportSubscriptionSet();
            }
        }
        
        @Override
        public void onNext(final R t) {
            this.parent.innerNext(this, t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.innerError(this, t);
        }
        
        @Override
        public void onComplete() {
            this.parent.innerComplete(this);
        }
        
        void deactivate() {
            if (SwitchMapInner.ONCE.compareAndSet(this, 0, 1)) {
                this.parent.deactivate();
            }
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
        
        @Override
        public void request(final long n) {
            final long p = this.produced + n;
            if (p >= this.limit) {
                this.produced = 0;
                this.s.request(p);
            }
            else {
                this.produced = (int)p;
            }
        }
        
        @Override
        public void cancel() {
            Subscription a = this.s;
            if (a != Operators.cancelledSubscription()) {
                a = SwitchMapInner.S.getAndSet(this, Operators.cancelledSubscription());
                if (a != null && a != Operators.cancelledSubscription()) {
                    a.cancel();
                }
            }
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(SwitchMapInner.class, "once");
            S = AtomicReferenceFieldUpdater.newUpdater(SwitchMapInner.class, Subscription.class, "s");
        }
    }
}
