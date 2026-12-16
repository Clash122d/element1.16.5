// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class ObservableElementAtSingle<T> extends Single<T> implements FuseToObservable<T>
{
    final ObservableSource<T> source;
    final long index;
    final T defaultValue;
    
    public ObservableElementAtSingle(final ObservableSource<T> source, final long index, final T defaultValue) {
        this.source = source;
        this.index = index;
        this.defaultValue = defaultValue;
    }
    
    public void subscribeActual(final SingleObserver<? super T> t) {
        this.source.subscribe(new ElementAtObserver<Object>(t, this.index, this.defaultValue));
    }
    
    @Override
    public Observable<T> fuseToObservable() {
        return RxJavaPlugins.onAssembly(new ObservableElementAt((ObservableSource<Object>)this.source, this.index, this.defaultValue, true));
    }
    
    static final class ElementAtObserver<T> implements Observer<T>, Disposable
    {
        final SingleObserver<? super T> downstream;
        final long index;
        final T defaultValue;
        Disposable upstream;
        long count;
        boolean done;
        
        ElementAtObserver(final SingleObserver<? super T> actual, final long index, final T defaultValue) {
            this.downstream = actual;
            this.index = index;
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
            final long c = this.count;
            if (c == this.index) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onSuccess(t);
                return;
            }
            this.count = c + 1L;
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
            if (!this.done) {
                this.done = true;
                final T v = this.defaultValue;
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
