// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableZip<T, R> extends Flowable<R>
{
    final Publisher<? extends T>[] sources;
    final Iterable<? extends Publisher<? extends T>> sourcesIterable;
    final Function<? super Object[], ? extends R> zipper;
    final int bufferSize;
    final boolean delayError;
    
    public FlowableZip(final Publisher<? extends T>[] sources, final Iterable<? extends Publisher<? extends T>> sourcesIterable, final Function<? super Object[], ? extends R> zipper, final int bufferSize, final boolean delayError) {
        this.sources = sources;
        this.sourcesIterable = sourcesIterable;
        this.zipper = zipper;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    public void subscribeActual(final Subscriber<? super R> s) {
        Publisher<? extends T>[] sources = this.sources;
        int count = 0;
        if (sources == null) {
            sources = new Publisher[8];
            for (final Publisher<? extends T> p : this.sourcesIterable) {
                if (count == sources.length) {
                    final Publisher<? extends T>[] b = new Publisher[count + (count >> 2)];
                    System.arraycopy(sources, 0, b, 0, count);
                    sources = b;
                }
                sources[count++] = p;
            }
        }
        else {
            count = sources.length;
        }
        if (count == 0) {
            EmptySubscription.complete(s);
            return;
        }
        final ZipCoordinator<T, R> coordinator = new ZipCoordinator<T, R>(s, this.zipper, count, this.bufferSize, this.delayError);
        s.onSubscribe(coordinator);
        coordinator.subscribe(sources, count);
    }
    
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Subscription
    {
        private static final long serialVersionUID = -2434867452883857743L;
        final Subscriber<? super R> downstream;
        final ZipSubscriber<T, R>[] subscribers;
        final Function<? super Object[], ? extends R> zipper;
        final AtomicLong requested;
        final AtomicThrowable errors;
        final boolean delayErrors;
        volatile boolean cancelled;
        final Object[] current;
        
        ZipCoordinator(final Subscriber<? super R> actual, final Function<? super Object[], ? extends R> zipper, final int n, final int prefetch, final boolean delayErrors) {
            this.downstream = actual;
            this.zipper = zipper;
            this.delayErrors = delayErrors;
            final ZipSubscriber<T, R>[] a = new ZipSubscriber[n];
            for (int i = 0; i < n; ++i) {
                a[i] = new ZipSubscriber<T, R>(this, prefetch);
            }
            this.current = new Object[n];
            this.subscribers = a;
            this.requested = new AtomicLong();
            this.errors = new AtomicThrowable();
        }
        
        void subscribe(final Publisher<? extends T>[] sources, final int n) {
            final ZipSubscriber<T, R>[] a = this.subscribers;
            for (int i = 0; i < n; ++i) {
                if (this.cancelled || (!this.delayErrors && this.errors.get() != null)) {
                    return;
                }
                sources[i].subscribe(a[i]);
            }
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
            }
        }
        
        void error(final ZipSubscriber<T, R> inner, final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                inner.done = true;
                this.drain();
            }
        }
        
        void cancelAll() {
            for (final ZipSubscriber<T, R> s : this.subscribers) {
                s.cancel();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final Subscriber<? super R> a = this.downstream;
            final ZipSubscriber<T, R>[] qs = this.subscribers;
            final int n = qs.length;
            final Object[] values = this.current;
            int missed = 1;
            while (true) {
                final long r = this.requested.get();
                long e = 0L;
                while (r != e) {
                    if (this.cancelled) {
                        return;
                    }
                    if (!this.delayErrors && this.errors.get() != null) {
                        this.cancelAll();
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                    boolean empty = false;
                    for (int j = 0; j < n; ++j) {
                        final ZipSubscriber<T, R> inner = qs[j];
                        if (values[j] == null) {
                            boolean d = inner.done;
                            final SimpleQueue<T> q = inner.queue;
                            T v = null;
                            try {
                                v = ((q != null) ? q.poll() : null);
                            }
                            catch (final Throwable ex) {
                                Exceptions.throwIfFatal(ex);
                                this.errors.tryAddThrowableOrReport(ex);
                                if (!this.delayErrors) {
                                    this.cancelAll();
                                    this.errors.tryTerminateConsumer(a);
                                    return;
                                }
                                d = true;
                            }
                            final boolean sourceEmpty = v == null;
                            if (d && sourceEmpty) {
                                this.cancelAll();
                                this.errors.tryTerminateConsumer(a);
                                return;
                            }
                            if (!sourceEmpty) {
                                values[j] = v;
                            }
                            else {
                                empty = true;
                            }
                        }
                    }
                    if (empty) {
                        break;
                    }
                    R v2;
                    try {
                        v2 = Objects.requireNonNull((R)this.zipper.apply(values.clone()), "The zipper returned a null value");
                    }
                    catch (final Throwable ex2) {
                        Exceptions.throwIfFatal(ex2);
                        this.cancelAll();
                        this.errors.tryAddThrowableOrReport(ex2);
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                    a.onNext(v2);
                    ++e;
                    Arrays.fill(values, null);
                }
                if (r == e) {
                    if (this.cancelled) {
                        return;
                    }
                    if (!this.delayErrors && this.errors.get() != null) {
                        this.cancelAll();
                        this.errors.tryTerminateConsumer(a);
                        return;
                    }
                    for (int i = 0; i < n; ++i) {
                        final ZipSubscriber<T, R> inner2 = qs[i];
                        if (values[i] == null) {
                            boolean d2 = inner2.done;
                            final SimpleQueue<T> q2 = inner2.queue;
                            T v3 = null;
                            try {
                                v3 = ((q2 != null) ? q2.poll() : null);
                            }
                            catch (final Throwable ex3) {
                                Exceptions.throwIfFatal(ex3);
                                this.errors.tryAddThrowableOrReport(ex3);
                                if (!this.delayErrors) {
                                    this.cancelAll();
                                    this.errors.tryTerminateConsumer(a);
                                    return;
                                }
                                d2 = true;
                            }
                            final boolean empty2 = v3 == null;
                            if (d2 && empty2) {
                                this.cancelAll();
                                this.errors.tryTerminateConsumer(a);
                                return;
                            }
                            if (!empty2) {
                                values[i] = v3;
                            }
                        }
                    }
                }
                if (e != 0L) {
                    for (final ZipSubscriber<T, R> inner3 : qs) {
                        inner3.request(e);
                    }
                    if (r != Long.MAX_VALUE) {
                        this.requested.addAndGet(-e);
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
    
    static final class ZipSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -4627193790118206028L;
        final ZipCoordinator<T, R> parent;
        final int prefetch;
        final int limit;
        SimpleQueue<T> queue;
        long produced;
        volatile boolean done;
        int sourceMode;
        
        ZipSubscriber(final ZipCoordinator<T, R> parent, final int prefetch) {
            this.parent = parent;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this, s)) {
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> f = (QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = f;
                        this.done = true;
                        this.parent.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = f;
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<T>(this.prefetch);
                s.request(this.prefetch);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            this.parent.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.parent.error(this, t);
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
        
        @Override
        public void request(final long n) {
            if (this.sourceMode != 1) {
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
    }
}
