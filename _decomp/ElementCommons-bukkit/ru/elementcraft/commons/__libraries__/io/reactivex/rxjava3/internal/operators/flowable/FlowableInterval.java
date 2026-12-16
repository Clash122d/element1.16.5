// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.TrampolineScheduler;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableInterval extends Flowable<Long>
{
    final Scheduler scheduler;
    final long initialDelay;
    final long period;
    final TimeUnit unit;
    
    public FlowableInterval(final long initialDelay, final long period, final TimeUnit unit, final Scheduler scheduler) {
        this.initialDelay = initialDelay;
        this.period = period;
        this.unit = unit;
        this.scheduler = scheduler;
    }
    
    public void subscribeActual(final Subscriber<? super Long> s) {
        final IntervalSubscriber is = new IntervalSubscriber(s);
        s.onSubscribe(is);
        final Scheduler sch = this.scheduler;
        if (sch instanceof TrampolineScheduler) {
            final Scheduler.Worker worker = sch.createWorker();
            is.setResource(worker);
            worker.schedulePeriodically(is, this.initialDelay, this.period, this.unit);
        }
        else {
            final Disposable d = sch.schedulePeriodicallyDirect(is, this.initialDelay, this.period, this.unit);
            is.setResource(d);
        }
    }
    
    static final class IntervalSubscriber extends AtomicLong implements Subscription, Runnable
    {
        private static final long serialVersionUID = -2809475196591179431L;
        final Subscriber<? super Long> downstream;
        long count;
        final AtomicReference<Disposable> resource;
        
        IntervalSubscriber(final Subscriber<? super Long> downstream) {
            this.resource = new AtomicReference<Disposable>();
            this.downstream = downstream;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this, n);
            }
        }
        
        @Override
        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }
        
        @Override
        public void run() {
            if (this.resource.get() != DisposableHelper.DISPOSED) {
                final long r = this.get();
                if (r != 0L) {
                    this.downstream.onNext(this.count++);
                    BackpressureHelper.produced(this, 1L);
                }
                else {
                    this.downstream.onError(new MissingBackpressureException("Could not emit value " + this.count + " due to lack of requests"));
                    DisposableHelper.dispose(this.resource);
                }
            }
        }
        
        public void setResource(final Disposable d) {
            DisposableHelper.setOnce(this.resource, d);
        }
    }
}
