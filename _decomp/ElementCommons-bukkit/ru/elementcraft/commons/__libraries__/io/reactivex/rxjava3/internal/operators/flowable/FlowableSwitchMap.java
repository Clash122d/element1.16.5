// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableSwitchMap<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final int bufferSize;
    final boolean delayErrors;
    
    public FlowableSwitchMap(final Flowable<T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int bufferSize, final boolean delayErrors) {
        super(source);
        this.mapper = mapper;
        this.bufferSize = bufferSize;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe((Publisher<T>)this.source, (Subscriber<? super Object>)s, (Function<? super T, ? extends Publisher<?>>)this.mapper)) {
            return;
        }
        this.source.subscribe(new SwitchMapSubscriber<Object, Object>(s, this.mapper, this.bufferSize, this.delayErrors));
    }
    
    static final class SwitchMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -3491074160481096299L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final int bufferSize;
        final boolean delayErrors;
        volatile boolean done;
        final AtomicThrowable errors;
        volatile boolean cancelled;
        Subscription upstream;
        final AtomicReference<SwitchMapInnerSubscriber<T, R>> active;
        final AtomicLong requested;
        static final SwitchMapInnerSubscriber<Object, Object> CANCELLED;
        volatile long unique;
        
        SwitchMapSubscriber(final Subscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int bufferSize, final boolean delayErrors) {
            this.active = new AtomicReference<SwitchMapInnerSubscriber<T, R>>();
            this.requested = new AtomicLong();
            this.downstream = actual;
            this.mapper = mapper;
            this.bufferSize = bufferSize;
            this.delayErrors = delayErrors;
            this.errors = new AtomicThrowable();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            final long c = this.unique + 1L;
            this.unique = c;
            SwitchMapInnerSubscriber<T, R> inner = this.active.get();
            if (inner != null) {
                inner.cancel();
            }
            Publisher<? extends R> p;
            try {
                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(t), "The publisher returned is null");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.upstream.cancel();
                this.onError(e);
                return;
            }
            final SwitchMapInnerSubscriber<T, R> nextInner = new SwitchMapInnerSubscriber<T, R>(this, c, this.bufferSize);
            do {
                inner = this.active.get();
                if (inner == SwitchMapSubscriber.CANCELLED) {
                    return;
                }
            } while (!this.active.compareAndSet(inner, nextInner));
            p.subscribe(nextInner);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.done && this.errors.tryAddThrowable(t)) {
                if (!this.delayErrors) {
                    this.disposeInner();
                }
                this.done = true;
                this.drain();
            }
            else {
                RxJavaPlugins.onError(t);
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
                if (this.unique == 0L) {
                    this.upstream.request(Long.MAX_VALUE);
                }
                else {
                    this.drain();
                }
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                this.disposeInner();
                this.errors.tryTerminateAndReport();
            }
        }
        
        void disposeInner() {
            final SwitchMapInnerSubscriber<T, R> a = this.active.getAndSet((SwitchMapInnerSubscriber<T, R>)SwitchMapSubscriber.CANCELLED);
            if (a != SwitchMapSubscriber.CANCELLED && a != null) {
                a.cancel();
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final Subscriber<? super R> a = this.downstream;
            int missing = 1;
            while (!this.cancelled) {
                if (this.done) {
                    if (this.delayErrors) {
                        if (this.active.get() == null) {
                            this.errors.tryTerminateConsumer(a);
                            return;
                        }
                    }
                    else {
                        final Throwable err = this.errors.get();
                        if (err != null) {
                            this.disposeInner();
                            this.errors.tryTerminateConsumer(a);
                            return;
                        }
                        if (this.active.get() == null) {
                            a.onComplete();
                            return;
                        }
                    }
                }
                final SwitchMapInnerSubscriber<T, R> inner = this.active.get();
                final SimpleQueue<R> q = (inner != null) ? inner.queue : null;
                if (q != null) {
                    final long r = this.requested.get();
                    long e = 0L;
                    boolean retry = false;
                    while (e != r) {
                        if (this.cancelled) {
                            return;
                        }
                        boolean d = inner.done;
                        R v;
                        try {
                            v = q.poll();
                        }
                        catch (final Throwable ex) {
                            Exceptions.throwIfFatal(ex);
                            inner.cancel();
                            this.errors.tryAddThrowableOrReport(ex);
                            d = true;
                            v = null;
                        }
                        final boolean empty = v == null;
                        if (inner != this.active.get()) {
                            retry = true;
                            break;
                        }
                        if (d) {
                            if (!this.delayErrors) {
                                final Throwable err2 = this.errors.get();
                                if (err2 != null) {
                                    this.errors.tryTerminateConsumer(a);
                                    return;
                                }
                                if (empty) {
                                    this.active.compareAndSet(inner, null);
                                    retry = true;
                                    break;
                                }
                            }
                            else if (empty) {
                                this.active.compareAndSet(inner, null);
                                retry = true;
                                break;
                            }
                        }
                        if (empty) {
                            break;
                        }
                        a.onNext(v);
                        ++e;
                    }
                    if (e == r && inner.done) {
                        if (!this.delayErrors) {
                            final Throwable err3 = this.errors.get();
                            if (err3 != null) {
                                this.disposeInner();
                                this.errors.tryTerminateConsumer(a);
                                return;
                            }
                            if (q.isEmpty()) {
                                this.active.compareAndSet(inner, null);
                                continue;
                            }
                        }
                        else if (q.isEmpty()) {
                            this.active.compareAndSet(inner, null);
                            continue;
                        }
                    }
                    if (e != 0L && !this.cancelled) {
                        if (r != Long.MAX_VALUE) {
                            this.requested.addAndGet(-e);
                        }
                        inner.request(e);
                    }
                    if (retry) {
                        continue;
                    }
                }
                missing = this.addAndGet(-missing);
                if (missing == 0) {
                    return;
                }
            }
        }
        
        static {
            (CANCELLED = new SwitchMapInnerSubscriber<Object, Object>(null, -1L, 1)).cancel();
        }
    }
    
    static final class SwitchMapInnerSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>
    {
        private static final long serialVersionUID = 3837284832786408377L;
        final SwitchMapSubscriber<T, R> parent;
        final long index;
        final int bufferSize;
        volatile SimpleQueue<R> queue;
        volatile boolean done;
        int fusionMode;
        
        SwitchMapInnerSubscriber(final SwitchMapSubscriber<T, R> parent, final long index, final int bufferSize) {
            this.parent = parent;
            this.index = index;
            this.bufferSize = bufferSize;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this, s)) {
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<R> qs = (QueueSubscription<R>)s;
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
                        s.request(this.bufferSize);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<R>(this.bufferSize);
                s.request(this.bufferSize);
            }
        }
        
        @Override
        public void onNext(final R t) {
            final SwitchMapSubscriber<T, R> p = this.parent;
            if (this.index == p.unique) {
                if (this.fusionMode == 0 && !this.queue.offer(t)) {
                    this.onError(new QueueOverflowException());
                    return;
                }
                p.drain();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final SwitchMapSubscriber<T, R> p = this.parent;
            if (this.index == p.unique && p.errors.tryAddThrowable(t)) {
                if (!p.delayErrors) {
                    p.upstream.cancel();
                    p.done = true;
                }
                this.done = true;
                p.drain();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            final SwitchMapSubscriber<T, R> p = this.parent;
            if (this.index == p.unique) {
                this.done = true;
                p.drain();
            }
        }
        
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }
        
        public void request(final long n) {
            if (this.fusionMode != 1) {
                this.get().request(n);
            }
        }
    }
}
