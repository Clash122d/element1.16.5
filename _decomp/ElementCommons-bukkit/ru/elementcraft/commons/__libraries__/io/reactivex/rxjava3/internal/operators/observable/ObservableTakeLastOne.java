// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableTakeLastOne<T> extends AbstractObservableWithUpstream<T, T>
{
    public ObservableTakeLastOne(final ObservableSource<T> source) {
        super(source);
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new TakeLastOneObserver<Object>((Observer<? super T>)observer));
    }
    
    static final class TakeLastOneObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        Disposable upstream;
        T value;
        
        TakeLastOneObserver(final Observer<? super T> downstream) {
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
        public void onNext(final T t) {
            this.value = t;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.value = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.emit();
        }
        
        void emit() {
            final T v = this.value;
            if (v != null) {
                this.value = null;
                this.downstream.onNext(v);
            }
            this.downstream.onComplete();
        }
        
        @Override
        public void dispose() {
            this.value = null;
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
    }
}
