// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableTimer extends Observable<Long>
{
    final Scheduler scheduler;
    final long delay;
    final TimeUnit unit;
    
    public ObservableTimer(final long delay, final TimeUnit unit, final Scheduler scheduler) {
        this.delay = delay;
        this.unit = unit;
        this.scheduler = scheduler;
    }
    
    public void subscribeActual(final Observer<? super Long> observer) {
        final TimerObserver ios = new TimerObserver(observer);
        observer.onSubscribe(ios);
        final Disposable d = this.scheduler.scheduleDirect(ios, this.delay, this.unit);
        ios.setResource(d);
    }
    
    static final class TimerObserver extends AtomicReference<Disposable> implements Disposable, Runnable
    {
        private static final long serialVersionUID = -2809475196591179431L;
        final Observer<? super Long> downstream;
        
        TimerObserver(final Observer<? super Long> downstream) {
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
            if (!this.isDisposed()) {
                this.downstream.onNext(0L);
                ((AtomicReference<EmptyDisposable>)this).lazySet(EmptyDisposable.INSTANCE);
                this.downstream.onComplete();
            }
        }
        
        public void setResource(final Disposable d) {
            DisposableHelper.trySet(this, d);
        }
    }
}
