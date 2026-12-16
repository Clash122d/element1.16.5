// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class FlowableSampleTimed<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long period;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean emitLast;
    final Consumer<? super T> onDropped;
    
    public FlowableSampleTimed(final Flowable<T> source, final long period, final TimeUnit unit, final Scheduler scheduler, final boolean emitLast, final Consumer<? super T> onDropped) {
        super(source);
        this.period = period;
        this.unit = unit;
        this.scheduler = scheduler;
        this.emitLast = emitLast;
        this.onDropped = onDropped;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final SerializedSubscriber<T> serial = new SerializedSubscriber<T>(s);
        if (this.emitLast) {
            this.source.subscribe(new SampleTimedEmitLast<Object>((Subscriber<? super T>)serial, this.period, this.unit, this.scheduler, (Consumer<? super T>)this.onDropped));
        }
        else {
            this.source.subscribe(new SampleTimedNoLast<Object>((Subscriber<? super T>)serial, this.period, this.unit, this.scheduler, (Consumer<? super T>)this.onDropped));
        }
    }
    
    abstract static class SampleTimedSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription, Runnable
    {
        private static final long serialVersionUID = -3517602651313910099L;
        final Subscriber<? super T> downstream;
        final long period;
        final TimeUnit unit;
        final Scheduler scheduler;
        final Consumer<? super T> onDropped;
        final AtomicLong requested;
        final SequentialDisposable timer;
        Subscription upstream;
        
        SampleTimedSubscriber(final Subscriber<? super T> actual, final long period, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
            this.requested = new AtomicLong();
            this.timer = new SequentialDisposable();
            this.downstream = actual;
            this.period = period;
            this.unit = unit;
            this.scheduler = scheduler;
            this.onDropped = onDropped;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                this.timer.replace(this.scheduler.schedulePeriodicallyDirect(this, this.period, this.period, this.unit));
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final T oldValue = this.getAndSet(t);
            if (oldValue != null && this.onDropped != null) {
                try {
                    this.onDropped.accept(oldValue);
                }
                catch (final Throwable throwable) {
                    Exceptions.throwIfFatal(throwable);
                    this.cancelTimer();
                    this.upstream.cancel();
                    this.downstream.onError(throwable);
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.cancelTimer();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.cancelTimer();
            this.complete();
        }
        
        void cancelTimer() {
            DisposableHelper.dispose(this.timer);
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
            }
        }
        
        @Override
        public void cancel() {
            this.cancelTimer();
            this.upstream.cancel();
        }
        
        void emit() {
            final T value = this.getAndSet(null);
            if (value != null) {
                final long r = this.requested.get();
                if (r != 0L) {
                    this.downstream.onNext(value);
                    BackpressureHelper.produced(this.requested, 1L);
                }
                else {
                    this.cancel();
                    this.downstream.onError(MissingBackpressureException.createDefault());
                }
            }
        }
        
        abstract void complete();
    }
    
    static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T>
    {
        private static final long serialVersionUID = -7139995637533111443L;
        
        SampleTimedNoLast(final Subscriber<? super T> actual, final long period, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
            super(actual, period, unit, scheduler, onDropped);
        }
        
        @Override
        void complete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void run() {
            this.emit();
        }
    }
    
    static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T>
    {
        private static final long serialVersionUID = -7139995637533111443L;
        final AtomicInteger wip;
        
        SampleTimedEmitLast(final Subscriber<? super T> actual, final long period, final TimeUnit unit, final Scheduler scheduler, final Consumer<? super T> onDropped) {
            super(actual, period, unit, scheduler, onDropped);
            this.wip = new AtomicInteger(1);
        }
        
        @Override
        void complete() {
            this.emit();
            if (this.wip.decrementAndGet() == 0) {
                this.downstream.onComplete();
            }
        }
        
        @Override
        public void run() {
            if (this.wip.incrementAndGet() == 2) {
                this.emit();
                if (this.wip.decrementAndGet() == 0) {
                    this.downstream.onComplete();
                }
            }
        }
    }
}
