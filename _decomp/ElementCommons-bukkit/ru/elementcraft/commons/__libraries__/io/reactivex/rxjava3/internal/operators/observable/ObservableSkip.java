// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableSkip<T> extends AbstractObservableWithUpstream<T, T>
{
    final long n;
    
    public ObservableSkip(final ObservableSource<T> source, final long n) {
        super(source);
        this.n = n;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new SkipObserver<Object>((Observer<? super T>)observer, this.n));
    }
    
    static final class SkipObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        long remaining;
        Disposable upstream;
        
        SkipObserver(final Observer<? super T> actual, final long n) {
            this.downstream = actual;
            this.remaining = n;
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
            if (this.remaining != 0L) {
                --this.remaining;
            }
            else {
                this.downstream.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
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
