// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Processor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.FlowableProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableWindow<T> extends AbstractFlowableWithUpstream<T, Flowable<T>>
{
    final long size;
    final long skip;
    final int bufferSize;
    
    public FlowableWindow(final Flowable<T> source, final long size, final long skip, final int bufferSize) {
        super(source);
        this.size = size;
        this.skip = skip;
        this.bufferSize = bufferSize;
    }
    
    public void subscribeActual(final Subscriber<? super Flowable<T>> s) {
        if (this.skip == this.size) {
            this.source.subscribe(new WindowExactSubscriber<Object>((Subscriber<? super Flowable<? super T>>)s, this.size, this.bufferSize));
        }
        else if (this.skip > this.size) {
            this.source.subscribe(new WindowSkipSubscriber<Object>((Subscriber<? super Flowable<? super T>>)s, this.size, this.skip, this.bufferSize));
        }
        else {
            this.source.subscribe(new WindowOverlapSubscriber<Object>((Subscriber<? super Flowable<? super T>>)s, this.size, this.skip, this.bufferSize));
        }
    }
    
    static final class WindowExactSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = -2365647875069161133L;
        final Subscriber<? super Flowable<T>> downstream;
        final long size;
        final AtomicBoolean once;
        final int bufferSize;
        long index;
        Subscription upstream;
        UnicastProcessor<T> window;
        
        WindowExactSubscriber(final Subscriber<? super Flowable<T>> actual, final long size, final int bufferSize) {
            super(1);
            this.downstream = actual;
            this.size = size;
            this.once = new AtomicBoolean();
            this.bufferSize = bufferSize;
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
            long i = this.index;
            UnicastProcessor<T> w = this.window;
            FlowableWindowSubscribeIntercept<T> intercept = null;
            if (i == 0L) {
                this.getAndIncrement();
                w = UnicastProcessor.create(this.bufferSize, this);
                this.window = w;
                intercept = new FlowableWindowSubscribeIntercept<T>(w);
                this.downstream.onNext(intercept);
            }
            ++i;
            w.onNext(t);
            if (i == this.size) {
                this.index = 0L;
                this.window = null;
                w.onComplete();
            }
            else {
                this.index = i;
            }
            if (intercept != null && intercept.tryAbandon()) {
                intercept.window.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final Processor<T, T> w = this.window;
            if (w != null) {
                this.window = null;
                w.onError(t);
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final Processor<T, T> w = this.window;
            if (w != null) {
                this.window = null;
                w.onComplete();
            }
            this.downstream.onComplete();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                final long u = BackpressureHelper.multiplyCap(this.size, n);
                this.upstream.request(u);
            }
        }
        
        @Override
        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                this.run();
            }
        }
        
        @Override
        public void run() {
            if (this.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }
    
    static final class WindowSkipSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = -8792836352386833856L;
        final Subscriber<? super Flowable<T>> downstream;
        final long size;
        final long skip;
        final AtomicBoolean once;
        final AtomicBoolean firstRequest;
        final int bufferSize;
        long index;
        Subscription upstream;
        UnicastProcessor<T> window;
        
        WindowSkipSubscriber(final Subscriber<? super Flowable<T>> actual, final long size, final long skip, final int bufferSize) {
            super(1);
            this.downstream = actual;
            this.size = size;
            this.skip = skip;
            this.once = new AtomicBoolean();
            this.firstRequest = new AtomicBoolean();
            this.bufferSize = bufferSize;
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
            long i = this.index;
            FlowableWindowSubscribeIntercept<T> intercept = null;
            UnicastProcessor<T> w = this.window;
            if (i == 0L) {
                this.getAndIncrement();
                w = UnicastProcessor.create(this.bufferSize, this);
                this.window = w;
                intercept = new FlowableWindowSubscribeIntercept<T>(w);
                this.downstream.onNext(intercept);
            }
            ++i;
            if (w != null) {
                w.onNext(t);
            }
            if (i == this.size) {
                this.window = null;
                w.onComplete();
            }
            if (i == this.skip) {
                this.index = 0L;
            }
            else {
                this.index = i;
            }
            if (intercept != null && intercept.tryAbandon()) {
                intercept.window.onComplete();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final Processor<T, T> w = this.window;
            if (w != null) {
                this.window = null;
                w.onError(t);
            }
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final Processor<T, T> w = this.window;
            if (w != null) {
                this.window = null;
                w.onComplete();
            }
            this.downstream.onComplete();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                if (!this.firstRequest.get() && this.firstRequest.compareAndSet(false, true)) {
                    final long u = BackpressureHelper.multiplyCap(this.size, n);
                    final long v = BackpressureHelper.multiplyCap(this.skip - this.size, n - 1L);
                    final long w = BackpressureHelper.addCap(u, v);
                    this.upstream.request(w);
                }
                else {
                    final long u = BackpressureHelper.multiplyCap(this.skip, n);
                    this.upstream.request(u);
                }
            }
        }
        
        @Override
        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                this.run();
            }
        }
        
        @Override
        public void run() {
            if (this.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }
    
    static final class WindowOverlapSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = 2428527070996323976L;
        final Subscriber<? super Flowable<T>> downstream;
        final SpscLinkedArrayQueue<UnicastProcessor<T>> queue;
        final long size;
        final long skip;
        final ArrayDeque<UnicastProcessor<T>> windows;
        final AtomicBoolean once;
        final AtomicBoolean firstRequest;
        final AtomicLong requested;
        final AtomicInteger wip;
        final int bufferSize;
        long index;
        long produced;
        Subscription upstream;
        volatile boolean done;
        Throwable error;
        volatile boolean cancelled;
        
        WindowOverlapSubscriber(final Subscriber<? super Flowable<T>> actual, final long size, final long skip, final int bufferSize) {
            super(1);
            this.downstream = actual;
            this.size = size;
            this.skip = skip;
            this.queue = new SpscLinkedArrayQueue<UnicastProcessor<T>>(bufferSize);
            this.windows = new ArrayDeque<UnicastProcessor<T>>();
            this.once = new AtomicBoolean();
            this.firstRequest = new AtomicBoolean();
            this.requested = new AtomicLong();
            this.wip = new AtomicInteger();
            this.bufferSize = bufferSize;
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
            long i = this.index;
            UnicastProcessor<T> newWindow = null;
            if (i == 0L && !this.cancelled) {
                this.getAndIncrement();
                newWindow = UnicastProcessor.create(this.bufferSize, this);
                this.windows.offer(newWindow);
            }
            ++i;
            for (final Processor<T, T> w : this.windows) {
                w.onNext(t);
            }
            if (newWindow != null) {
                this.queue.offer(newWindow);
                this.drain();
            }
            final long p = this.produced + 1L;
            if (p == this.size) {
                this.produced = p - this.skip;
                final Processor<T, T> w2 = this.windows.poll();
                if (w2 != null) {
                    w2.onComplete();
                }
            }
            else {
                this.produced = p;
            }
            if (i == this.skip) {
                this.index = 0L;
            }
            else {
                this.index = i;
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            for (final Processor<T, T> w : this.windows) {
                w.onError(t);
            }
            this.windows.clear();
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            for (final Processor<T, T> w : this.windows) {
                w.onComplete();
            }
            this.windows.clear();
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            final Subscriber<? super Flowable<T>> a = this.downstream;
            final SpscLinkedArrayQueue<UnicastProcessor<T>> q = this.queue;
            int missed = 1;
        Label_0023:
            while (true) {
                if (this.cancelled) {
                    UnicastProcessor<T> up = null;
                    while ((up = q.poll()) != null) {
                        up.onComplete();
                    }
                }
                else {
                    long r;
                    long e;
                    for (r = this.requested.get(), e = 0L; e != r; ++e) {
                        final boolean d = this.done;
                        final UnicastProcessor<T> t = q.poll();
                        final boolean empty = t == null;
                        if (this.cancelled) {
                            continue Label_0023;
                        }
                        if (this.checkTerminated(d, empty, a, q)) {
                            return;
                        }
                        if (empty) {
                            break;
                        }
                        final FlowableWindowSubscribeIntercept<T> intercept = new FlowableWindowSubscribeIntercept<T>(t);
                        a.onNext(intercept);
                        if (intercept.tryAbandon()) {
                            t.onComplete();
                        }
                    }
                    if (e == r) {
                        if (this.cancelled) {
                            continue;
                        }
                        if (this.checkTerminated(this.done, q.isEmpty(), a, q)) {
                            return;
                        }
                    }
                    if (e != 0L && r != Long.MAX_VALUE) {
                        this.requested.addAndGet(-e);
                    }
                }
                missed = this.wip.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final SpscLinkedArrayQueue<?> q) {
            if (d) {
                final Throwable e = this.error;
                if (e != null) {
                    q.clear();
                    a.onError(e);
                    return true;
                }
                if (empty) {
                    a.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                if (!this.firstRequest.get() && this.firstRequest.compareAndSet(false, true)) {
                    final long u = BackpressureHelper.multiplyCap(this.skip, n - 1L);
                    final long v = BackpressureHelper.addCap(this.size, u);
                    this.upstream.request(v);
                }
                else {
                    final long u = BackpressureHelper.multiplyCap(this.skip, n);
                    this.upstream.request(u);
                }
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            if (this.once.compareAndSet(false, true)) {
                this.run();
            }
            this.drain();
        }
        
        @Override
        public void run() {
            if (this.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }
}
