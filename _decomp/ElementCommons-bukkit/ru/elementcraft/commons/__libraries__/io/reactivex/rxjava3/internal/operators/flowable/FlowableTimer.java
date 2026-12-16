// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableTimer extends Flowable<Long>
{
    final Scheduler scheduler;
    final long delay;
    final TimeUnit unit;
    
    public FlowableTimer(final long delay, final TimeUnit unit, final Scheduler scheduler) {
        this.delay = delay;
        this.unit = unit;
        this.scheduler = scheduler;
    }
    
    public void subscribeActual(final Subscriber<? super Long> s) {
        final TimerSubscriber ios = new TimerSubscriber(s);
        s.onSubscribe(ios);
        final Disposable d = this.scheduler.scheduleDirect(ios, this.delay, this.unit);
        ios.setResource(d);
    }
    
    static final class TimerSubscriber extends AtomicReference<Disposable> implements Subscription, Runnable
    {
        private static final long serialVersionUID = -2809475196591179431L;
        final Subscriber<? super Long> downstream;
        volatile boolean requested;
        
        TimerSubscriber(final Subscriber<? super Long> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                this.requested = true;
            }
        }
        
        @Override
        public void cancel() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public void run() {
            if (this.get() != DisposableHelper.DISPOSED) {
                if (this.requested) {
                    this.downstream.onNext(0L);
                    ((AtomicReference<EmptyDisposable>)this).lazySet(EmptyDisposable.INSTANCE);
                    this.downstream.onComplete();
                }
                else {
                    ((AtomicReference<EmptyDisposable>)this).lazySet(EmptyDisposable.INSTANCE);
                    this.downstream.onError(MissingBackpressureException.createDefault());
                }
            }
        }
        
        public void setResource(final Disposable d) {
            DisposableHelper.trySet(this, d);
        }
    }
}
