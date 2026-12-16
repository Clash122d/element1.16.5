// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class FlowableTakeLastTimed<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long count;
    final long time;
    final TimeUnit unit;
    final Scheduler scheduler;
    final int bufferSize;
    final boolean delayError;
    
    public FlowableTakeLastTimed(final Flowable<T> source, final long count, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
        super(source);
        this.count = count;
        this.time = time;
        this.unit = unit;
        this.scheduler = scheduler;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new TakeLastTimedSubscriber<Object>((Subscriber<? super T>)s, this.count, this.time, this.unit, this.scheduler, this.bufferSize, this.delayError));
    }
    
    static final class TakeLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -5677354903406201275L;
        final Subscriber<? super T> downstream;
        final long count;
        final long time;
        final TimeUnit unit;
        final Scheduler scheduler;
        final SpscLinkedArrayQueue<Object> queue;
        final boolean delayError;
        Subscription upstream;
        final AtomicLong requested;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        
        TakeLastTimedSubscriber(final Subscriber<? super T> actual, final long count, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
            this.requested = new AtomicLong();
            this.downstream = actual;
            this.count = count;
            this.time = time;
            this.unit = unit;
            this.scheduler = scheduler;
            this.queue = new SpscLinkedArrayQueue<Object>(bufferSize);
            this.delayError = delayError;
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
            final SpscLinkedArrayQueue<Object> q = this.queue;
            final long now = this.scheduler.now(this.unit);
            q.offer(now, t);
            this.trim(now, q);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.delayError) {
                this.trim(this.scheduler.now(this.unit), this.queue);
            }
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.trim(this.scheduler.now(this.unit), this.queue);
            this.done = true;
            this.drain();
        }
        
        void trim(final long now, final SpscLinkedArrayQueue<Object> q) {
            final long time = this.time;
            final long c = this.count;
            final boolean unbounded = c == Long.MAX_VALUE;
            while (!q.isEmpty()) {
                final long ts = q.peek();
                if (ts >= now - time && (unbounded || q.size() >> 1 <= c)) {
                    break;
                }
                q.poll();
                q.poll();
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
                this.upstream.cancel();
                if (this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final SpscLinkedArrayQueue<Object> q = this.queue;
            final boolean delayError = this.delayError;
            do {
                if (this.done) {
                    boolean empty = q.isEmpty();
                    if (this.checkTerminated(empty, a, delayError)) {
                        return;
                    }
                    final long r = this.requested.get();
                    long e = 0L;
                    while (true) {
                        final Object ts = q.peek();
                        empty = (ts == null);
                        if (this.checkTerminated(empty, a, delayError)) {
                            return;
                        }
                        if (r == e) {
                            if (e != 0L) {
                                BackpressureHelper.produced(this.requested, e);
                                break;
                            }
                            break;
                        }
                        else {
                            q.poll();
                            final T o = (T)q.poll();
                            a.onNext(o);
                            ++e;
                        }
                    }
                }
                missed = this.addAndGet(-missed);
            } while (missed != 0);
        }
        
        boolean checkTerminated(final boolean empty, final Subscriber<? super T> a, final boolean delayError) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (delayError) {
                if (empty) {
                    final Throwable e = this.error;
                    if (e != null) {
                        a.onError(e);
                    }
                    else {
                        a.onComplete();
                    }
                    return true;
                }
            }
            else {
                final Throwable e = this.error;
                if (e != null) {
                    this.queue.clear();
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
    }
}
