// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableSkipLast<T> extends AbstractObservableWithUpstream<T, T>
{
    final int skip;
    
    public ObservableSkipLast(final ObservableSource<T> source, final int skip) {
        super(source);
        this.skip = skip;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new SkipLastObserver<Object>((Observer<? super T>)observer, this.skip));
    }
    
    static final class SkipLastObserver<T> extends ArrayDeque<T> implements Observer<T>, Disposable
    {
        private static final long serialVersionUID = -3807491841935125653L;
        final Observer<? super T> downstream;
        final int skip;
        Disposable upstream;
        
        SkipLastObserver(final Observer<? super T> actual, final int skip) {
            super(skip);
            this.downstream = actual;
            this.skip = skip;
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
            if (this.skip == this.size()) {
                this.downstream.onNext(this.poll());
            }
            this.offer(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}
