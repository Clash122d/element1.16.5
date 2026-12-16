// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class ObservableIgnoreElementsCompletable<T> extends Completable implements FuseToObservable<T>
{
    final ObservableSource<T> source;
    
    public ObservableIgnoreElementsCompletable(final ObservableSource<T> source) {
        this.source = source;
    }
    
    public void subscribeActual(final CompletableObserver t) {
        this.source.subscribe(new IgnoreObservable<Object>(t));
    }
    
    @Override
    public Observable<T> fuseToObservable() {
        return RxJavaPlugins.onAssembly(new ObservableIgnoreElements((ObservableSource<Object>)this.source));
    }
    
    static final class IgnoreObservable<T> implements Observer<T>, Disposable
    {
        final CompletableObserver downstream;
        Disposable upstream;
        
        IgnoreObservable(final CompletableObserver t) {
            this.downstream = t;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.upstream = d;
            this.downstream.onSubscribe(this);
        }
        
        @Override
        public void onNext(final T v) {
        }
        
        @Override
        public void onError(final Throwable e) {
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
    }
}
