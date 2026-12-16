// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.TrampolineScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableInterval extends Observable<Long>
{
    final Scheduler scheduler;
    final long initialDelay;
    final long period;
    final TimeUnit unit;
    
    public ObservableInterval(final long initialDelay, final long period, final TimeUnit unit, final Scheduler scheduler) {
        this.initialDelay = initialDelay;
        this.period = period;
        this.unit = unit;
        this.scheduler = scheduler;
    }
    
    public void subscribeActual(final Observer<? super Long> observer) {
        final IntervalObserver is = new IntervalObserver(observer);
        observer.onSubscribe(is);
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
    
    static final class IntervalObserver extends AtomicReference<Disposable> implements Disposable, Runnable
    {
        private static final long serialVersionUID = 346773832286157679L;
        final Observer<? super Long> downstream;
        long count;
        
        IntervalObserver(final Observer<? super Long> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void dispose() {
            DisposableHelper.dispose(this);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() == DisposableHelper.DISPOSED;
        }
        
        @Override
        public void run() {
            if (this.get() != DisposableHelper.DISPOSED) {
                this.downstream.onNext(this.count++);
            }
        }
        
        public void setResource(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
    }
}
