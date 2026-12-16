// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableDelaySubscriptionOther<T, U> extends Observable<T>
{
    final ObservableSource<? extends T> main;
    final ObservableSource<U> other;
    
    public ObservableDelaySubscriptionOther(final ObservableSource<? extends T> main, final ObservableSource<U> other) {
        this.main = main;
        this.other = other;
    }
    
    public void subscribeActual(final Observer<? super T> child) {
        final SequentialDisposable serial = new SequentialDisposable();
        child.onSubscribe(serial);
        final Observer<U> otherObserver = new DelayObserver(serial, child);
        this.other.subscribe(otherObserver);
    }
    
    final class DelayObserver implements Observer<U>
    {
        final SequentialDisposable serial;
        final Observer<? super T> child;
        boolean done;
        
        DelayObserver(final SequentialDisposable serial, final Observer<? super T> child) {
            this.serial = serial;
            this.child = child;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.serial.update(d);
        }
        
        @Override
        public void onNext(final U t) {
            this.onComplete();
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.done) {
                RxJavaPlugins.onError(e);
                return;
            }
            this.done = true;
            this.child.onError(e);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            ObservableDelaySubscriptionOther.this.main.subscribe(new OnComplete());
        }
        
        final class OnComplete implements Observer<T>
        {
            @Override
            public void onSubscribe(final Disposable d) {
                DelayObserver.this.serial.update(d);
            }
            
            @Override
            public void onNext(final T value) {
                DelayObserver.this.child.onNext(value);
            }
            
            @Override
            public void onError(final Throwable e) {
                DelayObserver.this.child.onError(e);
            }
            
            @Override
            public void onComplete() {
                DelayObserver.this.child.onComplete();
            }
        }
    }
}
