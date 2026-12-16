// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.TimeoutException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class FlowableTimeoutTimed<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final Publisher<? extends T> other;
    
    public FlowableTimeoutTimed(final Flowable<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final Publisher<? extends T> other) {
        super(source);
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        if (this.other == null) {
            final TimeoutSubscriber<T> parent = new TimeoutSubscriber<T>(s, this.timeout, this.unit, this.scheduler.createWorker());
            s.onSubscribe(parent);
            parent.startTimeout(0L);
            this.source.subscribe((FlowableSubscriber<? super T>)parent);
        }
        else {
            final TimeoutFallbackSubscriber<T> parent2 = new TimeoutFallbackSubscriber<T>(s, this.timeout, this.unit, this.scheduler.createWorker(), this.other);
            s.onSubscribe(parent2);
            parent2.startTimeout(0L);
            this.source.subscribe((FlowableSubscriber<? super T>)parent2);
        }
    }
    
    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSupport
    {
        private static final long serialVersionUID = 3764492702657003550L;
        final Subscriber<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final SequentialDisposable task;
        final AtomicReference<Subscription> upstream;
        final AtomicLong requested;
        
        TimeoutSubscriber(final Subscriber<? super T> actual, final long timeout, final TimeUnit unit, final Scheduler.Worker worker) {
            this.downstream = actual;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference<Subscription>();
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, s);
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.get();
            if (idx == Long.MAX_VALUE || !this.compareAndSet(idx, idx + 1L)) {
                return;
            }
            this.task.get().dispose();
            this.downstream.onNext(t);
            this.startTimeout(idx + 1L);
        }
        
        void startTimeout(final long nextIndex) {
            this.task.replace(this.worker.schedule(new TimeoutTask(nextIndex, this), this.timeout, this.unit));
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
                this.worker.dispose();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.compareAndSet(idx, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.downstream.onError(new TimeoutException(ExceptionHelper.timeoutMessage(this.timeout, this.unit)));
                this.worker.dispose();
            }
        }
        
        @Override
        public void request(final long n) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, n);
        }
        
        @Override
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }
    }
    
    static final class TimeoutTask implements Runnable
    {
        final TimeoutSupport parent;
        final long idx;
        
        TimeoutTask(final long idx, final TimeoutSupport parent) {
            this.idx = idx;
            this.parent = parent;
        }
        
        @Override
        public void run() {
            this.parent.onTimeout(this.idx);
        }
    }
    
    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSupport
    {
        private static final long serialVersionUID = 3764492702657003550L;
        final Subscriber<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final SequentialDisposable task;
        final AtomicReference<Subscription> upstream;
        final AtomicLong index;
        long consumed;
        Publisher<? extends T> fallback;
        
        TimeoutFallbackSubscriber(final Subscriber<? super T> actual, final long timeout, final TimeUnit unit, final Scheduler.Worker worker, final Publisher<? extends T> fallback) {
            super(true);
            this.downstream = actual;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
            this.fallback = fallback;
            this.task = new SequentialDisposable();
            this.upstream = new AtomicReference<Subscription>();
            this.index = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.setOnce(this.upstream, s)) {
                this.setSubscription(s);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final long idx = this.index.get();
            if (idx == Long.MAX_VALUE || !this.index.compareAndSet(idx, idx + 1L)) {
                return;
            }
            this.task.get().dispose();
            ++this.consumed;
            this.downstream.onNext(t);
            this.startTimeout(idx + 1L);
        }
        
        void startTimeout(final long nextIndex) {
            this.task.replace(this.worker.schedule(new TimeoutTask(nextIndex, this), this.timeout, this.unit));
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onError(t);
                this.worker.dispose();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.downstream.onComplete();
                this.worker.dispose();
            }
        }
        
        @Override
        public void onTimeout(final long idx) {
            if (this.index.compareAndSet(idx, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                final long c = this.consumed;
                if (c != 0L) {
                    this.produced(c);
                }
                final Publisher<? extends T> f = this.fallback;
                this.fallback = null;
                f.subscribe(new FallbackSubscriber<Object>(this.downstream, this));
                this.worker.dispose();
            }
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.worker.dispose();
        }
    }
    
    static final class FallbackSubscriber<T> implements FlowableSubscriber<T>
    {
        final Subscriber<? super T> downstream;
        final SubscriptionArbiter arbiter;
        
        FallbackSubscriber(final Subscriber<? super T> actual, final SubscriptionArbiter arbiter) {
            this.downstream = actual;
            this.arbiter = arbiter;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.arbiter.setSubscription(s);
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
    
    interface TimeoutSupport
    {
        void onTimeout(final long idx);
    }
}
