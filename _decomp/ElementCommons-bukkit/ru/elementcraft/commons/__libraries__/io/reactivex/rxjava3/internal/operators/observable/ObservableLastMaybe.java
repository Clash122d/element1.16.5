// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class ObservableLastMaybe<T> extends Maybe<T>
{
    final ObservableSource<T> source;
    
    public ObservableLastMaybe(final ObservableSource<T> source) {
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new LastObserver<Object>(observer));
    }
    
    static final class LastObserver<T> implements Observer<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        Disposable upstream;
        T item;
        
        LastObserver(final MaybeObserver<? super T> downstream) {
            this.downstream = downstream;
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream == DisposableHelper.DISPOSED;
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
            this.item = t;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.upstream = DisposableHelper.DISPOSED;
            this.item = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.upstream = DisposableHelper.DISPOSED;
            final T v = this.item;
            if (v != null) {
                this.item = null;
                this.downstream.onSuccess(v);
            }
            else {
                this.downstream.onComplete();
            }
        }
    }
}
