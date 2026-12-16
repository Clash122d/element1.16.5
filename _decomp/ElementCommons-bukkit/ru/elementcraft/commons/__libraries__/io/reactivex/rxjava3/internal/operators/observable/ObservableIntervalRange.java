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

public final class ObservableIntervalRange extends Observable<Long>
{
    final Scheduler scheduler;
    final long start;
    final long end;
    final long initialDelay;
    final long period;
    final TimeUnit unit;
    
    public ObservableIntervalRange(final long start, final long end, final long initialDelay, final long period, final TimeUnit unit, final Scheduler scheduler) {
        this.initialDelay = initialDelay;
        this.period = period;
        this.unit = unit;
        this.scheduler = scheduler;
        this.start = start;
        this.end = end;
    }
    
    public void subscribeActual(final Observer<? super Long> observer) {
        final IntervalRangeObserver is = new IntervalRangeObserver(observer, this.start, this.end);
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
    
    static final class IntervalRangeObserver extends AtomicReference<Disposable> implements Disposable, Runnable
    {
        private static final long serialVersionUID = 1891866368734007884L;
        final Observer<? super Long> downstream;
        final long end;
        long count;
        
        IntervalRangeObserver(final Observer<? super Long> actual, final long start, final long end) {
            this.downstream = actual;
            this.count = start;
            this.end = end;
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
            if (!this.isDisposed()) {
                final long c = this.count;
                this.downstream.onNext(c);
                if (c == this.end) {
                    if (!this.isDisposed()) {
                        this.downstream.onComplete();
                    }
                    DisposableHelper.dispose(this);
                    return;
                }
                this.count = c + 1L;
            }
        }
        
        public void setResource(final Disposable d) {
            DisposableHelper.setOnce(this, d);
        }
    }
}
