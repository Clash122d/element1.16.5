// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class ObservableSingleSingle<T> extends Single<T>
{
    final ObservableSource<? extends T> source;
    final T defaultValue;
    
    public ObservableSingleSingle(final ObservableSource<? extends T> source, final T defaultValue) {
        this.source = source;
        this.defaultValue = defaultValue;
    }
    
    public void subscribeActual(final SingleObserver<? super T> t) {
        this.source.subscribe(new SingleElementObserver<Object>(t, this.defaultValue));
    }
    
    static final class SingleElementObserver<T> implements Observer<T>, Disposable
    {
        final SingleObserver<? super T> downstream;
        final T defaultValue;
        Disposable upstream;
        T value;
        boolean done;
        
        SingleElementObserver(final SingleObserver<? super T> actual, final T defaultValue) {
            this.downstream = actual;
            this.defaultValue = defaultValue;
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
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.value != null) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                return;
            }
            this.value = t;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            T v = this.value;
            this.value = null;
            if (v == null) {
                v = this.defaultValue;
            }
            if (v != null) {
                this.downstream.onSuccess(v);
            }
            else {
                this.downstream.onError(new NoSuchElementException());
            }
        }
    }
}
