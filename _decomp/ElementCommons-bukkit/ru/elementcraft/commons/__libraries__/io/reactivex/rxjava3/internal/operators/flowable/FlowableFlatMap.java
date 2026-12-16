// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableFlatMap<T, U> extends AbstractFlowableWithUpstream<T, U>
{
    final Function<? super T, ? extends Publisher<? extends U>> mapper;
    final boolean delayErrors;
    final int maxConcurrency;
    final int bufferSize;
    
    public FlowableFlatMap(final Flowable<T> source, final Function<? super T, ? extends Publisher<? extends U>> mapper, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
        super(source);
        this.mapper = mapper;
        this.delayErrors = delayErrors;
        this.maxConcurrency = maxConcurrency;
        this.bufferSize = bufferSize;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super U> s) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe((Publisher<T>)this.source, (Subscriber<? super Object>)s, (Function<? super T, ? extends Publisher<?>>)this.mapper)) {
            return;
        }
        this.source.subscribe(subscribe((Subscriber<? super Object>)s, (Function<? super T, ? extends Publisher<?>>)this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
    }
    
    public static <T, U> FlowableSubscriber<T> subscribe(final Subscriber<? super U> s, final Function<? super T, ? extends Publisher<? extends U>> mapper, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
        return new MergeSubscriber<T, Object>(s, mapper, delayErrors, maxConcurrency, bufferSize);
    }
    
    static final class MergeSubscriber<T, U> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -2117620485640801370L;
        final Subscriber<? super U> downstream;
        final Function<? super T, ? extends Publisher<? extends U>> mapper;
        final boolean delayErrors;
        final int maxConcurrency;
        final int bufferSize;
        volatile SimplePlainQueue<U> queue;
        volatile boolean done;
        final AtomicThrowable errors;
        volatile boolean cancelled;
        final AtomicReference<InnerSubscriber<?, ?>[]> subscribers;
        static final InnerSubscriber<?, ?>[] EMPTY;
        static final InnerSubscriber<?, ?>[] CANCELLED;
        final AtomicLong requested;
        Subscription upstream;
        long uniqueId;
        long lastId;
        int lastIndex;
        int scalarEmitted;
        final int scalarLimit;
        
        MergeSubscriber(final Subscriber<? super U> actual, final Function<? super T, ? extends Publisher<? extends U>> mapper, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
            this.errors = new AtomicThrowable();
            this.subscribers = new AtomicReference<InnerSubscriber<?, ?>[]>();
            this.requested = new AtomicLong();
            this.downstream = actual;
            this.mapper = mapper;
            this.delayErrors = delayErrors;
            this.maxConcurrency = maxConcurrency;
            this.bufferSize = bufferSize;
            this.scalarLimit = Math.max(1, maxConcurrency >> 1);
            this.subscribers.lazySet(MergeSubscriber.EMPTY);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                if (!this.cancelled) {
                    if (this.maxConcurrency == Integer.MAX_VALUE) {
                        s.request(Long.MAX_VALUE);
                    }
                    else {
                        s.request(this.maxConcurrency);
                    }
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            Publisher<? extends U> p;
            try {
                p = Objects.requireNonNull((Publisher<? extends U>)this.mapper.apply(t), "The mapper returned a null Publisher");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.upstream.cancel();
                this.onError(e);
                return;
            }
            if (p instanceof Supplier) {
                U u;
                try {
                    u = ((Supplier)p).get();
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.errors.tryAddThrowableOrReport(ex);
                    this.drain();
                    return;
                }
                if (u != null) {
                    this.tryEmitScalar(u);
                }
                else if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled && ++this.scalarEmitted == this.scalarLimit) {
                    this.scalarEmitted = 0;
                    this.upstream.request(this.scalarLimit);
                }
            }
            else {
                final InnerSubscriber<T, U> inner = new InnerSubscriber<T, U>(this, this.bufferSize, this.uniqueId++);
                if (this.addInner(inner)) {
                    p.subscribe(inner);
                }
            }
        }
        
        boolean addInner(final InnerSubscriber<T, U> inner) {
            while (true) {
                final InnerSubscriber<?, ?>[] a = this.subscribers.get();
                if (a == MergeSubscriber.CANCELLED) {
                    inner.dispose();
                    return false;
                }
                final int n = a.length;
                final InnerSubscriber<?, ?>[] b = new InnerSubscriber[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = inner;
                if (this.subscribers.compareAndSet(a, b)) {
                    return true;
                }
            }
        }
        
        void removeInner(final InnerSubscriber<T, U> inner) {
            while (true) {
                final InnerSubscriber<?, ?>[] a = this.subscribers.get();
                final int n = a.length;
                if (n == 0) {
                    return;
                }
                int j = -1;
                for (int i = 0; i < n; ++i) {
                    if (a[i] == inner) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                InnerSubscriber<?, ?>[] b;
                if (n == 1) {
                    b = MergeSubscriber.EMPTY;
                }
                else {
                    b = new InnerSubscriber[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                if (this.subscribers.compareAndSet(a, b)) {
                    return;
                }
            }
        }
        
        SimpleQueue<U> getMainQueue() {
            SimplePlainQueue<U> q = this.queue;
            if (q == null) {
                if (this.maxConcurrency == Integer.MAX_VALUE) {
                    q = new SpscLinkedArrayQueue<U>(this.bufferSize);
                }
                else {
                    q = new SpscArrayQueue<U>(this.maxConcurrency);
                }
                this.queue = q;
            }
            return q;
        }
        
        void tryEmitScalar(final U value) {
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                final long r = this.requested.get();
                SimpleQueue<U> q = this.queue;
                if (r != 0L && (q == null || q.isEmpty())) {
                    this.downstream.onNext(value);
                    if (r != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled && ++this.scalarEmitted == this.scalarLimit) {
                        this.scalarEmitted = 0;
                        this.upstream.request(this.scalarLimit);
                    }
                }
                else {
                    if (q == null) {
                        q = this.getMainQueue();
                    }
                    if (!q.offer(value)) {
                        this.onError(new QueueOverflowException());
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SimpleQueue<U> q2 = this.getMainQueue();
                if (!q2.offer(value)) {
                    this.onError(new QueueOverflowException());
                    return;
                }
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        void tryEmit(final U value, final InnerSubscriber<T, U> inner) {
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                final long r = this.requested.get();
                SimpleQueue<U> q = inner.queue;
                if (r != 0L && (q == null || q.isEmpty())) {
                    this.downstream.onNext(value);
                    if (r != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    inner.requestMore(1L);
                }
                else {
                    if (q == null) {
                        q = new SpscArrayQueue<U>(this.bufferSize);
                        inner.queue = q;
                    }
                    if (!q.offer(value)) {
                        this.onError(new QueueOverflowException());
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                SimpleQueue<U> q2 = inner.queue;
                if (q2 == null) {
                    q2 = new SpscArrayQueue<U>(this.bufferSize);
                    inner.queue = q2;
                }
                if (!q2.offer(value)) {
                    this.onError(new QueueOverflowException());
                    return;
                }
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.done = true;
                if (!this.delayErrors) {
                    for (final InnerSubscriber<?, ?> a : this.subscribers.getAndSet(MergeSubscriber.CANCELLED)) {
                        a.dispose();
                    }
                }
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                this.disposeAll();
                if (this.getAndIncrement() == 0) {
                    final SimpleQueue<U> q = this.queue;
                    if (q != null) {
                        q.clear();
                    }
                }
            }
        }
        
        void drain() {
            if (this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }
        
        void drainLoop() {
            final Subscriber<? super U> child = this.downstream;
            int missed = 1;
            while (!this.checkTerminate()) {
                SimplePlainQueue<U> svq = this.queue;
                long r = this.requested.get();
                final boolean unbounded = r == Long.MAX_VALUE;
                long replenishMain = 0L;
                if (svq != null) {
                    long scalarEmission = 0L;
                    U o = null;
                    while (r != 0L) {
                        o = svq.poll();
                        if (this.checkTerminate()) {
                            return;
                        }
                        if (o == null) {
                            break;
                        }
                        child.onNext(o);
                        ++replenishMain;
                        ++scalarEmission;
                        --r;
                    }
                    if (scalarEmission != 0L) {
                        if (unbounded) {
                            r = Long.MAX_VALUE;
                        }
                        else {
                            r = this.requested.addAndGet(-scalarEmission);
                        }
                    }
                }
                final boolean d = this.done;
                svq = this.queue;
                final InnerSubscriber<?, ?>[] inner = this.subscribers.get();
                final int n = inner.length;
                if (d && (svq == null || svq.isEmpty()) && n == 0) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                boolean innerCompleted = false;
                if (n != 0) {
                    final long startId = this.lastId;
                    int index = this.lastIndex;
                    if (n <= index || inner[index].id != startId) {
                        if (n <= index) {
                            index = 0;
                        }
                        int j = index;
                        for (int i = 0; i < n && inner[j].id != startId; ++i) {
                            if (++j == n) {
                                j = 0;
                            }
                        }
                        index = j;
                        this.lastIndex = j;
                        this.lastId = inner[j].id;
                    }
                    int j = index;
                Label_0642:
                    for (int i = 0; i < n; ++i) {
                        if (this.checkTerminate()) {
                            return;
                        }
                        final InnerSubscriber<T, U> is = (InnerSubscriber<T, U>)inner[j];
                        U o2 = null;
                        do {
                            final SimpleQueue<U> q = is.queue;
                            if (q == null) {
                                break;
                            }
                            long produced;
                            for (produced = 0L; r != 0L; --r, ++produced) {
                                if (this.checkTerminate()) {
                                    return;
                                }
                                try {
                                    o2 = q.poll();
                                }
                                catch (final Throwable ex) {
                                    Exceptions.throwIfFatal(ex);
                                    is.dispose();
                                    this.errors.tryAddThrowableOrReport(ex);
                                    if (!this.delayErrors) {
                                        this.upstream.cancel();
                                    }
                                    if (this.checkTerminate()) {
                                        return;
                                    }
                                    this.removeInner(is);
                                    innerCompleted = true;
                                    ++i;
                                    continue Label_0642;
                                }
                                if (o2 == null) {
                                    break;
                                }
                                child.onNext(o2);
                            }
                            if (produced != 0L) {
                                if (!unbounded) {
                                    r = this.requested.addAndGet(-produced);
                                }
                                else {
                                    r = Long.MAX_VALUE;
                                }
                                is.requestMore(produced);
                            }
                            if (r == 0L) {
                                break;
                            }
                        } while (o2 != null);
                        final boolean innerDone = is.done;
                        final SimpleQueue<U> innerQueue = is.queue;
                        if (innerDone && (innerQueue == null || innerQueue.isEmpty())) {
                            this.removeInner(is);
                            if (this.checkTerminate()) {
                                return;
                            }
                            ++replenishMain;
                            innerCompleted = true;
                        }
                        if (r == 0L) {
                            break;
                        }
                        if (++j == n) {
                            j = 0;
                        }
                    }
                    this.lastIndex = j;
                    this.lastId = inner[j].id;
                }
                if (replenishMain != 0L && !this.cancelled) {
                    this.upstream.request(replenishMain);
                }
                if (innerCompleted) {
                    continue;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminate() {
            if (this.cancelled) {
                this.clearScalarQueue();
                return true;
            }
            if (!this.delayErrors && this.errors.get() != null) {
                this.clearScalarQueue();
                this.errors.tryTerminateConsumer(this.downstream);
                return true;
            }
            return false;
        }
        
        void clearScalarQueue() {
            final SimpleQueue<U> q = this.queue;
            if (q != null) {
                q.clear();
            }
        }
        
        void disposeAll() {
            final InnerSubscriber<?, ?>[] a = this.subscribers.getAndSet(MergeSubscriber.CANCELLED);
            if (a != MergeSubscriber.CANCELLED) {
                for (final InnerSubscriber<?, ?> inner : a) {
                    inner.dispose();
                }
                this.errors.tryTerminateAndReport();
            }
        }
        
        void innerError(final InnerSubscriber<T, U> inner, final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                inner.done = true;
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    for (final InnerSubscriber<?, ?> a : this.subscribers.getAndSet(MergeSubscriber.CANCELLED)) {
                        a.dispose();
                    }
                }
                this.drain();
            }
        }
        
        static {
            EMPTY = new InnerSubscriber[0];
            CANCELLED = new InnerSubscriber[0];
        }
    }
    
    static final class InnerSubscriber<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<U>, Disposable
    {
        private static final long serialVersionUID = -4606175640614850599L;
        final long id;
        final MergeSubscriber<T, U> parent;
        final int limit;
        final int bufferSize;
        volatile boolean done;
        volatile SimpleQueue<U> queue;
        long produced;
        int fusionMode;
        
        InnerSubscriber(final MergeSubscriber<T, U> parent, final int bufferSize, final long id) {
            this.id = id;
            this.parent = parent;
            this.bufferSize = bufferSize;
            this.limit = bufferSize >> 2;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this, s)) {
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<U> qs = (QueueSubscription<U>)s;
                    final int m = qs.requestFusion(7);
                    if (m == 1) {
                        this.fusionMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (m == 2) {
                        this.fusionMode = m;
                        this.queue = qs;
                    }
                }
                s.request(this.bufferSize);
            }
        }
        
        @Override
        public void onNext(final U t) {
            if (this.fusionMode != 2) {
                this.parent.tryEmit(t, this);
            }
            else {
                this.parent.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            this.parent.innerError(this, t);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }
        
        void requestMore(final long n) {
            if (this.fusionMode != 1) {
                final long p = this.produced + n;
                if (p >= this.limit) {
                    this.produced = 0L;
                    this.get().request(p);
                }
                else {
                    this.produced = p;
                }
            }
        }
        
        @Override
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }
    }
}
