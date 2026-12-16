// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;

public final class ObservableTimeInterval<T> extends AbstractObservableWithUpstream<T, Timed<T>>
{
    final Scheduler scheduler;
    final TimeUnit unit;
    
    public ObservableTimeInterval(final ObservableSource<T> source, final TimeUnit unit, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
        this.unit = unit;
    }
    
    public void subscribeActual(final Observer<? super Timed<T>> t) {
        this.source.subscribe(new TimeIntervalObserver<Object>((Observer<? super Timed<? super T>>)t, this.unit, this.scheduler));
    }
    
    static final class TimeIntervalObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super Timed<T>> downstream;
        final TimeUnit unit;
        final Scheduler scheduler;
        long lastTime;
        Disposable upstream;
        
        TimeIntervalObserver(final Observer<? super Timed<T>> actual, final TimeUnit unit, final Scheduler scheduler) {
            this.downstream = actual;
            this.scheduler = scheduler;
            this.unit = unit;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.lastTime = this.scheduler.now(this.unit);
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            final long now = this.scheduler.now(this.unit);
            final long last = this.lastTime;
            this.lastTime = now;
            final long delta = now - last;
            this.downstream.onNext((Object)new Timed((T)t, delta, this.unit));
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
}
