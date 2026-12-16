// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableCount<T> extends AbstractObservableWithUpstream<T, Long>
{
    public ObservableCount(final ObservableSource<T> source) {
        super(source);
    }
    
    public void subscribeActual(final Observer<? super Long> t) {
        this.source.subscribe(new CountObserver(t));
    }
    
    static final class CountObserver implements Observer<Object>, Disposable
    {
        final Observer<? super Long> downstream;
        Disposable upstream;
        long count;
        
        CountObserver(final Observer<? super Long> downstream) {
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
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onNext(this.count);
            this.downstream.onComplete();
        }
    }
}
