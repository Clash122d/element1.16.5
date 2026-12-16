// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.SchedulerMultiWorkerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelRunOn<T> extends ParallelFlowable<T>
{
    final ParallelFlowable<? extends T> source;
    final Scheduler scheduler;
    final int prefetch;
    
    public ParallelRunOn(final ParallelFlowable<? extends T> parent, final Scheduler scheduler, final int prefetch) {
        this.source = parent;
        this.scheduler = scheduler;
        this.prefetch = prefetch;
    }
    
    @Override
    public void subscribe(Subscriber<? super T>[] subscribers) {
        subscribers = RxJavaPlugins.onSubscribe((ParallelFlowable<Object>)this, (Subscriber<? super Object>[])subscribers);
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final Subscriber<T>[] parents = new Subscriber[n];
        if (this.scheduler instanceof SchedulerMultiWorkerSupport) {
            final SchedulerMultiWorkerSupport multiworker = (SchedulerMultiWorkerSupport)this.scheduler;
            multiworker.createWorkers(n, new MultiWorkerCallback(subscribers, parents));
        }
        else {
            for (int i = 0; i < n; ++i) {
                this.createSubscriber(i, subscribers, parents, this.scheduler.createWorker());
            }
        }
        this.source.subscribe(parents);
    }
    
    void createSubscriber(final int i, final Subscriber<? super T>[] subscribers, final Subscriber<T>[] parents, final Scheduler.Worker worker) {
        final Subscriber<? super T> a = subscribers[i];
        final SpscArrayQueue<T> q = new SpscArrayQueue<T>(this.prefetch);
        if (a instanceof ConditionalSubscriber) {
            parents[i] = new RunOnConditionalSubscriber<T>((ConditionalSubscriber)a, this.prefetch, q, worker);
        }
        else {
            parents[i] = new RunOnSubscriber<T>(a, this.prefetch, q, worker);
        }
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    final class MultiWorkerCallback implements SchedulerMultiWorkerSupport.WorkerCallback
    {
        final Subscriber<? super T>[] subscribers;
        final Subscriber<T>[] parents;
        
        MultiWorkerCallback(final Subscriber<? super T>[] subscribers, final Subscriber<T>[] parents) {
            this.subscribers = subscribers;
            this.parents = parents;
        }
        
        @Override
        public void onWorker(final int i, final Scheduler.Worker w) {
            ParallelRunOn.this.createSubscriber(i, this.subscribers, this.parents, w);
        }
    }
    
    abstract static class BaseRunOnSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = 9222303586456402150L;
        final int prefetch;
        final int limit;
        final SpscArrayQueue<T> queue;
        final Scheduler.Worker worker;
        Subscription upstream;
        volatile boolean done;
        Throwable error;
        final AtomicLong requested;
        volatile boolean cancelled;
        int consumed;
        
        BaseRunOnSubscriber(final int prefetch, final SpscArrayQueue<T> queue, final Scheduler.Worker worker) {
            this.requested = new AtomicLong();
            this.prefetch = prefetch;
            this.queue = queue;
            this.limit = prefetch - (prefetch >> 2);
            this.worker = worker;
        }
        
        @Override
        public final void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                this.onError(new QueueOverflowException());
                return;
            }
            this.schedule();
        }
        
        @Override
        public final void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.error = t;
            this.done = true;
            this.schedule();
        }
        
        @Override
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.schedule();
        }
        
        @Override
        public final void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.schedule();
            }
        }
        
        @Override
        public final void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                this.worker.dispose();
                if (this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        final void schedule() {
            if (this.getAndIncrement() == 0) {
                this.worker.schedule(this);
            }
        }
    }
    
    static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T>
    {
        private static final long serialVersionUID = 1075119423897941642L;
        final Subscriber<? super T> downstream;
        
        RunOnSubscriber(final Subscriber<? super T> actual, final int prefetch, final SpscArrayQueue<T> queue, final Scheduler.Worker worker) {
            super(prefetch, queue, worker);
            this.downstream = actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(this.prefetch);
            }
        }
        
        @Override
        public void run() {
            int missed = 1;
            int c = this.consumed;
            final SpscArrayQueue<T> q = this.queue;
            final Subscriber<? super T> a = this.downstream;
            final int lim = this.limit;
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
                            this.worker.dispose();
                            return;
                        }
                    }
                    final T v = q.poll();
                    final boolean empty = v == null;
                    if (d && empty) {
                        a.onComplete();
                        this.worker.dispose();
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                    ++e;
                    final int p = ++c;
                    if (p != lim) {
                        continue;
                    }
                    c = 0;
                    this.upstream.request(p);
                }
                if (e == r) {
                    if (this.cancelled) {
                        q.clear();
                        return;
                    }
                    if (this.done) {
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            q.clear();
                            a.onError(ex2);
                            this.worker.dispose();
                            return;
                        }
                        if (q.isEmpty()) {
                            a.onComplete();
                            this.worker.dispose();
                            return;
                        }
                    }
                }
                if (e != 0L && r != Long.MAX_VALUE) {
                    this.requested.addAndGet(-e);
                }
                final int w = this.get();
                if (w == missed) {
                    this.consumed = c;
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
    }
    
    static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T>
    {
        private static final long serialVersionUID = 1075119423897941642L;
        final ConditionalSubscriber<? super T> downstream;
        
        RunOnConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final int prefetch, final SpscArrayQueue<T> queue, final Scheduler.Worker worker) {
            super(prefetch, queue, worker);
            this.downstream = actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(this.prefetch);
            }
        }
        
        @Override
        public void run() {
            int missed = 1;
            int c = this.consumed;
            final SpscArrayQueue<T> q = this.queue;
            final ConditionalSubscriber<? super T> a = this.downstream;
            final int lim = this.limit;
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
                            this.worker.dispose();
                            return;
                        }
                    }
                    final T v = q.poll();
                    final boolean empty = v == null;
                    if (d && empty) {
                        a.onComplete();
                        this.worker.dispose();
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    if (a.tryOnNext(v)) {
                        ++e;
                    }
                    final int p = ++c;
                    if (p != lim) {
                        continue;
                    }
                    c = 0;
                    this.upstream.request(p);
                }
                if (e == r) {
                    if (this.cancelled) {
                        q.clear();
                        return;
                    }
                    if (this.done) {
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            q.clear();
                            a.onError(ex2);
                            this.worker.dispose();
                            return;
                        }
                        if (q.isEmpty()) {
                            a.onComplete();
                            this.worker.dispose();
                            return;
                        }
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
