// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SerializedObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import java.util.concurrent.TimeUnit;

public final class ObservableDelay<T> extends AbstractObservableWithUpstream<T, T>
{
    final long delay;
    final TimeUnit unit;
    final Scheduler scheduler;
    final boolean delayError;
    
    public ObservableDelay(final ObservableSource<T> source, final long delay, final TimeUnit unit, final Scheduler scheduler, final boolean delayError) {
        super(source);
        this.delay = delay;
        this.unit = unit;
        this.scheduler = scheduler;
        this.delayError = delayError;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        Observer<T> observer;
        if (this.delayError) {
            observer = (Observer<T>)t;
        }
        else {
            observer = new SerializedObserver<T>(t);
        }
        final Scheduler.Worker w = this.scheduler.createWorker();
        this.source.subscribe(new DelayObserver<Object>((Observer<? super T>)observer, this.delay, this.unit, w, this.delayError));
    }
    
    static final class DelayObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final long delay;
        final TimeUnit unit;
        final Scheduler.Worker w;
        final boolean delayError;
        Disposable upstream;
        
        DelayObserver(final Observer<? super T> actual, final long delay, final TimeUnit unit, final Scheduler.Worker w, final boolean delayError) {
            this.downstream = actual;
            this.delay = delay;
            this.unit = unit;
            this.w = w;
            this.delayError = delayError;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.w.schedule(new OnNext(t), this.delay, this.unit);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.w.schedule(new OnError(t), this.delayError ? this.delay : 0L, this.unit);
        }
        
        @Override
        public void onComplete() {
            this.w.schedule(new OnComplete(), this.delay, this.unit);
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.w.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.w.isDisposed();
        }
        
        final class OnNext implements Runnable
        {
            private final T t;
            
            OnNext(final T t) {
                this.t = t;
            }
            
            @Override
            public void run() {
                DelayObserver.this.downstream.onNext(this.t);
            }
        }
        
        final class OnError implements Runnable
        {
            private final Throwable throwable;
            
            OnError(final Throwable throwable) {
                this.throwable = throwable;
            }
            
            @Override
            public void run() {
                try {
                    DelayObserver.this.downstream.onError(this.throwable);
                }
                finally {
                    DelayObserver.this.w.dispose();
                }
            }
        }
        
        final class OnComplete implements Runnable
        {
            @Override
            public void run() {
                try {
                    DelayObserver.this.downstream.onComplete();
                }
                finally {
                    DelayObserver.this.w.dispose();
                }
            }
        }
    }
}
