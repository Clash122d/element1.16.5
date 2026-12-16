// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxGroupBy<T, K, V> extends InternalFluxOperator<T, GroupedFlux<K, V>> implements Fuseable
{
    final Function<? super T, ? extends K> keySelector;
    final Function<? super T, ? extends V> valueSelector;
    final Supplier<? extends Queue<V>> groupQueueSupplier;
    final Supplier<? extends Queue<GroupedFlux<K, V>>> mainQueueSupplier;
    final int prefetch;
    
    FluxGroupBy(final Flux<? extends T> source, final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector, final Supplier<? extends Queue<GroupedFlux<K, V>>> mainQueueSupplier, final Supplier<? extends Queue<V>> groupQueueSupplier, final int prefetch) {
        super(source);
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.keySelector = Objects.requireNonNull(keySelector, "keySelector");
        this.valueSelector = Objects.requireNonNull(valueSelector, "valueSelector");
        this.mainQueueSupplier = Objects.requireNonNull(mainQueueSupplier, "mainQueueSupplier");
        this.groupQueueSupplier = Objects.requireNonNull(groupQueueSupplier, "groupQueueSupplier");
        this.prefetch = prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super GroupedFlux<K, V>> actual) {
        return new GroupByMain<Object, Object, Object>((CoreSubscriber<? super GroupedFlux<?, ?>>)actual, (Queue<GroupedFlux<?, ?>>)this.mainQueueSupplier.get(), this.groupQueueSupplier, this.prefetch, this.keySelector, this.valueSelector);
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class GroupByMain<T, K, V> implements QueueSubscription<GroupedFlux<K, V>>, InnerOperator<T, GroupedFlux<K, V>>
    {
        final Function<? super T, ? extends K> keySelector;
        final Function<? super T, ? extends V> valueSelector;
        final Queue<GroupedFlux<K, V>> queue;
        final Supplier<? extends Queue<V>> groupQueueSupplier;
        final int prefetch;
        final Map<K, UnicastGroupedFlux<K, V>> groupMap;
        final CoreSubscriber<? super GroupedFlux<K, V>> actual;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<GroupByMain> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<GroupByMain> REQUESTED;
        volatile boolean done;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<GroupByMain, Throwable> ERROR;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<GroupByMain> CANCELLED;
        volatile int groupCount;
        static final AtomicIntegerFieldUpdater<GroupByMain> GROUP_COUNT;
        Subscription s;
        volatile boolean enableAsyncFusion;
        
        GroupByMain(final CoreSubscriber<? super GroupedFlux<K, V>> actual, final Queue<GroupedFlux<K, V>> queue, final Supplier<? extends Queue<V>> groupQueueSupplier, final int prefetch, final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector) {
            this.actual = actual;
            this.queue = queue;
            this.groupQueueSupplier = groupQueueSupplier;
            this.prefetch = prefetch;
            this.groupMap = new ConcurrentHashMap<K, UnicastGroupedFlux<K, V>>();
            this.keySelector = keySelector;
            this.valueSelector = valueSelector;
            GroupByMain.GROUP_COUNT.lazySet(this, 1);
        }
        
        @Override
        public final CoreSubscriber<? super GroupedFlux<K, V>> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            K key;
            V value;
            try {
                key = Objects.requireNonNull((K)this.keySelector.apply(t), "The keySelector returned a null value");
                value = Objects.requireNonNull((V)this.valueSelector.apply(t), "The valueSelector returned a null value");
            }
            catch (final Throwable ex) {
                this.onError(Operators.onOperatorError(this.s, ex, t, this.actual.currentContext()));
                return;
            }
            UnicastGroupedFlux<K, V> g = this.groupMap.get(key);
            if (g == null) {
                if (this.cancelled == 0) {
                    final Queue<V> q = (Queue<V>)this.groupQueueSupplier.get();
                    GroupByMain.GROUP_COUNT.getAndIncrement(this);
                    g = new UnicastGroupedFlux<K, V>(key, q, this, this.prefetch);
                    g.onNext(value);
                    this.groupMap.put(key, g);
                    this.queue.offer(g);
                    this.drain();
                }
            }
            else {
                g.onNext(value);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (Exceptions.addThrowable(GroupByMain.ERROR, this, t)) {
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
            for (final UnicastGroupedFlux<K, V> g : this.groupMap.values()) {
                g.onComplete();
            }
            this.groupMap.clear();
            this.done = true;
            this.drain();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.queue.size();
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled == 1;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return this.groupMap.values().stream();
        }
        
        void signalAsyncError() {
            Throwable e = Exceptions.terminate(GroupByMain.ERROR, this);
            if (e == null) {
                e = new IllegalStateException("FluxGroupBy.signalAsyncError called without error set");
            }
            this.groupCount = 0;
            for (final UnicastGroupedFlux<K, V> g : this.groupMap.values()) {
                g.onError(e);
            }
            this.actual.onError(e);
            this.groupMap.clear();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(GroupByMain.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (GroupByMain.CANCELLED.compareAndSet(this, 0, 1)) {
                if (GroupByMain.GROUP_COUNT.decrementAndGet(this) == 0) {
                    this.s.cancel();
                }
                else if (!this.enableAsyncFusion && GroupByMain.WIP.getAndIncrement(this) == 0) {
                    GroupedFlux<K, V> g;
                    while ((g = this.queue.poll()) != null) {
                        ((UnicastGroupedFlux)g).cancel();
                    }
                    if (GroupByMain.WIP.decrementAndGet(this) == 0) {
                        return;
                    }
                    this.drainLoop();
                }
            }
        }
        
        void groupTerminated(final K key) {
            if (this.groupCount == 0) {
                return;
            }
            this.groupMap.remove(key);
            final int groupRemaining = GroupByMain.GROUP_COUNT.decrementAndGet(this);
            if (groupRemaining == 0) {
                this.s.cancel();
            }
            else if (groupRemaining == 1) {
                this.s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        void drain() {
            if (GroupByMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            if (this.enableAsyncFusion) {
                this.drainFused();
            }
            else {
                this.drainLoop();
            }
        }
        
        void drainFused() {
            int missed = 1;
            final Subscriber<? super GroupedFlux<K, V>> a = this.actual;
            final Queue<GroupedFlux<K, V>> q = this.queue;
            while (this.cancelled == 0) {
                final boolean d = this.done;
                a.onNext(null);
                if (d) {
                    final Throwable ex = this.error;
                    if (ex != null) {
                        this.signalAsyncError();
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = GroupByMain.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            q.clear();
        }
        
        void drainLoop() {
            int missed = 1;
            final Subscriber<? super GroupedFlux<K, V>> a = this.actual;
            final Queue<GroupedFlux<K, V>> q = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; e != r; ++e) {
                    final boolean d = this.done;
                    final GroupedFlux<K, V> v = q.poll();
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                }
                if (e == r && this.checkTerminated(this.done, q.isEmpty(), a, q)) {
                    return;
                }
                if (e != 0L) {
                    this.s.request(e);
                    if (r != Long.MAX_VALUE) {
                        GroupByMain.REQUESTED.addAndGet(this, -e);
                    }
                }
                missed = GroupByMain.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final Queue<GroupedFlux<K, V>> q) {
            if (d) {
                final Throwable e = this.error;
                if (e != null && e != Exceptions.TERMINATED) {
                    q.clear();
                    this.signalAsyncError();
                    return true;
                }
                if (empty) {
                    a.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        @Nullable
        @Override
        public GroupedFlux<K, V> poll() {
            return this.queue.poll();
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        @Override
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
        
        @Override
        public void clear() {
            this.queue.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.enableAsyncFusion = true;
                return 2;
            }
            return 0;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(GroupByMain.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(GroupByMain.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(GroupByMain.class, Throwable.class, "error");
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(GroupByMain.class, "cancelled");
            GROUP_COUNT = AtomicIntegerFieldUpdater.newUpdater(GroupByMain.class, "groupCount");
        }
    }
    
    static final class UnicastGroupedFlux<K, V> extends GroupedFlux<K, V> implements Fuseable, QueueSubscription<V>, InnerProducer<V>
    {
        final K key;
        final int limit;
        final Context context;
        final Queue<V> queue;
        volatile GroupByMain<?, K, V> parent;
        static final AtomicReferenceFieldUpdater<UnicastGroupedFlux, GroupByMain> PARENT;
        volatile boolean done;
        Throwable error;
        volatile CoreSubscriber<? super V> actual;
        static final AtomicReferenceFieldUpdater<UnicastGroupedFlux, CoreSubscriber> ACTUAL;
        volatile boolean cancelled;
        volatile int once;
        static final AtomicIntegerFieldUpdater<UnicastGroupedFlux> ONCE;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<UnicastGroupedFlux> WIP;
        volatile long requested;
        static final AtomicLongFieldUpdater<UnicastGroupedFlux> REQUESTED;
        volatile boolean outputFused;
        int produced;
        boolean isFirstRequest;
        
        @Override
        public K key() {
            return this.key;
        }
        
        UnicastGroupedFlux(final K key, final Queue<V> queue, final GroupByMain<?, K, V> parent, final int prefetch) {
            this.isFirstRequest = true;
            this.key = key;
            this.queue = queue;
            this.context = parent.currentContext();
            this.parent = parent;
            this.limit = Operators.unboundedOrLimit(prefetch);
        }
        
        void doTerminate() {
            final GroupByMain<?, K, V> r = this.parent;
            if (r != null && UnicastGroupedFlux.PARENT.compareAndSet(this, r, null)) {
                r.groupTerminated(this.key);
            }
        }
        
        void drainRegular(final Subscriber<? super V> a) {
            int missed = 1;
            final Queue<V> q = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.requested, e = 0L; r != e; ++e) {
                    final boolean d = this.done;
                    final V t = q.poll();
                    final boolean empty = t == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(t);
                }
                if (r == e && this.checkTerminated(this.done, q.isEmpty(), a, q)) {
                    return;
                }
                if (e != 0L) {
                    final GroupByMain<?, K, V> main = this.parent;
                    if (main != null) {
                        if (this.isFirstRequest) {
                            this.isFirstRequest = false;
                            final long toRequest = e - 1L;
                            if (toRequest > 0L) {
                                main.s.request(toRequest);
                            }
                        }
                        else {
                            main.s.request(e);
                        }
                    }
                    if (r != Long.MAX_VALUE) {
                        UnicastGroupedFlux.REQUESTED.addAndGet(this, -e);
                    }
                }
                missed = UnicastGroupedFlux.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drainFused(final Subscriber<? super V> a) {
            int missed = 1;
            final Queue<V> q = this.queue;
            while (!this.cancelled) {
                final boolean d = this.done;
                a.onNext(null);
                if (d) {
                    this.actual = null;
                    final Throwable ex = this.error;
                    if (ex != null) {
                        a.onError(ex);
                    }
                    else {
                        a.onComplete();
                    }
                    return;
                }
                missed = UnicastGroupedFlux.WIP.addAndGet(this, -missed);
                if (missed == 0) {
                    return;
                }
            }
            q.clear();
            this.actual = null;
        }
        
        void drain() {
            final Subscriber<? super V> a = this.actual;
            if (a != null) {
                if (UnicastGroupedFlux.WIP.getAndIncrement(this) != 0) {
                    return;
                }
                if (this.outputFused) {
                    this.drainFused(a);
                }
                else {
                    this.drainRegular(a);
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final Queue<?> q) {
            if (this.cancelled) {
                q.clear();
                this.actual = null;
                return true;
            }
            if (d && empty) {
                final Throwable e = this.error;
                this.actual = null;
                if (e != null) {
                    a.onError(e);
                }
                else {
                    a.onComplete();
                }
                return true;
            }
            return false;
        }
        
        public void onNext(final V t) {
            final Subscriber<? super V> a = this.actual;
            if (!this.queue.offer(t)) {
                this.onError(Operators.onOperatorError(this, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.actual.currentContext()));
                return;
            }
            if (this.outputFused) {
                if (a != null) {
                    a.onNext(null);
                }
            }
            else {
                this.drain();
            }
        }
        
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.doTerminate();
            this.drain();
        }
        
        public void onComplete() {
            this.done = true;
            this.doTerminate();
            this.drain();
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super V> actual) {
            if (this.once == 0 && UnicastGroupedFlux.ONCE.compareAndSet(this, 0, 1)) {
                actual.onSubscribe(this);
                UnicastGroupedFlux.ACTUAL.lazySet(this, actual);
                this.drain();
            }
            else {
                Operators.error(actual, new IllegalStateException("GroupedFlux allows only one Subscriber"));
            }
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(UnicastGroupedFlux.REQUESTED, this, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.doTerminate();
            if (!this.outputFused && UnicastGroupedFlux.WIP.getAndIncrement(this) == 0) {
                this.queue.clear();
            }
        }
        
        @Nullable
        @Override
        public V poll() {
            final V v = this.queue.poll();
            if (v != null) {
                ++this.produced;
            }
            else {
                this.tryReplenish();
            }
            return v;
        }
        
        void tryReplenish() {
            int p = this.produced;
            if (p != 0) {
                this.produced = 0;
                final GroupByMain<?, K, V> main = this.parent;
                if (main != null) {
                    if (this.isFirstRequest) {
                        this.isFirstRequest = false;
                        if (--p > 0) {
                            main.s.request(p);
                        }
                    }
                    else {
                        main.s.request(p);
                    }
                }
            }
        }
        
        @Override
        public int size() {
            return this.queue.size();
        }
        
        @Override
        public boolean isEmpty() {
            if (this.queue.isEmpty()) {
                this.tryReplenish();
                return true;
            }
            return false;
        }
        
        @Override
        public void clear() {
            this.queue.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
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
        public CoreSubscriber<? super V> actual() {
            return this.actual;
        }
        
        static {
            PARENT = AtomicReferenceFieldUpdater.newUpdater(UnicastGroupedFlux.class, GroupByMain.class, "parent");
            ACTUAL = AtomicReferenceFieldUpdater.newUpdater(UnicastGroupedFlux.class, CoreSubscriber.class, "actual");
            ONCE = AtomicIntegerFieldUpdater.newUpdater(UnicastGroupedFlux.class, "once");
            WIP = AtomicIntegerFieldUpdater.newUpdater(UnicastGroupedFlux.class, "wip");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(UnicastGroupedFlux.class, "requested");
        }
    }
}
