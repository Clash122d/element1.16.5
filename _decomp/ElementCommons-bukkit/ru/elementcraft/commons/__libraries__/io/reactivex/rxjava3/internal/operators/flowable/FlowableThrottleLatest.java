// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class FlowableThrottleLatest<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean emitLast;
    final Consumer<? super T> onDropped;
    
    public FlowableThrottleLatest(final Flowable<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final boolean emitLast, final Consumer<? super T> onDropped) {
        super(source);
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.emitLast = emitLast;
        this.onDropped = onDropped;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new ThrottleLatestSubscriber<Object>((Subscriber<? super T>)s, this.timeout, this.unit, this.scheduler.createWorker(), this.emitLast, (Consumer<? super T>)this.onDropped));
    }
    
    static final class ThrottleLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = -8296689127439125014L;
        final Subscriber<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final boolean emitLast;
        final AtomicReference<T> latest;
        final AtomicLong requested;
        final Consumer<? super T> onDropped;
        Subscription upstream;
        volatile boolean done;
        Throwable error;
        volatile boolean cancelled;
        volatile boolean timerFired;
        long emitted;
        boolean timerRunning;
        
        ThrottleLatestSubscriber(final Subscriber<? super T> downstream, final long timeout, final TimeUnit unit, final Scheduler.Worker worker, final boolean emitLast, final Consumer<? super T> onDropped) {
            this.downstream = downstream;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
            this.emitLast = emitLast;
            this.latest = new AtomicReference<T>();
            this.requested = new AtomicLong();
            this.onDropped = onDropped;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final T old = this.latest.getAndSet(t);
            if (this.onDropped != null && old != null) {
                try {
                    this.onDropped.accept(old);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.error = ex;
                    this.done = true;
                }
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
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (this.getAndIncrement() == 0) {
                this.clear();
            }
        }
        
        void clear() {
            if (this.onDropped != null) {
                final T v = this.latest.getAndSet(null);
                if (v != null) {
                    try {
                        this.onDropped.accept(v);
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        RxJavaPlugins.onError(ex);
                    }
                }
            }
            else {
                this.latest.lazySet(null);
            }
        }
        
        @Override
        public void run() {
            this.timerFired = true;
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final AtomicReference<T> latest = this.latest;
            final AtomicLong requested = this.requested;
            final Subscriber<? super T> downstream = this.downstream;
            while (!this.cancelled) {
                final boolean d = this.done;
                Throwable error = this.error;
                if (d && error != null) {
                    if (this.onDropped != null) {
                        final T v = latest.getAndSet(null);
                        if (v != null) {
                            try {
                                this.onDropped.accept(v);
                            }
                            catch (final Throwable ex) {
                                Exceptions.throwIfFatal(ex);
                                error = new CompositeException(new Throwable[] { error, ex });
                            }
                        }
                    }
                    else {
                        latest.lazySet(null);
                    }
                    downstream.onError(error);
                    this.worker.dispose();
                    return;
                }
                T v = latest.get();
                final boolean empty = v == null;
                if (d) {
                    if (!empty) {
                        v = latest.getAndSet(null);
                        if (this.emitLast) {
                            final long e = this.emitted;
                            if (e != requested.get()) {
                                this.emitted = e + 1L;
                                downstream.onNext(v);
                                downstream.onComplete();
                            }
                            else {
                                this.tryDropAndSignalMBE(v);
                            }
                        }
                        else {
                            if (this.onDropped != null) {
                                try {
                                    this.onDropped.accept(v);
                                }
                                catch (final Throwable ex2) {
                                    Exceptions.throwIfFatal(ex2);
                                    downstream.onError(ex2);
                                    this.worker.dispose();
                                    return;
                                }
                            }
                            downstream.onComplete();
                        }
                    }
                    else {
                        downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                if (empty) {
                    if (this.timerFired) {
                        this.timerRunning = false;
                        this.timerFired = false;
                    }
                }
                else if (!this.timerRunning || this.timerFired) {
                    v = latest.getAndSet(null);
                    final long e = this.emitted;
                    if (e != requested.get()) {
                        downstream.onNext(v);
                        this.emitted = e + 1L;
                        this.timerFired = false;
                        this.timerRunning = true;
                        this.worker.schedule(this, this.timeout, this.unit);
                        continue;
                    }
                    this.upstream.cancel();
                    this.tryDropAndSignalMBE(v);
                    this.worker.dispose();
                    return;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
            this.clear();
        }
        
        void tryDropAndSignalMBE(final T valueToDrop) {
            Throwable errorToSignal = MissingBackpressureException.createDefault();
            if (this.onDropped != null) {
                try {
                    this.onDropped.accept(valueToDrop);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    errorToSignal = new CompositeException(new Throwable[] { errorToSignal, ex });
                }
            }
            this.downstream.onError(errorToSignal);
        }
    }
}
