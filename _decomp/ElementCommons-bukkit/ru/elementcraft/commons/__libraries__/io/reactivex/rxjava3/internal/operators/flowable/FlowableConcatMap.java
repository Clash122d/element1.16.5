// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HalfSerializer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableConcatMap<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    final int prefetch;
    final ErrorMode errorMode;
    
    public FlowableConcatMap(final Flowable<T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch, final ErrorMode errorMode) {
        super(source);
        this.mapper = mapper;
        this.prefetch = prefetch;
        this.errorMode = errorMode;
    }
    
    public static <T, R> Subscriber<T> subscribe(final Subscriber<? super R> s, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch, final ErrorMode errorMode) {
        switch (errorMode) {
            case BOUNDARY: {
                return new ConcatMapDelayed<T, Object>(s, mapper, prefetch, false);
            }
            case END: {
                return new ConcatMapDelayed<T, Object>(s, mapper, prefetch, true);
            }
            default: {
                return new ConcatMapImmediate<T, Object>(s, mapper, prefetch);
            }
        }
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe((Publisher<T>)this.source, (Subscriber<? super Object>)s, (Function<? super T, ? extends Publisher<?>>)this.mapper)) {
            return;
        }
        this.source.subscribe(subscribe((Subscriber<? super Object>)s, (Function<? super T, ? extends Publisher<?>>)this.mapper, this.prefetch, this.errorMode));
    }
    
    abstract static class BaseConcatMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, ConcatMapSupport<R>, Subscription
    {
        private static final long serialVersionUID = -3511336836796789179L;
        final ConcatMapInner<R> inner;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        final int prefetch;
        final int limit;
        Subscription upstream;
        int consumed;
        SimpleQueue<T> queue;
        volatile boolean done;
        volatile boolean cancelled;
        final AtomicThrowable errors;
        volatile boolean active;
        int sourceMode;
        
        BaseConcatMapSubscriber(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch) {
            this.mapper = mapper;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            this.inner = new ConcatMapInner<R>(this);
            this.errors = new AtomicThrowable();
        }
        
        @Override
        public final void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> f = (QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = m;
                        this.queue = f;
                        this.done = true;
                        this.subscribeActual();
                        this.drain();
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = m;
                        this.queue = f;
                        this.subscribeActual();
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<T>(this.prefetch);
                this.subscribeActual();
                s.request(this.prefetch);
            }
        }
        
        abstract void drain();
        
        abstract void subscribeActual();
        
        @Override
        public final void onNext(final T t) {
            if (this.sourceMode != 2 && !this.queue.offer(t)) {
                this.upstream.cancel();
                this.onError(new QueueOverflowException());
                return;
            }
            this.drain();
        }
        
        @Override
        public final void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        public final void innerComplete() {
            this.active = false;
            this.drain();
        }
    }
    
    static final class ConcatMapImmediate<T, R> extends BaseConcatMapSubscriber<T, R>
    {
        private static final long serialVersionUID = 7898995095634264146L;
        final Subscriber<? super R> downstream;
        final AtomicInteger wip;
        
        ConcatMapImmediate(final Subscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch) {
            super(mapper, prefetch);
            this.downstream = actual;
            this.wip = new AtomicInteger();
        }
        
        @Override
        void subscribeActual() {
            this.downstream.onSubscribe(this);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.inner.cancel();
            HalfSerializer.onError(this.downstream, t, this, this.errors);
        }
        
        @Override
        public void innerNext(final R value) {
            HalfSerializer.onNext(this.downstream, value, this, this.errors);
        }
        
        @Override
        public void innerError(final Throwable e) {
            this.upstream.cancel();
            HalfSerializer.onError(this.downstream, e, this, this.errors);
        }
        
        @Override
        public void request(final long n) {
            this.inner.request(n);
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.upstream.cancel();
                this.errors.tryTerminateAndReport();
            }
        }
        
        @Override
        void drain() {
            if (this.wip.getAndIncrement() == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        final boolean d = this.done;
                        T v;
                        try {
                            v = this.queue.poll();
                        }
                        catch (final Throwable e) {
                            Exceptions.throwIfFatal(e);
                            this.upstream.cancel();
                            this.errors.tryAddThrowableOrReport(e);
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            this.downstream.onComplete();
                            return;
                        }
                        if (!empty) {
                            Publisher<? extends R> p;
                            try {
                                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(v), "The mapper returned a null Publisher");
                            }
                            catch (final Throwable e2) {
                                Exceptions.throwIfFatal(e2);
                                this.upstream.cancel();
                                this.errors.tryAddThrowableOrReport(e2);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                            if (this.sourceMode != 1) {
                                final int c = this.consumed + 1;
                                if (c == this.limit) {
                                    this.consumed = 0;
                                    this.upstream.request(c);
                                }
                                else {
                                    this.consumed = c;
                                }
                            }
                            if (p instanceof Supplier) {
                                final Supplier<R> supplier = (Supplier)p;
                                R vr;
                                try {
                                    vr = supplier.get();
                                }
                                catch (final Throwable e3) {
                                    Exceptions.throwIfFatal(e3);
                                    this.upstream.cancel();
                                    this.errors.tryAddThrowableOrReport(e3);
                                    this.errors.tryTerminateConsumer(this.downstream);
                                    return;
                                }
                                if (vr == null) {
                                    continue;
                                }
                                if (this.inner.isUnbounded()) {
                                    if (!HalfSerializer.onNext(this.downstream, vr, this, this.errors)) {
                                        return;
                                    }
                                    continue;
                                }
                                else {
                                    this.active = true;
                                    this.inner.setSubscription(new SimpleScalarSubscription<Object>(vr, this.inner));
                                }
                            }
                            else {
                                this.active = true;
                                p.subscribe(this.inner);
                            }
                        }
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }
    
    static final class SimpleScalarSubscription<T> extends AtomicBoolean implements Subscription
    {
        private static final long serialVersionUID = -7606889335172043256L;
        final Subscriber<? super T> downstream;
        final T value;
        
        SimpleScalarSubscription(final T value, final Subscriber<? super T> downstream) {
            this.value = value;
            this.downstream = downstream;
        }
        
        @Override
        public void request(final long n) {
            if (n > 0L && this.compareAndSet(false, true)) {
                final Subscriber<? super T> a = this.downstream;
                a.onNext(this.value);
                a.onComplete();
            }
        }
        
        @Override
        public void cancel() {
        }
    }
    
    static final class ConcatMapDelayed<T, R> extends BaseConcatMapSubscriber<T, R>
    {
        private static final long serialVersionUID = -2945777694260521066L;
        final Subscriber<? super R> downstream;
        final boolean veryEnd;
        
        ConcatMapDelayed(final Subscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch, final boolean veryEnd) {
            super(mapper, prefetch);
            this.downstream = actual;
            this.veryEnd = veryEnd;
        }
        
        @Override
        void subscribeActual() {
            this.downstream.onSubscribe(this);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.errors.tryAddThrowableOrReport(t)) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void innerNext(final R value) {
            this.downstream.onNext(value);
        }
        
        @Override
        public void innerError(final Throwable e) {
            if (this.errors.tryAddThrowableOrReport(e)) {
                if (!this.veryEnd) {
                    this.upstream.cancel();
                    this.done = true;
                }
                this.active = false;
                this.drain();
            }
        }
        
        @Override
        public void request(final long n) {
            this.inner.request(n);
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.inner.cancel();
                this.upstream.cancel();
                this.errors.tryTerminateAndReport();
            }
        }
        
        @Override
        void drain() {
            if (this.getAndIncrement() == 0) {
                while (!this.cancelled) {
                    if (!this.active) {
                        final boolean d = this.done;
                        if (d && !this.veryEnd) {
                            final Throwable ex = this.errors.get();
                            if (ex != null) {
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                        }
                        T v;
                        try {
                            v = this.queue.poll();
                        }
                        catch (final Throwable e) {
                            Exceptions.throwIfFatal(e);
                            this.upstream.cancel();
                            this.errors.tryAddThrowableOrReport(e);
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                        final boolean empty = v == null;
                        if (d && empty) {
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                        if (!empty) {
                            Publisher<? extends R> p;
                            try {
                                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(v), "The mapper returned a null Publisher");
                            }
                            catch (final Throwable e2) {
                                Exceptions.throwIfFatal(e2);
                                this.upstream.cancel();
                                this.errors.tryAddThrowableOrReport(e2);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                            if (this.sourceMode != 1) {
                                final int c = this.consumed + 1;
                                if (c == this.limit) {
                                    this.consumed = 0;
                                    this.upstream.request(c);
                                }
                                else {
                                    this.consumed = c;
                                }
                            }
                            if (p instanceof Supplier) {
                                final Supplier<R> supplier = (Supplier)p;
                                R vr;
                                try {
                                    vr = supplier.get();
                                }
                                catch (final Throwable e3) {
                                    Exceptions.throwIfFatal(e3);
                                    this.errors.tryAddThrowableOrReport(e3);
                                    if (!this.veryEnd) {
                                        this.upstream.cancel();
                                        this.errors.tryTerminateConsumer(this.downstream);
                                        return;
                                    }
                                    vr = null;
                                }
                                if (vr == null) {
                                    continue;
                                }
                                if (this.inner.isUnbounded()) {
                                    this.downstream.onNext(vr);
                                    continue;
                                }
                                this.active = true;
                                this.inner.setSubscription(new SimpleScalarSubscription<Object>(vr, this.inner));
                            }
                            else {
                                this.active = true;
                                p.subscribe(this.inner);
                            }
                        }
                    }
                    if (this.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }
    
    static final class ConcatMapInner<R> extends SubscriptionArbiter implements FlowableSubscriber<R>
    {
        private static final long serialVersionUID = 897683679971470653L;
        final ConcatMapSupport<R> parent;
        long produced;
        
        ConcatMapInner(final ConcatMapSupport<R> parent) {
            super(false);
            this.parent = parent;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.setSubscription(s);
        }
        
        @Override
        public void onNext(final R t) {
            ++this.produced;
            this.parent.innerNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            final long p = this.produced;
            if (p != 0L) {
                this.produced = 0L;
                this.produced(p);
            }
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            final long p = this.produced;
            if (p != 0L) {
                this.produced = 0L;
                this.produced(p);
            }
            this.parent.innerComplete();
        }
    }
    
    interface ConcatMapSupport<T>
    {
        void innerNext(final T value);
        
        void innerComplete();
        
        void innerError(final Throwable e);
    }
}
