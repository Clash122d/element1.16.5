// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class ObservableCountSingle<T> extends Single<Long> implements FuseToObservable<Long>
{
    final ObservableSource<T> source;
    
    public ObservableCountSingle(final ObservableSource<T> source) {
        this.source = source;
    }
    
    public void subscribeActual(final SingleObserver<? super Long> t) {
        this.source.subscribe(new CountObserver(t));
    }
    
    @Override
    public Observable<Long> fuseToObservable() {
        return RxJavaPlugins.onAssembly(new ObservableCount((ObservableSource<Object>)this.source));
    }
    
    static final class CountObserver implements Observer<Object>, Disposable
    {
        final SingleObserver<? super Long> downstream;
        Disposable upstream;
        long count;
        
        CountObserver(final SingleObserver<? super Long> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final Object t) {
            ++this.count;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onSuccess(this.count);
        }
    }
}
