// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class SingleToObservable<T> extends Observable<T>
{
    final SingleSource<? extends T> source;
    
    public SingleToObservable(final SingleSource<? extends T> source) {
        this.source = source;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(create(observer));
    }
    
    public static <T> SingleObserver<T> create(final Observer<? super T> downstream) {
        return new SingleToObservableObserver<T>(downstream);
    }
    
    static final class SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements SingleObserver<T>
    {
        private static final long serialVersionUID = 3786543492451018833L;
        Disposable upstream;
        
        SingleToObservableObserver(final Observer<? super T> downstream) {
            super(downstream);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onSuccess(final T value) {
            this.complete(value);
        }
        
        @Override
        public void onError(final Throwable e) {
            this.error(e);
        }
        
        @Override
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }
    }
}
