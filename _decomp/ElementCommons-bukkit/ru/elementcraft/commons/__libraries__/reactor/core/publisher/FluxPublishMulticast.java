// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxPublishMulticast<T, R> extends InternalFluxOperator<T, R> implements Fuseable
{
    final Function<? super Flux<T>, ? extends Publisher<? extends R>> transform;
    final Supplier<? extends Queue<T>> queueSupplier;
    final int prefetch;
    
    FluxPublishMulticast(final Flux<? extends T> source, final Function<? super Flux<T>, ? extends Publisher<? extends R>> transform, final int prefetch, final Supplier<? extends Queue<T>> queueSupplier) {
        super(source);
        if (prefetch < 1) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + prefetch);
        }
        this.prefetch = prefetch;
        this.transform = Objects.requireNonNull(transform, "transform");
        this.queueSupplier = Objects.requireNonNull(queueSupplier, "queueSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return this.prefetch;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final FluxPublishMulticaster<T> multicast = new FluxPublishMulticaster<T>(this.prefetch, this.queueSupplier, actual.currentContext());
        final Publisher<? extends R> out = (Publisher<? extends R>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)this.transform.apply(multicast), "The transform returned a null Publisher"));
        if (out instanceof Fuseable) {
            out.subscribe(new CancelFuseableMulticaster<Object>(actual, multicast));
        }
        else {
            out.subscribe(new CancelMulticaster<Object>(actual, multicast));
        }
        return multicast;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FluxPublishMulticaster<T> extends Flux<T> implements InnerConsumer<T>, PublishMulticasterParent
    {
        final int limit;
        final int prefetch;
        final Supplier<? extends Queue<T>> queueSupplier;
        Queue<T> queue;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<FluxPublishMulticaster, Subscription> S;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<FluxPublishMulticaster> WIP;
        volatile PublishMulticastInner<T>[] subscribers;
        static final AtomicReferenceFieldUpdater<FluxPublishMulticaster, PublishMulticastInner[]> SUBSCRIBERS;
        static final PublishMulticastInner[] EMPTY;
        static final PublishMulticastInner[] TERMINATED;
        volatile boolean done;
        volatile boolean connected;
        Throwable error;
        final Context context;
        int produced;
        int sourceMode;
        
        FluxPublishMulticaster(final int prefetch, final Supplier<? extends Queue<T>> queueSupplier, final Context ctx) {
            this.prefetch = prefetch;
            this.limit = Operators.unboundedOrLimit(prefetch);
            this.queueSupplier = queueSupplier;
            FluxPublishMulticaster.SUBSCRIBERS.lazySet(this, FluxPublishMulticaster.EMPTY);
            this.context = ctx;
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
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.prefetch;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.queue != null) ? this.queue.size() : 0;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Override
        public Context currentContext() {
            return this.context;
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super T> actual) {
            final PublishMulticastInner<T> pcs = new PublishMulticastInner<T>(this, actual);
            actual.onSubscribe(pcs);
            if (this.add(pcs)) {
                if (pcs.requested == Long.MIN_VALUE) {
                    this.remove(pcs);
                    return;
                }
                this.drain();
            }
            else {
                final Throwable ex = this.error;
                if (ex != null) {
                    actual.onError(ex);
                }
                else {
                    actual.onComplete();
                }
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(FluxPublishMulticaster.S, this, s)) {
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                    final int m = qs.requestFusion(3);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.connected = true;
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = qs;
                        this.connected = true;
                        s.request(Operators.unboundedOrPrefetch(this.prefetch));
                        return;
                    }
                }
                this.queue = (Queue)this.queueSupplier.get();
                this.connected = true;
                s.request(Operators.unboundedOrPrefetch(this.prefetch));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.context);
                return;
            }
            if (this.sourceMode != 2 && !this.queue.offer(t)) {
                this.onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow("Queue is full: Reactive Streams source doesn't respect backpressure"), t, this.context));
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.context);
                return;
            }
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (FluxPublishMulticaster.WIP.getAndIncrement(this) != 0) {
                return;
            }
            if (this.sourceMode == 1) {
                this.drainSync();
            }
            else {
                this.drainAsync();
            }
        }
        
        void drainSync() {
            int missed = 1;
            do {
                if (this.connected) {
                    if (this.s == Operators.cancelledSubscription()) {
                        this.queue.clear();
                        return;
                    }
                    final Queue<T> queue = this.queue;
                    PublishMulticastInner<T>[] a = this.subscribers;
                    int n = a.length;
                    if (n != 0) {
                        long r = Long.MAX_VALUE;
                        for (int i = 0; i < n; ++i) {
                            final long u = a[i].requested;
                            if (u != Long.MIN_VALUE) {
                                r = Math.min(r, u);
                            }
                        }
                        long e;
                        for (e = 0L; e != r; ++e) {
                            if (this.s == Operators.cancelledSubscription()) {
                                queue.clear();
                                return;
                            }
                            T v;
                            try {
                                v = queue.poll();
                            }
                            catch (final Throwable ex) {
                                this.error = Operators.onOperatorError(this.s, ex, this.context);
                                queue.clear();
                                a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                                n = a.length;
                                for (int j = 0; j < n; ++j) {
                                    a[j].actual.onError(ex);
                                }
                                return;
                            }
                            if (v == null) {
                                a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                                n = a.length;
                                for (int k = 0; k < n; ++k) {
                                    a[k].actual.onComplete();
                                }
                                return;
                            }
                            for (int k = 0; k < n; ++k) {
                                a[k].actual.onNext(v);
                            }
                        }
                        if (this.s == Operators.cancelledSubscription()) {
                            queue.clear();
                            return;
                        }
                        if (queue.isEmpty()) {
                            a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                            n = a.length;
                            for (int l = 0; l < n; ++l) {
                                a[l].actual.onComplete();
                            }
                            return;
                        }
                        if (e != 0L) {
                            for (int l = 0; l < n; ++l) {
                                a[l].produced(e);
                            }
                        }
                    }
                }
                missed = FluxPublishMulticaster.WIP.addAndGet(this, -missed);
            } while (missed != 0);
        }
        
        void drainAsync() {
            int missed = 1;
            int p = this.produced;
            do {
                if (this.connected) {
                    if (this.s == Operators.cancelledSubscription()) {
                        this.queue.clear();
                        return;
                    }
                    final Queue<T> queue = this.queue;
                    PublishMulticastInner<T>[] a = this.subscribers;
                    int n = a.length;
                    if (n != 0) {
                        long r = Long.MAX_VALUE;
                        for (int i = 0; i < n; ++i) {
                            final long u = a[i].requested;
                            if (u != Long.MIN_VALUE) {
                                r = Math.min(r, u);
                            }
                        }
                        long e = 0L;
                        while (e != r) {
                            if (this.s == Operators.cancelledSubscription()) {
                                queue.clear();
                                return;
                            }
                            final boolean d = this.done;
                            T v;
                            try {
                                v = queue.poll();
                            }
                            catch (final Throwable ex) {
                                queue.clear();
                                this.error = Operators.onOperatorError(this.s, ex, this.context);
                                a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                                n = a.length;
                                for (int j = 0; j < n; ++j) {
                                    a[j].actual.onError(ex);
                                }
                                return;
                            }
                            final boolean empty = v == null;
                            if (d) {
                                final Throwable ex2 = this.error;
                                if (ex2 != null) {
                                    queue.clear();
                                    a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                                    n = a.length;
                                    for (int k = 0; k < n; ++k) {
                                        a[k].actual.onError(ex2);
                                    }
                                    return;
                                }
                                if (empty) {
                                    a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                                    n = a.length;
                                    for (int k = 0; k < n; ++k) {
                                        a[k].actual.onComplete();
                                    }
                                    return;
                                }
                            }
                            if (empty) {
                                break;
                            }
                            for (int j = 0; j < n; ++j) {
                                a[j].actual.onNext(v);
                            }
                            ++e;
                            if (++p != this.limit) {
                                continue;
                            }
                            this.s.request(p);
                            p = 0;
                        }
                        if (e == r) {
                            if (this.s == Operators.cancelledSubscription()) {
                                queue.clear();
                                return;
                            }
                            final boolean d = this.done;
                            if (d) {
                                final Throwable ex3 = this.error;
                                if (ex3 != null) {
                                    queue.clear();
                                    a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                                    n = a.length;
                                    for (int l = 0; l < n; ++l) {
                                        a[l].actual.onError(ex3);
                                    }
                                    return;
                                }
                                if (queue.isEmpty()) {
                                    a = FluxPublishMulticaster.SUBSCRIBERS.getAndSet(this, FluxPublishMulticaster.TERMINATED);
                                    n = a.length;
                                    for (int l = 0; l < n; ++l) {
                                        a[l].actual.onComplete();
                                    }
                                    return;
                                }
                            }
                        }
                        if (e != 0L) {
                            for (int m = 0; m < n; ++m) {
                                a[m].produced(e);
                            }
                        }
                    }
                }
                this.produced = p;
                missed = FluxPublishMulticaster.WIP.addAndGet(this, -missed);
            } while (missed != 0);
        }
        
        boolean add(final PublishMulticastInner<T> s) {
            while (true) {
                final PublishMulticastInner<T>[] a = this.subscribers;
                if (a == FluxPublishMulticaster.TERMINATED) {
                    return false;
                }
                final int n = a.length;
                final PublishMulticastInner<T>[] b = new PublishMulticastInner[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = s;
                if (FluxPublishMulticaster.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return true;
                }
            }
        }
        
        void remove(final PublishMulticastInner<T> s) {
            while (true) {
                final PublishMulticastInner<T>[] a = this.subscribers;
                if (a == FluxPublishMulticaster.TERMINATED || a == FluxPublishMulticaster.EMPTY) {
                    return;
                }
                final int n = a.length;
                int j = -1;
                for (int i = 0; i < n; ++i) {
                    if (a[i] == s) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                PublishMulticastInner<T>[] b;
                if (n == 1) {
                    b = FluxPublishMulticaster.EMPTY;
                }
                else {
                    b = new PublishMulticastInner[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                if (FluxPublishMulticaster.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return;
                }
            }
        }
        
        @Override
        public void terminate() {
            Operators.terminate(FluxPublishMulticaster.S, this);
            if (FluxPublishMulticaster.WIP.getAndIncrement(this) == 0 && this.connected) {
                this.queue.clear();
            }
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(FluxPublishMulticaster.class, Subscription.class, "s");
            WIP = AtomicIntegerFieldUpdater.newUpdater(FluxPublishMulticaster.class, "wip");
            SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(FluxPublishMulticaster.class, (Class<PublishMulticastInner[]>)PublishMulticastInner[].class, "subscribers");
            EMPTY = new PublishMulticastInner[0];
            TERMINATED = new PublishMulticastInner[0];
        }
    }
    
    static final class PublishMulticastInner<T> implements InnerProducer<T>
    {
        final FluxPublishMulticaster<T> parent;
        final CoreSubscriber<? super T> actual;
        volatile long requested;
        static final AtomicLongFieldUpdater<PublishMulticastInner> REQUESTED;
        
        PublishMulticastInner(final FluxPublishMulticaster<T> parent, final CoreSubscriber<? super T> actual) {
            this.parent = parent;
            this.actual = actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Math.max(0L, this.requested);
            }
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return Long.MIN_VALUE == this.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCapCancellable(PublishMulticastInner.REQUESTED, this, n);
                this.parent.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (PublishMulticastInner.REQUESTED.getAndSet(this, Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.remove(this);
                this.parent.drain();
            }
        }
        
        void produced(final long n) {
            Operators.producedCancellable(PublishMulticastInner.REQUESTED, this, n);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(PublishMulticastInner.class, "requested");
        }
    }
    
    static final class CancelMulticaster<T> implements InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final PublishMulticasterParent parent;
        Subscription s;
        
        CancelMulticaster(final CoreSubscriber<? super T> actual, final PublishMulticasterParent parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            this.parent.terminate();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
            this.parent.terminate();
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
            this.parent.terminate();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public void clear() {
        }
        
        @Override
        public boolean isEmpty() {
            return false;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            return null;
        }
    }
    
    static final class CancelFuseableMulticaster<T> implements InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final PublishMulticasterParent parent;
        QueueSubscription<T> s;
        
        CancelFuseableMulticaster(final CoreSubscriber<? super T> actual, final PublishMulticasterParent parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            this.parent.terminate();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = Operators.as(s);
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
            this.parent.terminate();
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
            this.parent.terminate();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return this.s.requestFusion(requestedMode);
        }
        
        @Nullable
        @Override
        public T poll() {
            return this.s.poll();
        }
        
        @Override
        public boolean isEmpty() {
            return this.s.isEmpty();
        }
        
        @Override
        public int size() {
            return this.s.size();
        }
        
        @Override
        public void clear() {
            this.s.clear();
        }
    }
    
    interface PublishMulticasterParent
    {
        void terminate();
    }
}
