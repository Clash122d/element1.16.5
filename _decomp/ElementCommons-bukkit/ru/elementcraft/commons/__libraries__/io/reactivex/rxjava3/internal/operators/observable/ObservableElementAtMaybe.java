// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class ObservableElementAtMaybe<T> extends Maybe<T> implements FuseToObservable<T>
{
    final ObservableSource<T> source;
    final long index;
    
    public ObservableElementAtMaybe(final ObservableSource<T> source, final long index) {
        this.source = source;
        this.index = index;
    }
    
    public void subscribeActual(final MaybeObserver<? super T> t) {
        this.source.subscribe(new ElementAtObserver<Object>(t, this.index));
    }
    
    @Override
    public Observable<T> fuseToObservable() {
        return RxJavaPlugins.onAssembly(new ObservableElementAt((ObservableSource<Object>)this.source, this.index, null, false));
    }
    
    static final class ElementAtObserver<T> implements Observer<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        final long index;
        Disposable upstream;
        long count;
        boolean done;
        
        ElementAtObserver(final MaybeObserver<? super T> actual, final long index) {
            this.downstream = actual;
            this.index = index;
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
                this.downstream.onComplete();
            }
        }
    }
}
