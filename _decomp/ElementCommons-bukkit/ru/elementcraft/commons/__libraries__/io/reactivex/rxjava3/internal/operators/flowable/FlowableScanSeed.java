// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class FlowableScanSeed<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final BiFunction<R, ? super T, R> accumulator;
    final Supplier<R> seedSupplier;
    
    public FlowableScanSeed(final Flowable<T> source, final Supplier<R> seedSupplier, final BiFunction<R, ? super T, R> accumulator) {
        super(source);
        this.accumulator = accumulator;
        this.seedSupplier = seedSupplier;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        R r;
        try {
            r = Objects.requireNonNull(this.seedSupplier.get(), "The seed supplied is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptySubscription.error(e, s);
            return;
        }
        this.source.subscribe(new ScanSeedSubscriber<Object, Object>(s, this.accumulator, r, Flowable.bufferSize()));
    }
    
    static final class ScanSeedSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -1776795561228106469L;
        final Subscriber<? super R> downstream;
        final BiFunction<R, ? super T, R> accumulator;
        final SimplePlainQueue<R> queue;
        final AtomicLong requested;
        final int prefetch;
        final int limit;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        Subscription upstream;
        R value;
        int consumed;
        
        ScanSeedSubscriber(final Subscriber<? super R> actual, final BiFunction<R, ? super T, R> accumulator, final R value, final int prefetch) {
            this.downstream = actual;
            this.accumulator = accumulator;
            this.value = value;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            (this.queue = new SpscArrayQueue<R>(prefetch)).offer(value);
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(this.prefetch - 1);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            R v = this.value;
            try {
                v = Objects.requireNonNull(this.accumulator.apply(v, t), "The accumulator returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                this.upstream.cancel();
                this.onError(ex);
                return;
            }
            this.value = v;
            this.queue.offer(v);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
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
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            if (this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super R> a = this.downstream;
            final SimplePlainQueue<R> q = this.queue;
            final int lim = this.limit;
            int c = this.consumed;
            while (true) {
                final long r = this.requested.get();
                long e = 0L;
                while (e != r) {
                    if (this.cancelled) {
                        q.clear();
                        return;
                    }
                    final boolean d = this.done;
                    if (d) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            q.clear();
                            a.onError(ex);
                            return;
                        }
                    }
                    final R v = q.poll();
                    final boolean empty = v == null;
                    if (d && empty) {
                        a.onComplete();
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                    ++e;
                    if (++c != lim) {
                        continue;
                    }
                    c = 0;
                    this.upstream.request(lim);
                }
                if (e == r && this.done) {
                    final Throwable ex2 = this.error;
                    if (ex2 != null) {
                        q.clear();
                        a.onError(ex2);
                        return;
                    }
                    if (q.isEmpty()) {
                        a.onComplete();
                        return;
                    }
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this.requested, e);
                }
                this.consumed = c;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
}
