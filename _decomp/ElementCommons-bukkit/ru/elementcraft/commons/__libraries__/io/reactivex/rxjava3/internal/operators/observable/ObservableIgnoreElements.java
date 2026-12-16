// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableIgnoreElements<T> extends AbstractObservableWithUpstream<T, T>
{
    public ObservableIgnoreElements(final ObservableSource<T> source) {
        super(source);
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new IgnoreObservable<Object>((Observer<? super T>)t));
    }
    
    static final class IgnoreObservable<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        Disposable upstream;
        
        IgnoreObservable(final Observer<? super T> t) {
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
