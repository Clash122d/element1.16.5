// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.InnerQueuedSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.InnerQueuedSubscriberSupport;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableConcatMapEager<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;
    final ErrorMode errorMode;
    
    public FlowableConcatMapEager(final Flowable<T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch, final ErrorMode errorMode) {
        super(source);
        this.mapper = mapper;
        this.maxConcurrency = maxConcurrency;
        this.prefetch = prefetch;
        this.errorMode = errorMode;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new ConcatMapEagerDelayErrorSubscriber<Object, Object>(s, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode));
    }
    
    static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, InnerQueuedSubscriberSupport<R>
    {
        private static final long serialVersionUID = -4255299542215038287L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final int maxConcurrency;
        final int prefetch;
        final ErrorMode errorMode;
        final AtomicThrowable errors;
        final AtomicLong requested;
        final SpscLinkedArrayQueue<InnerQueuedSubscriber<R>> subscribers;
        Subscription upstream;
        volatile boolean cancelled;
        volatile boolean done;
        volatile InnerQueuedSubscriber<R> current;
        
        ConcatMapEagerDelayErrorSubscriber(final Subscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch, final ErrorMode errorMode) {
            this.downstream = actual;
            this.mapper = mapper;
            this.maxConcurrency = maxConcurrency;
            this.prefetch = prefetch;
            this.errorMode = errorMode;
            this.subscribers = new SpscLinkedArrayQueue<InnerQueuedSubscriber<R>>(Math.min(prefetch, maxConcurrency));
            this.errors = new AtomicThrowable();
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request((this.maxConcurrency == Integer.MAX_VALUE) ? Long.MAX_VALUE : ((long)this.maxConcurrency));
            }
        }
        
        @Override
        public void onNext(final T t) {
            Publisher<? extends R> p;
            try {
                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(t), "The mapper returned a null Publisher");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            final InnerQueuedSubscriber<R> inner = new InnerQueuedSubscriber<R>(this, this.prefetch);
            if (this.cancelled) {
                return;
            }
            this.subscribers.offer(inner);
            p.subscribe(inner);
            if (this.cancelled) {
                inner.cancel();
                this.drainAndCancel();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.errors.tryTerminateAndReport();
            this.drainAndCancel();
        }
        
        void drainAndCancel() {
            if (this.getAndIncrement() == 0) {
                do {
                    this.cancelAll();
                } while (this.decrementAndGet() != 0);
            }
        }
        
        void cancelAll() {
            InnerQueuedSubscriber<R> inner = this.current;
            this.current = null;
            if (inner != null) {
                inner.cancel();
            }
            while ((inner = this.subscribers.poll()) != null) {
                inner.cancel();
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
        public void innerNext(final InnerQueuedSubscriber<R> inner, final R value) {
            if (inner.queue().offer(value)) {
                this.drain();
            }
            else {
                inner.cancel();
                this.innerError(inner, MissingBackpressureException.createDefault());
            }
        }
        
        @Override
        public void innerError(final InnerQueuedSubscriber<R> inner, final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                inner.setDone();
                if (this.errorMode != ErrorMode.END) {
                    this.upstream.cancel();
                }
                this.drain();
            }
        }
        
        @Override
        public void innerComplete(final InnerQueuedSubscriber<R> inner) {
            inner.setDone();
            this.drain();
        }
        
        @Override
        public void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            InnerQueuedSubscriber<R> inner = this.current;
            final Subscriber<? super R> a = this.downstream;
            final ErrorMode em = this.errorMode;
            while (true) {
                final long r = this.requested.get();
                long e = 0L;
                if (inner == null) {
                    if (em != ErrorMode.END) {
                        final Throwable ex = this.errors.get();
                        if (ex != null) {
                            this.cancelAll();
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                    }
                    final boolean outerDone = this.done;
                    inner = this.subscribers.poll();
                    if (outerDone && inner == null) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    if (inner != null) {
                        this.current = inner;
                    }
                }
                boolean continueNextSource = false;
                if (inner != null) {
                    final SimpleQueue<R> q = inner.queue();
                    if (q != null) {
                        while (e != r) {
                            if (this.cancelled) {
                                this.cancelAll();
                                return;
                            }
                            if (em == ErrorMode.IMMEDIATE) {
                                final Throwable ex2 = this.errors.get();
                                if (ex2 != null) {
                                    this.current = null;
                                    inner.cancel();
                                    this.cancelAll();
                                    this.errors.tryTerminateConsumer(this.downstream);
                                    return;
                                }
                            }
                            final boolean d = inner.isDone();
                            R v;
                            try {
                                v = q.poll();
                            }
                            catch (final Throwable ex3) {
                                Exceptions.throwIfFatal(ex3);
                                this.current = null;
                                inner.cancel();
                                this.cancelAll();
                                a.onError(ex3);
                                return;
                            }
                            final boolean empty = v == null;
                            if (d && empty) {
                                inner = null;
                                this.current = null;
                                this.upstream.request(1L);
                                continueNextSource = true;
                                break;
                            }
                            if (empty) {
                                break;
                            }
                            a.onNext(v);
                            ++e;
                            inner.request(1L);
                        }
                        if (e == r) {
                            if (this.cancelled) {
                                this.cancelAll();
                                return;
                            }
                            if (em == ErrorMode.IMMEDIATE) {
                                final Throwable ex2 = this.errors.get();
                                if (ex2 != null) {
                                    this.current = null;
                                    inner.cancel();
                                    this.cancelAll();
                                    this.errors.tryTerminateConsumer(this.downstream);
                                    return;
                                }
                            }
                            final boolean d = inner.isDone();
                            final boolean empty2 = q.isEmpty();
                            if (d && empty2) {
                                inner = null;
                                this.current = null;
                                this.upstream.request(1L);
                                continueNextSource = true;
                            }
                        }
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    this.requested.addAndGet(-e);
                }
                if (continueNextSource) {
                    continue;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
}
