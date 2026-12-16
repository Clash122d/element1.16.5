// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class ObservableLastSingle<T> extends Single<T>
{
    final ObservableSource<T> source;
    final T defaultItem;
    
    public ObservableLastSingle(final ObservableSource<T> source, final T defaultItem) {
        this.source = source;
        this.defaultItem = defaultItem;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new LastObserver<Object>(observer, this.defaultItem));
    }
    
    static final class LastObserver<T> implements Observer<T>, Disposable
    {
        final SingleObserver<? super T> downstream;
        final T defaultItem;
        Disposable upstream;
        T item;
        
        LastObserver(final SingleObserver<? super T> actual, final T defaultItem) {
            this.downstream = actual;
            this.defaultItem = defaultItem;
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
            T v = this.item;
            if (v != null) {
                this.item = null;
                this.downstream.onSuccess(v);
            }
            else {
                v = this.defaultItem;
                if (v != null) {
                    this.downstream.onSuccess(v);
                }
                else {
                    this.downstream.onError(new NoSuchElementException());
                }
            }
        }
    }
}
