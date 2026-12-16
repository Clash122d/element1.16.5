// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.CompositeDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class MaybeMergeArray<T> extends Flowable<T>
{
    final MaybeSource<? extends T>[] sources;
    
    public MaybeMergeArray(final MaybeSource<? extends T>[] sources) {
        this.sources = sources;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final MaybeSource<? extends T>[] maybes = this.sources;
        final int n = maybes.length;
        SimpleQueueWithConsumerIndex<Object> queue;
        if (n <= bufferSize()) {
            queue = new MpscFillOnceSimpleQueue<Object>(n);
        }
        else {
            queue = new ClqSimpleQueue<Object>();
        }
        final MergeMaybeObserver<T> parent = new MergeMaybeObserver<T>(s, n, queue);
        s.onSubscribe(parent);
        final AtomicThrowable e = parent.errors;
        for (final MaybeSource<? extends T> source : maybes) {
            if (parent.isCancelled() || e.get() != null) {
                return;
            }
            source.subscribe(parent);
        }
    }
    
    static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements MaybeObserver<T>
    {
        private static final long serialVersionUID = -660395290758764731L;
        final Subscriber<? super T> downstream;
        final CompositeDisposable set;
        final AtomicLong requested;
        final SimpleQueueWithConsumerIndex<Object> queue;
        final AtomicThrowable errors;
        final int sourceCount;
        volatile boolean cancelled;
        boolean outputFused;
        long consumed;
        
        MergeMaybeObserver(final Subscriber<? super T> actual, final int sourceCount, final SimpleQueueWithConsumerIndex<Object> queue) {
            this.downstream = actual;
            this.sourceCount = sourceCount;
            this.set = new CompositeDisposable();
            this.requested = new AtomicLong();
            this.errors = new AtomicThrowable();
            this.queue = queue;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Nullable
        @Override
        public T poll() {
            Object o;
            do {
                o = this.queue.poll();
            } while (o == NotificationLite.COMPLETE);
            return (T)o;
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
                this.set.dispose();
                if (this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.set.add(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.queue.offer(value);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.set.dispose();
                this.queue.offer(NotificationLite.COMPLETE);
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.queue.offer(NotificationLite.COMPLETE);
            this.drain();
        }
        
        boolean isCancelled() {
            return this.cancelled;
        }
        
        void drainNormal() {
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final SimpleQueueWithConsumerIndex<Object> q = this.queue;
            long e = this.consumed;
            while (true) {
                final long r = this.requested.get();
                while (e != r) {
                    if (this.cancelled) {
                        q.clear();
                        return;
                    }
                    final Throwable ex = this.errors.get();
                    if (ex != null) {
                        q.clear();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (q.consumerIndex() == this.sourceCount) {
                        a.onComplete();
                        return;
                    }
                    final Object v = q.poll();
                    if (v == null) {
                        break;
                    }
                    if (v == NotificationLite.COMPLETE) {
                        continue;
                    }
                    a.onNext((Object)v);
                    ++e;
                }
                if (e == r) {
                    final Throwable ex = this.errors.get();
                    if (ex != null) {
                        q.clear();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    while (q.peek() == NotificationLite.COMPLETE) {
                        q.drop();
                    }
                    if (q.consumerIndex() == this.sourceCount) {
                        a.onComplete();
                        return;
                    }
                }
                this.consumed = e;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void drainFused() {
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final SimpleQueueWithConsumerIndex<Object> q = this.queue;
            while (!this.cancelled) {
                final Throwable ex = this.errors.get();
                if (ex != null) {
                    q.clear();
                    a.onError(ex);
                    return;
                }
                final boolean d = q.producerIndex() == this.sourceCount;
                if (!q.isEmpty()) {
                    a.onNext(null);
                }
                if (d) {
                    a.onComplete();
                    return;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
            q.clear();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            if (this.outputFused) {
                this.drainFused();
            }
            else {
                this.drainNormal();
            }
        }
    }
    
    static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements SimpleQueueWithConsumerIndex<T>
    {
        private static final long serialVersionUID = -7969063454040569579L;
        final AtomicInteger producerIndex;
        int consumerIndex;
        
        MpscFillOnceSimpleQueue(final int length) {
            super(length);
            this.producerIndex = new AtomicInteger();
        }
        
        @Override
        public boolean offer(final T value) {
            Objects.requireNonNull(value, "value is null");
            final int idx = this.producerIndex.getAndIncrement();
            if (idx < this.length()) {
                this.lazySet(idx, value);
                return true;
            }
            return false;
        }
        
        @Override
        public boolean offer(final T v1, final T v2) {
            throw new UnsupportedOperationException();
        }
        
        @Nullable
        @Override
        public T poll() {
            final int ci = this.consumerIndex;
            if (ci == this.length()) {
                return null;
            }
            final AtomicInteger pi = this.producerIndex;
            while (true) {
                final T v = this.get(ci);
                if (v != null) {
                    this.consumerIndex = ci + 1;
                    this.lazySet(ci, null);
                    return v;
                }
                if (pi.get() == ci) {
                    return null;
                }
            }
        }
        
        @Override
        public T peek() {
            final int ci = this.consumerIndex;
            if (ci == this.length()) {
                return null;
            }
            return this.get(ci);
        }
        
        @Override
        public void drop() {
            final int ci = this.consumerIndex;
            this.lazySet(ci, null);
            this.consumerIndex = ci + 1;
        }
        
        @Override
        public boolean isEmpty() {
            return this.consumerIndex == this.producerIndex();
        }
        
        @Override
        public void clear() {
            while (this.poll() != null && !this.isEmpty()) {}
        }
        
        @Override
        public int consumerIndex() {
            return this.consumerIndex;
        }
        
        @Override
        public int producerIndex() {
            return this.producerIndex.get();
        }
    }
    
    static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements SimpleQueueWithConsumerIndex<T>
    {
        private static final long serialVersionUID = -4025173261791142821L;
        int consumerIndex;
        final AtomicInteger producerIndex;
        
        ClqSimpleQueue() {
            this.producerIndex = new AtomicInteger();
        }
        
        @Override
        public boolean offer(final T v1, final T v2) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean offer(final T e) {
            this.producerIndex.getAndIncrement();
            return super.offer(e);
        }
        
        @Nullable
        @Override
        public T poll() {
            final T v = super.poll();
            if (v != null) {
                ++this.consumerIndex;
            }
            return v;
        }
        
        @Override
        public int consumerIndex() {
            return this.consumerIndex;
        }
        
        @Override
        public int producerIndex() {
            return this.producerIndex.get();
        }
        
        @Override
        public void drop() {
            this.poll();
        }
    }
    
    interface SimpleQueueWithConsumerIndex<T> extends SimpleQueue<T>
    {
        @Nullable
        T poll();
        
        T peek();
        
        void drop();
        
        int consumerIndex();
        
        int producerIndex();
    }
}
