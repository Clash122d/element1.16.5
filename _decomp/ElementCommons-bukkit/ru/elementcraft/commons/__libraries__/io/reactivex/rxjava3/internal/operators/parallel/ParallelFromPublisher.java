// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelFromPublisher<T> extends ParallelFlowable<T>
{
    final Publisher<? extends T> source;
    final int parallelism;
    final int prefetch;
    
    public ParallelFromPublisher(final Publisher<? extends T> source, final int parallelism, final int prefetch) {
        this.source = source;
        this.parallelism = parallelism;
        this.prefetch = prefetch;
    }
    
    @Override
    public int parallelism() {
        return this.parallelism;
    }
    
    @Override
    public void subscribe(Subscriber<? super T>[] subscribers) {
        subscribers = RxJavaPlugins.onSubscribe((ParallelFlowable<Object>)this, (Subscriber<? super Object>[])subscribers);
        if (!this.validate(subscribers)) {
            return;
        }
        this.source.subscribe(new ParallelDispatcher<Object>(subscribers, this.prefetch));
    }
    
    static final class ParallelDispatcher<T> extends AtomicInteger implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -4470634016609963609L;
        final Subscriber<? super T>[] subscribers;
        final AtomicLongArray requests;
        final long[] emissions;
        final int prefetch;
        final int limit;
        Subscription upstream;
        SimpleQueue<T> queue;
        Throwable error;
        volatile boolean done;
        int index;
        volatile boolean cancelled;
        final AtomicInteger subscriberCount;
        int produced;
        int sourceMode;
        
        ParallelDispatcher(final Subscriber<? super T>[] subscribers, final int prefetch) {
            this.subscriberCount = new AtomicInteger();
            this.subscribers = subscribers;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            final int m = subscribers.length;
            (this.requests = new AtomicLongArray(m + m + 1)).lazySet(m + m, m);
            this.emissions = new long[m];
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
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
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<T>(this.prefetch);
                this.setupSubscribers();
                s.request(this.prefetch);
            }
        }
        
        void setupSubscribers() {
            final Subscriber<? super T>[] subs = this.subscribers;
            for (int m = subs.length, i = 0; i < m; ++i) {
                this.subscriberCount.lazySet(i + 1);
                subs[i].onSubscribe(new RailSubscription(i, m));
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 0 && !this.queue.offer(t)) {
                this.upstream.cancel();
                this.onError(new QueueOverflowException());
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        void cancel(final int m) {
            if (this.requests.decrementAndGet(m) == 0L) {
                this.cancelled = true;
                this.upstream.cancel();
                if (this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        void drainAsync() {
            int missed = 1;
            final SimpleQueue<T> q = this.queue;
            final Subscriber<? super T>[] a = this.subscribers;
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
                    Label_0393: {
                        if (!empty) {
                            final long requestAtIndex = r.get(idx);
                            final long emissionAtIndex = e[idx];
                            if (requestAtIndex != emissionAtIndex && r.get(n + idx) == 0L) {
                                T v;
                                try {
                                    v = q.poll();
                                }
                                catch (final Throwable ex2) {
                                    Exceptions.throwIfFatal(ex2);
                                    this.upstream.cancel();
                                    for (final Subscriber<? super T> s2 : a) {
                                        s2.onError(ex2);
                                    }
                                    return;
                                }
                                if (v == null) {
                                    break Label_0393;
                                }
                                a[idx].onNext(v);
                                e[idx] = emissionAtIndex + 1L;
                                final int c = ++consumed;
                                if (c == this.limit) {
                                    consumed = 0;
                                    this.upstream.request(c);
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
                    final int w = this.get();
                    if (w == missed) {
                        this.index = idx;
                        this.produced = consumed;
                        missed = this.addAndGet(-missed);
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
            final SimpleQueue<T> q = this.queue;
            final Subscriber<? super T>[] a = this.subscribers;
            final AtomicLongArray r = this.requests;
            final long[] e = this.emissions;
            final int n = e.length;
            int idx = this.index;
        Label_0035:
            while (true) {
                int notReady = 0;
                while (!this.cancelled) {
                    final boolean empty = q.isEmpty();
                    if (empty) {
                        for (final Subscriber<? super T> s : a) {
                            s.onComplete();
                        }
                        return;
                    }
                    final long requestAtIndex = r.get(idx);
                    final long emissionAtIndex = e[idx];
                    if (requestAtIndex != emissionAtIndex && r.get(n + idx) == 0L) {
                        T v;
                        try {
                            v = q.poll();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            this.upstream.cancel();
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
                        e[idx] = emissionAtIndex + 1L;
                        notReady = 0;
                    }
                    else {
                        ++notReady;
                    }
                    if (++idx == n) {
                        idx = 0;
                    }
                    if (notReady == n) {
                        final int w = this.get();
                        if (w == missed) {
                            this.index = idx;
                            missed = this.addAndGet(-missed);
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
            if (this.getAndIncrement() != 0) {
                return;
            }
            if (this.sourceMode == 1) {
                this.drainSync();
            }
            else {
                this.drainAsync();
            }
        }
        
        final class RailSubscription implements Subscription
        {
            final int j;
            final int m;
            
            RailSubscription(final int j, final int m) {
                this.j = j;
                this.m = m;
            }
            
            @Override
            public void request(final long n) {
                if (SubscriptionHelper.validate(n)) {
                    final AtomicLongArray ra = ParallelDispatcher.this.requests;
                    while (true) {
                        final long r = ra.get(this.j);
                        if (r == Long.MAX_VALUE) {
                            return;
                        }
                        final long u = BackpressureHelper.addCap(r, n);
                        if (!ra.compareAndSet(this.j, r, u)) {
                            continue;
                        }
                        if (ParallelDispatcher.this.subscriberCount.get() == this.m) {
                            ParallelDispatcher.this.drain();
                            break;
                        }
                        break;
                    }
                }
            }
            
            @Override
            public void cancel() {
                if (ParallelDispatcher.this.requests.compareAndSet(this.m + this.j, 0L, 1L)) {
                    ParallelDispatcher.this.cancel(this.m + this.m);
                }
            }
        }
    }
}
