// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableFromObservable<T> extends Completable
{
    final ObservableSource<T> observable;
    
    public CompletableFromObservable(final ObservableSource<T> observable) {
        this.observable = observable;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.observable.subscribe(new CompletableFromObservableObserver<Object>(observer));
    }
    
    static final class CompletableFromObservableObserver<T> implements Observer<T>
    {
        final CompletableObserver co;
        
        CompletableFromObservableObserver(final CompletableObserver co) {
            this.co = co;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.co.onSubscribe(d);
        }
        
        @Override
        public void onNext(final T value) {
        }
        
        @Override
        public void onError(final Throwable e) {
            this.co.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.co.onComplete();
        }
    }
}
