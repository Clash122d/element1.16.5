// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class FlowableThrottleFirstTimed<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long timeout;
    final TimeUnit unit;
    final Scheduler scheduler;
    final Consumer<? super T> onDropped;
    
    public FlowableThrottleFirstTimed(final Flowable<T> source, final long timeout, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
        super(source);
        this.timeout = timeout;
        this.unit = unit;
        this.scheduler = scheduler;
        this.onDropped = onDropped;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new DebounceTimedSubscriber<Object>(new SerializedSubscriber<Object>((Subscriber<? super T>)s), this.timeout, this.unit, this.scheduler.createWorker(), (Consumer<? super T>)this.onDropped));
    }
    
    static final class DebounceTimedSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = -9102637559663639004L;
        final Subscriber<? super T> downstream;
        final long timeout;
        final TimeUnit unit;
        final Scheduler.Worker worker;
        final Consumer<? super T> onDropped;
        Subscription upstream;
        final SequentialDisposable timer;
        volatile boolean gate;
        boolean done;
        
        DebounceTimedSubscriber(final Subscriber<? super T> actual, final long timeout, final TimeUnit unit, final Scheduler.Worker worker, final Consumer<? super T> onDropped) {
            this.timer = new SequentialDisposable();
            this.downstream = actual;
            this.timeout = timeout;
            this.unit = unit;
            this.worker = worker;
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
            if (this.done) {
                return;
            }
            if (!this.gate) {
                this.gate = true;
                final long r = this.get();
                if (r == 0L) {
                    this.upstream.cancel();
                    this.done = true;
                    this.downstream.onError(MissingBackpressureException.createDefault());
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(t);
                BackpressureHelper.produced(this, 1L);
                final Disposable d = this.timer.get();
                if (d != null) {
                    d.dispose();
                }
                this.timer.replace(this.worker.schedule(this, this.timeout, this.unit));
            }
            else if (this.onDropped != null) {
                try {
                    this.onDropped.accept(t);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.done = true;
                    this.downstream.onError(ex);
                    this.worker.dispose();
                }
            }
        }
        
        @Override
        public void run() {
            this.gate = false;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
            this.worker.dispose();
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
            this.worker.dispose();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this, n);
            }
        }
        
        @Override
        public void cancel() {
            this.upstream.cancel();
            this.worker.dispose();
        }
    }
}
