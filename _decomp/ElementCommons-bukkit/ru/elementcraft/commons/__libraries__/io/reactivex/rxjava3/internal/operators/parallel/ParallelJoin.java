// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class ParallelJoin<T> extends Flowable<T>
{
    final ParallelFlowable<? extends T> source;
    final int prefetch;
    final boolean delayErrors;
    
    public ParallelJoin(final ParallelFlowable<? extends T> source, final int prefetch, final boolean delayErrors) {
        this.source = source;
        this.prefetch = prefetch;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        JoinSubscriptionBase<T> parent;
        if (this.delayErrors) {
            parent = new JoinSubscriptionDelayError<T>(s, this.source.parallelism(), this.prefetch);
        }
        else {
            parent = new JoinSubscription<T>(s, this.source.parallelism(), this.prefetch);
        }
        s.onSubscribe(parent);
        this.source.subscribe(parent.subscribers);
    }
    
    abstract static class JoinSubscriptionBase<T> extends AtomicInteger implements Subscription
    {
        private static final long serialVersionUID = 3100232009247827843L;
        final Subscriber<? super T> downstream;
        final JoinInnerSubscriber<T>[] subscribers;
        final AtomicThrowable errors;
        final AtomicLong requested;
        volatile boolean cancelled;
        final AtomicInteger done;
        
        JoinSubscriptionBase(final Subscriber<? super T> actual, final int n, final int prefetch) {
            this.errors = new AtomicThrowable();
            this.requested = new AtomicLong();
            this.done = new AtomicInteger();
            this.downstream = actual;
            final JoinInnerSubscriber<T>[] a = new JoinInnerSubscriber[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new JoinInnerSubscriber<T>(this, prefetch);
            }
            this.subscribers = a;
            this.done.lazySet(n);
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
                this.cancelAll();
                if (this.getAndIncrement() == 0) {
                    this.cleanup();
                }
            }
        }
        
        void cancelAll() {
            for (final JoinInnerSubscriber<T> s : this.subscribers) {
                s.cancel();
            }
        }
        
        void cleanup() {
            for (final JoinInnerSubscriber<T> s : this.subscribers) {
                s.queue = null;
            }
        }
        
        abstract void onNext(final JoinInnerSubscriber<T> inner, final T value);
        
        abstract void onError(final Throwable e);
        
        abstract void onComplete();
        
        abstract void drain();
    }
    
    static final class JoinSubscription<T> extends JoinSubscriptionBase<T>
    {
        private static final long serialVersionUID = 6312374661811000451L;
        
        JoinSubscription(final Subscriber<? super T> actual, final int n, final int prefetch) {
            super(actual, n, prefetch);
        }
        
        public void onNext(final JoinInnerSubscriber<T> inner, final T value) {
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                if (this.requested.get() != 0L) {
                    this.downstream.onNext(value);
                    if (this.requested.get() != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    inner.request(1L);
                }
                else {
                    final SimplePlainQueue<T> q = inner.getQueue();
                    if (!q.offer(value)) {
                        this.cancelAll();
                        final Throwable mbe = new QueueOverflowException();
                        if (this.errors.compareAndSet(null, mbe)) {
                            this.downstream.onError(mbe);
                        }
                        else {
                            RxJavaPlugins.onError(mbe);
                        }
                        return;
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SimplePlainQueue<T> q = inner.getQueue();
                if (!q.offer(value)) {
                    this.cancelAll();
                    this.onError(new QueueOverflowException());
                    return;
                }
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        public void onError(final Throwable e) {
            if (this.errors.compareAndSet(null, e)) {
                this.cancelAll();
                this.drain();
            }
            else if (e != this.errors.get()) {
                RxJavaPlugins.onError(e);
            }
        }
        
        public void onComplete() {
            this.done.decrementAndGet();
            this.drain();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            this.drainLoop();
        }
        
        void drainLoop() {
            int missed = 1;
            final JoinInnerSubscriber<T>[] s = this.subscribers;
            final int n = s.length;
            final Subscriber<? super T> a = this.downstream;
            while (true) {
                final long r = this.requested.get();
                long e = 0L;
            Label_0209:
                while (e != r) {
                    if (this.cancelled) {
                        this.cleanup();
                        return;
                    }
                    final Throwable ex = this.errors.get();
                    if (ex != null) {
                        this.cleanup();
                        a.onError(ex);
                        return;
                    }
                    final boolean d = this.done.get() == 0;
                    boolean empty = true;
                    for (int i = 0; i < s.length; ++i) {
                        final JoinInnerSubscriber<T> inner = s[i];
                        final SimplePlainQueue<T> q = inner.queue;
                        if (q != null) {
                            final T v = q.poll();
                            if (v != null) {
                                empty = false;
                                a.onNext(v);
                                inner.requestOne();
                                if (++e == r) {
                                    break Label_0209;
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
                    final Throwable ex = this.errors.get();
                    if (ex != null) {
                        this.cleanup();
                        a.onError(ex);
                        return;
                    }
                    final boolean d = this.done.get() == 0;
                    boolean empty = true;
                    for (final JoinInnerSubscriber<T> inner : s) {
                        final SimpleQueue<T> q2 = inner.queue;
                        if (q2 != null && !q2.isEmpty()) {
                            empty = false;
                            break;
                        }
                    }
                    if (d && empty) {
                        a.onComplete();
                        return;
                    }
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this.requested, e);
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
    
    static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T>
    {
        private static final long serialVersionUID = -5737965195918321883L;
        
        JoinSubscriptionDelayError(final Subscriber<? super T> actual, final int n, final int prefetch) {
            super(actual, n, prefetch);
        }
        
        @Override
        void onNext(final JoinInnerSubscriber<T> inner, final T value) {
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                if (this.requested.get() != 0L) {
                    this.downstream.onNext(value);
                    if (this.requested.get() != Long.MAX_VALUE) {
                        this.requested.decrementAndGet();
                    }
                    inner.request(1L);
                }
                else {
                    final SimplePlainQueue<T> q = inner.getQueue();
                    if (!q.offer(value)) {
                        inner.cancel();
                        this.errors.tryAddThrowableOrReport(new QueueOverflowException());
                        this.done.decrementAndGet();
                        this.drainLoop();
                        return;
                    }
                }
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SimplePlainQueue<T> q = inner.getQueue();
                if (!q.offer(value)) {
                    inner.cancel();
                    this.errors.tryAddThrowableOrReport(new QueueOverflowException());
                    this.done.decrementAndGet();
                }
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        void onError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.done.decrementAndGet();
                this.drain();
            }
        }
        
        @Override
        void onComplete() {
            this.done.decrementAndGet();
            this.drain();
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            this.drainLoop();
        }
        
        void drainLoop() {
            int missed = 1;
            final JoinInnerSubscriber<T>[] s = this.subscribers;
            final int n = s.length;
            final Subscriber<? super T> a = this.downstream;
            while (true) {
                final long r = this.requested.get();
                long e = 0L;
            Label_0179:
                while (e != r) {
                    if (this.cancelled) {
                        this.cleanup();
                        return;
                    }
                    final boolean d = this.done.get() == 0;
                    boolean empty = true;
                    for (final JoinInnerSubscriber<T> inner : s) {
                        final SimplePlainQueue<T> q = inner.queue;
                        if (q != null) {
                            final T v = q.poll();
                            if (v != null) {
                                empty = false;
                                a.onNext(v);
                                inner.requestOne();
                                if (++e == r) {
                                    break Label_0179;
                                }
                            }
                        }
                    }
                    if (d && empty) {
                        this.errors.tryTerminateConsumer(a);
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
                    final boolean d = this.done.get() == 0;
                    boolean empty = true;
                    for (final JoinInnerSubscriber<T> inner : s) {
                        final SimpleQueue<T> q2 = inner.queue;
                        if (q2 != null && !q2.isEmpty()) {
                            empty = false;
                            break;
                        }
                    }
                    if (d && empty) {
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this.requested, e);
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
    
    static final class JoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = 8410034718427740355L;
        final JoinSubscriptionBase<T> parent;
        final int prefetch;
        final int limit;
        long produced;
        volatile SimplePlainQueue<T> queue;
        
        JoinInnerSubscriber(final JoinSubscriptionBase<T> parent, final int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this, s, this.prefetch);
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
        
        public void requestOne() {
            final long p = this.produced + 1L;
            if (p == this.limit) {
                this.produced = 0L;
                this.get().request(p);
            }
            else {
                this.produced = p;
            }
        }
        
        public void request(final long n) {
            final long p = this.produced + n;
            if (p >= this.limit) {
                this.produced = 0L;
                this.get().request(p);
            }
            else {
                this.produced = p;
            }
        }
        
        public boolean cancel() {
            return SubscriptionHelper.cancel(this);
        }
        
        SimplePlainQueue<T> getQueue() {
            SimplePlainQueue<T> q = this.queue;
            if (q == null) {
                q = new SpscArrayQueue<T>(this.prefetch);
                this.queue = q;
            }
            return q;
        }
    }
}
