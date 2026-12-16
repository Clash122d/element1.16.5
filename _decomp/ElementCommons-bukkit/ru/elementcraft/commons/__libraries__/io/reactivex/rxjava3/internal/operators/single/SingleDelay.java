// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDelay<T> extends Single<T>
{
    final SingleSource<? extends T> source;
    final long time;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean delayError;
    
    public SingleDelay(final SingleSource<? extends T> source, final long time, final TimeUnit unit, final Scheduler scheduler, final boolean delayError) {
        this.source = source;
        this.time = time;
        this.unit = unit;
        this.scheduler = scheduler;
        this.delayError = delayError;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        final SequentialDisposable sd = new SequentialDisposable();
        observer.onSubscribe(sd);
        this.source.subscribe(new Delay(sd, observer));
    }
    
    final class Delay implements SingleObserver<T>
    {
        private final SequentialDisposable sd;
        final SingleObserver<? super T> downstream;
        
        Delay(final SequentialDisposable sd, final SingleObserver<? super T> observer) {
            this.sd = sd;
            this.downstream = observer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.sd.replace(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.sd.replace(SingleDelay.this.scheduler.scheduleDirect(new OnSuccess(value), SingleDelay.this.time, SingleDelay.this.unit));
        }
        
        @Override
        public void onError(final Throwable e) {
            this.sd.replace(SingleDelay.this.scheduler.scheduleDirect(new OnError(e), SingleDelay.this.delayError ? SingleDelay.this.time : 0L, SingleDelay.this.unit));
        }
        
        final class OnSuccess implements Runnable
        {
            private final T value;
            
            OnSuccess(final T value) {
                this.value = value;
            }
            
            @Override
            public void run() {
                Delay.this.downstream.onSuccess(this.value);
            }
        }
        
        final class OnError implements Runnable
        {
            private final Throwable e;
            
            OnError(final Throwable e) {
                this.e = e;
            }
            
            @Override
            public void run() {
                Delay.this.downstream.onError(this.e);
            }
        }
    }
}
