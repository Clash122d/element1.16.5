// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class ObservableTake<T> extends AbstractObservableWithUpstream<T, T>
{
    final long limit;
    
    public ObservableTake(final ObservableSource<T> source, final long limit) {
        super(source);
        this.limit = limit;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super T> observer) {
        this.source.subscribe(new TakeObserver<Object>((Observer<? super T>)observer, this.limit));
    }
    
    static final class TakeObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        boolean done;
        Disposable upstream;
        long remaining;
        
        TakeObserver(final Observer<? super T> actual, final long limit) {
            this.downstream = actual;
            this.remaining = limit;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                if (this.remaining == 0L) {
                    this.done = true;
                    d.dispose();
                    EmptyDisposable.complete(this.downstream);
                }
                else {
                    this.downstream.onSubscribe(this);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.done && this.remaining-- > 0L) {
                final boolean stop = this.remaining == 0L;
                this.downstream.onNext(t);
                if (stop) {
                    this.onComplete();
                }
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.upstream.dispose();
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.upstream.dispose();
                this.downstream.onComplete();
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
    }
}
