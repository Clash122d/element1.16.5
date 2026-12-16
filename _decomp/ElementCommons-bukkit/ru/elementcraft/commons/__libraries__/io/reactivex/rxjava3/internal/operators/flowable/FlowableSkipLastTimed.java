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

public final class FlowableSkipLastTimed<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long time;
    final TimeUnit unit;
    final Scheduler scheduler;
    final int bufferSize;
    final boolean delayError;
    
    public FlowableSkipLastTimed(final Flowable<T> source, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
        super(source);
        this.time = time;
        this.unit = unit;
        this.scheduler = scheduler;
        this.bufferSize = bufferSize;
        this.delayError = delayError;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new SkipLastTimedSubscriber<Object>((Subscriber<? super T>)s, this.time, this.unit, this.scheduler, this.bufferSize, this.delayError));
    }
    
    static final class SkipLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = -5677354903406201275L;
        final Subscriber<? super T> downstream;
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
        
        SkipLastTimedSubscriber(final Subscriber<? super T> actual, final long time, final TimeUnit unit, final Scheduler scheduler, final int bufferSize, final boolean delayError) {
            this.requested = new AtomicLong();
            this.downstream = actual;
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
            final long now = this.scheduler.now(this.unit);
            this.queue.offer(now, t);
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
            final TimeUnit unit = this.unit;
            final Scheduler scheduler = this.scheduler;
            final long time = this.time;
            while (true) {
                long r;
                long e;
                for (r = this.requested.get(), e = 0L; e != r; ++e) {
                    final boolean d = this.done;
                    final Long ts = q.peek();
                    boolean empty = ts == null;
                    final long now = scheduler.now(unit);
                    if (!empty && ts > now - time) {
                        empty = true;
                    }
                    if (this.checkTerminated(d, empty, a, delayError)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    q.poll();
                    final T v = (T)q.poll();
                    a.onNext(v);
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this.requested, e);
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<? super T> a, final boolean delayError) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            }
            if (d) {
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
            }
            return false;
        }
    }
}
