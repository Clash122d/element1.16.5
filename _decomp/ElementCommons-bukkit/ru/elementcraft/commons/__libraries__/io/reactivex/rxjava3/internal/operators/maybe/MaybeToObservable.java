// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamMaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class MaybeToObservable<T> extends Observable<T> implements HasUpstreamMaybeSource<T>
{
    final MaybeSource<T> source;
    
    public MaybeToObservable(final MaybeSource<T> source) {
        this.source = source;
    }
    
    @Override
    public MaybeSource<T> source() {
        return this.source;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(create(observer));
    }
    
    public static <T> MaybeObserver<T> create(final Observer<? super T> downstream) {
        return new MaybeToObservableObserver<T>(downstream);
    }
    
    static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements MaybeObserver<T>
    {
        private static final long serialVersionUID = 7603343402964826922L;
        Disposable upstream;
        
        MaybeToObservableObserver(final Observer<? super T> downstream) {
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
        public void onComplete() {
            this.complete();
        }
        
        @Override
        public void dispose() {
            super.dispose();
            this.upstream.dispose();
        }
    }
}
