// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.DisposableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.FlowableProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableWindowBoundary<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>>
{
    final Publisher<B> other;
    final int capacityHint;
    
    public FlowableWindowBoundary(final Flowable<T> source, final Publisher<B> other, final int capacityHint) {
        super(source);
        this.other = other;
        this.capacityHint = capacityHint;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super Flowable<T>> subscriber) {
        final WindowBoundaryMainSubscriber<T, B> parent = new WindowBoundaryMainSubscriber<T, B>(subscriber, this.capacityHint);
        subscriber.onSubscribe(parent);
        parent.innerNext();
        this.other.subscribe((Subscriber<? super B>)parent.boundarySubscriber);
        this.source.subscribe(parent);
    }
    
    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = 2233020065421370272L;
        final Subscriber<? super Flowable<T>> downstream;
        final int capacityHint;
        final WindowBoundaryInnerSubscriber<T, B> boundarySubscriber;
        final AtomicReference<Subscription> upstream;
        final AtomicInteger windows;
        final MpscLinkedQueue<Object> queue;
        final AtomicThrowable errors;
        final AtomicBoolean stopWindows;
        final AtomicLong requested;
        static final Object NEXT_WINDOW;
        volatile boolean done;
        UnicastProcessor<T> window;
        long emitted;
        
        WindowBoundaryMainSubscriber(final Subscriber<? super Flowable<T>> downstream, final int capacityHint) {
            this.downstream = downstream;
            this.capacityHint = capacityHint;
            this.boundarySubscriber = new WindowBoundaryInnerSubscriber<T, B>(this);
            this.upstream = new AtomicReference<Subscription>();
            this.windows = new AtomicInteger(1);
            this.queue = new MpscLinkedQueue<Object>();
            this.errors = new AtomicThrowable();
            this.stopWindows = new AtomicBoolean();
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.setOnce(this.upstream, s, Long.MAX_VALUE);
        }
        
        @Override
        public void onNext(final T t) {
            this.queue.offer(t);
            this.drain();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.boundarySubscriber.dispose();
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.done = true;
                this.drain();
            }
        }
        
        @Override
        public void onComplete() {
            this.boundarySubscriber.dispose();
            this.done = true;
            this.drain();
        }
        
        @Override
        public void cancel() {
            if (this.stopWindows.compareAndSet(false, true)) {
                this.boundarySubscriber.dispose();
                if (this.windows.decrementAndGet() == 0) {
                    SubscriptionHelper.cancel(this.upstream);
                }
            }
        }
        
        @Override
        public void request(final long n) {
            BackpressureHelper.add(this.requested, n);
        }
        
        @Override
        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                SubscriptionHelper.cancel(this.upstream);
            }
        }
        
        void innerNext() {
            this.queue.offer(WindowBoundaryMainSubscriber.NEXT_WINDOW);
            this.drain();
        }
        
        void innerError(final Throwable e) {
            SubscriptionHelper.cancel(this.upstream);
            if (this.errors.tryAddThrowableOrReport(e)) {
                this.done = true;
                this.drain();
            }
        }
        
        void innerComplete() {
            SubscriptionHelper.cancel(this.upstream);
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super Flowable<T>> downstream = this.downstream;
            final MpscLinkedQueue<Object> queue = this.queue;
            final AtomicThrowable errors = this.errors;
            long emitted = this.emitted;
            while (this.windows.get() != 0) {
                UnicastProcessor<T> w = this.window;
                final boolean d = this.done;
                if (d && errors.get() != null) {
                    queue.clear();
                    final Throwable ex = errors.terminate();
                    if (w != null) {
                        this.window = null;
                        w.onError(ex);
                    }
                    downstream.onError(ex);
                    return;
                }
                final Object v = queue.poll();
                final boolean empty = v == null;
                if (d && empty) {
                    final Throwable ex2 = errors.terminate();
                    if (ex2 == null) {
                        if (w != null) {
                            this.window = null;
                            w.onComplete();
                        }
                        downstream.onComplete();
                    }
                    else {
                        if (w != null) {
                            this.window = null;
                            w.onError(ex2);
                        }
                        downstream.onError(ex2);
                    }
                    return;
                }
                if (empty) {
                    this.emitted = emitted;
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else if (v != WindowBoundaryMainSubscriber.NEXT_WINDOW) {
                    w.onNext((T)v);
                }
                else {
                    if (w != null) {
                        this.window = null;
                        w.onComplete();
                    }
                    if (this.stopWindows.get()) {
                        continue;
                    }
                    w = UnicastProcessor.create(this.capacityHint, this);
                    this.window = w;
                    this.windows.getAndIncrement();
                    if (emitted != this.requested.get()) {
                        ++emitted;
                        final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(w);
                        downstream.onNext(intercept);
                        if (!intercept.tryAbandon()) {
                            continue;
                        }
                        w.onComplete();
                    }
                    else {
                        SubscriptionHelper.cancel(this.upstream);
                        this.boundarySubscriber.dispose();
                        errors.tryAddThrowableOrReport(MissingBackpressureException.createDefault());
                        this.done = true;
                    }
                }
            }
            queue.clear();
            this.window = null;
        }
        
        static {
            NEXT_WINDOW = new Object();
        }
    }
    
    static final class WindowBoundaryInnerSubscriber<T, B> extends DisposableSubscriber<B>
    {
        final WindowBoundaryMainSubscriber<T, B> parent;
        boolean done;
        
        WindowBoundaryInnerSubscriber(final WindowBoundaryMainSubscriber<T, B> parent) {
            this.parent = parent;
        }
        
        @Override
        public void onNext(final B t) {
            if (this.done) {
                return;
            }
            this.parent.innerNext();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.parent.innerError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.innerComplete();
        }
    }
}
