// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongArray;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelSource<T> extends ParallelFlux<T> implements Scannable
{
    final Publisher<? extends T> source;
    final int parallelism;
    final int prefetch;
    final Supplier<Queue<T>> queueSupplier;
    
    ParallelSource(final Publisher<? extends T> source, final int parallelism, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
        if (parallelism <= 0) {
            throw new IllegalArgumentException("parallelism > 0 required but it was " + parallelism);
        }
        if (prefetch <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.source = Operators.toFluxOrMono(source);
        this.parallelism = parallelism;
        this.prefetch = prefetch;
        this.queueSupplier = queueSupplier;
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public int parallelism() {
        return this.parallelism;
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
    public void subscribe(final CoreSubscriber<? super T>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        this.source.subscribe(new ParallelSourceMain<Object>(subscribers, this.prefetch, (Supplier<Queue<? super T>>)this.queueSupplier));
    }
    
    static final class ParallelSourceMain<T> implements InnerConsumer<T>
    {
        final CoreSubscriber<? super T>[] subscribers;
        final AtomicLongArray requests;
        final long[] emissions;
        final int prefetch;
        final int limit;
        final Supplier<Queue<T>> queueSupplier;
        Subscription s;
        Queue<T> queue;
        Throwable error;
        volatile boolean done;
        int index;
        volatile boolean cancelled;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<ParallelSourceMain> WIP;
        volatile int subscriberCount;
        static final AtomicIntegerFieldUpdater<ParallelSourceMain> SUBSCRIBER_COUNT;
        int produced;
        int sourceMode;
        
        ParallelSourceMain(final CoreSubscriber<? super T>[] subscribers, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
            this.subscribers = subscribers;
            this.prefetch = prefetch;
            this.queueSupplier = queueSupplier;
            this.limit = Operators.unboundedOrLimit(prefetch);
            this.requests = new AtomicLongArray(subscribers.length);
            this.emissions = new long[subscribers.length];
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.s;
            }
            if (key == Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Attr.TERMINATED) {
                return this.done;
            }
            if (key == Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Attr.ERROR) {
                return this.error;
            }
            if (key == Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.subscribers).map((Function<? super CoreSubscriber<? super T>, ? extends Scannable>)Scannable::from);
        }
        
        @Override
        public Context currentContext() {
            return this.subscribers[0].currentContext();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof Fuseable.QueueSubscription) {
                    final Fuseable.QueueSubscription<T> qs = (Fuseable.QueueSubscription<T>)s;
                    final int m = qs.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.setupSubscribers();
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.setupSubscribers();
                        s.request(Operators.unboundedOrPrefetch(this.prefetch));
                        return;
                    }
                }
                this.queue = this.queueSupplier.get();
                this.setupSubscribers();
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        void setupSubscribers() {
            for (int m = this.subscribers.length, i = 0; i < m; ++i) {
                if (this.cancelled) {
                    return;
                }
                final int j = i;
                ParallelSourceMain.SUBSCRIBER_COUNT.lazySet(this, i + 1);
                this.subscribers[i].onSubscribe(new ParallelSourceInner<Object>(this, j, m));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.currentContext());
                return;
            }
            if (this.sourceMode == 0 && !this.queue.offer(t)) {
                this.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.currentContext()));
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.currentContext());
                return;
            }
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.s.cancel();
                if (ParallelSourceMain.WIP.getAndIncrement(this) == 0) {
                    this.queue.clear();
                }
            }
        }
        
        void drainAsync() {
            int missed = 1;
            final Queue<T> q = this.queue;
            final CoreSubscriber<? super T>[] a = this.subscribers;
            final AtomicLongArray r = this.requests;
            final long[] e = this.emissions;
            final int n = e.length;
            int idx = this.index;
            int consumed = this.produced;
        Label_0041:
            while (true) {
                int notReady = 0;
                while (!this.cancelled) {
                    final boolean d = this.done;
                    if (d) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            q.clear();
                            for (final Subscriber<? super T> s : a) {
                                s.onError(ex);
                            }
                            return;
                        }
                    }
                    final boolean empty = q.isEmpty();
                    if (d && empty) {
                        for (final Subscriber<? super T> s : a) {
                            s.onComplete();
                        }
                        return;
                    }
                    Label_0384: {
                        if (!empty) {
                            final long ridx = r.get(idx);
                            final long eidx = e[idx];
                            if (ridx != eidx) {
                                T v;
                                try {
                                    v = q.poll();
                                }
                                catch (Throwable ex2) {
                                    ex2 = Operators.onOperatorError(this.s, ex2, a[idx].currentContext());
                                    for (final Subscriber<? super T> s2 : a) {
                                        s2.onError(ex2);
                                    }
                                    return;
                                }
                                if (v == null) {
                                    break Label_0384;
                                }
                                a[idx].onNext(v);
                                e[idx] = eidx + 1L;
                                final int c = ++consumed;
                                if (c == this.limit) {
                                    consumed = 0;
                                    this.s.request(c);
                                }
                                notReady = 0;
                            }
                            else {
                                ++notReady;
                            }
                            if (++idx == n) {
                                idx = 0;
                            }
                            if (notReady != n) {
                                continue;
                            }
                        }
                    }
                    final int w = this.wip;
                    if (w == missed) {
                        this.index = idx;
                        this.produced = consumed;
                        missed = ParallelSourceMain.WIP.addAndGet(this, -missed);
                        if (missed == 0) {
                            return;
                        }
                    }
                    else {
                        missed = w;
                    }
                    continue Label_0041;
                }
                q.clear();
            }
        }
        
        void drainSync() {
            int missed = 1;
            final Queue<T> q = this.queue;
            final CoreSubscriber<? super T>[] a = this.subscribers;
            final AtomicLongArray r = this.requests;
            final long[] e = this.emissions;
            final int n = e.length;
            int idx = this.index;
        Label_0035:
            while (true) {
                int notReady = 0;
                while (!this.cancelled) {
                    if (q.isEmpty()) {
                        for (final Subscriber<? super T> s : a) {
                            s.onComplete();
                        }
                        return;
                    }
                    final long ridx = r.get(idx);
                    final long eidx = e[idx];
                    if (ridx != eidx) {
                        T v;
                        try {
                            v = q.poll();
                        }
                        catch (Throwable ex) {
                            ex = Operators.onOperatorError(this.s, ex, a[idx].currentContext());
                            for (final Subscriber<? super T> s2 : a) {
                                s2.onError(ex);
                            }
                            return;
                        }
                        if (v == null) {
                            for (final Subscriber<? super T> s3 : a) {
                                s3.onComplete();
                            }
                            return;
                        }
                        a[idx].onNext(v);
                        e[idx] = eidx + 1L;
                        notReady = 0;
                    }
                    else {
                        ++notReady;
                    }
                    if (++idx == n) {
                        idx = 0;
                    }
                    if (notReady == n) {
                        final int w = this.wip;
                        if (w == missed) {
                            this.index = idx;
                            missed = ParallelSourceMain.WIP.addAndGet(this, -missed);
                            if (missed == 0) {
                                return;
                            }
                        }
                        else {
                            missed = w;
                        }
                        continue Label_0035;
                    }
                }
                q.clear();
            }
        }
        
        void drain() {
            if (ParallelSourceMain.WIP.getAndIncrement(this) != 0) {
                return;
            }
            if (this.sourceMode == 1) {
                this.drainSync();
            }
            else {
                this.drainAsync();
            }
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(ParallelSourceMain.class, "wip");
            SUBSCRIBER_COUNT = AtomicIntegerFieldUpdater.newUpdater(ParallelSourceMain.class, "subscriberCount");
        }
        
        static final class ParallelSourceInner<T> implements InnerProducer<T>
        {
            final ParallelSourceMain<T> parent;
            final int index;
            final int length;
            
            ParallelSourceInner(final ParallelSourceMain<T> parent, final int index, final int length) {
                this.index = index;
                this.length = length;
                this.parent = parent;
            }
            
            @Override
            public CoreSubscriber<? super T> actual() {
                return this.parent.subscribers[this.index];
            }
            
            @Nullable
            @Override
            public Object scanUnsafe(final Attr key) {
                if (key == Attr.PARENT) {
                    return this.parent;
                }
                if (key == Attr.RUN_STYLE) {
                    return Attr.RunStyle.SYNC;
                }
                return super.scanUnsafe(key);
            }
            
            @Override
            public void request(final long n) {
                if (Operators.validate(n)) {
                    final AtomicLongArray ra = this.parent.requests;
                    while (true) {
                        final long r = ra.get(this.index);
                        if (r == Long.MAX_VALUE) {
                            return;
                        }
                        final long u = Operators.addCap(r, n);
                        if (!ra.compareAndSet(this.index, r, u)) {
                            continue;
                        }
                        if (this.parent.subscriberCount == this.length) {
                            this.parent.drain();
                            break;
                        }
                        break;
                    }
                }
            }
            
            @Override
            public void cancel() {
                this.parent.cancel();
            }
        }
    }
}
