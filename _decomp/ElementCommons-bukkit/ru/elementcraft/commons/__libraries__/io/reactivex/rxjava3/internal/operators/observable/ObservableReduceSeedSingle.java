// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class ObservableReduceSeedSingle<T, R> extends Single<R>
{
    final ObservableSource<T> source;
    final R seed;
    final BiFunction<R, ? super T, R> reducer;
    
    public ObservableReduceSeedSingle(final ObservableSource<T> source, final R seed, final BiFunction<R, ? super T, R> reducer) {
        this.source = source;
        this.seed = seed;
        this.reducer = reducer;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super R> observer) {
        this.source.subscribe(new ReduceSeedObserver<Object, Object>(observer, this.reducer, this.seed));
    }
    
    static final class ReduceSeedObserver<T, R> implements Observer<T>, Disposable
    {
        final SingleObserver<? super R> downstream;
        final BiFunction<R, ? super T, R> reducer;
        R value;
        Disposable upstream;
        
        ReduceSeedObserver(final SingleObserver<? super R> actual, final BiFunction<R, ? super T, R> reducer, final R value) {
            this.downstream = actual;
            this.value = value;
            this.reducer = reducer;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T value) {
            final R v = this.value;
            if (v != null) {
                try {
                    this.value = Objects.requireNonNull(this.reducer.apply(v, value), "The reducer returned a null value");
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.dispose();
                    this.onError(ex);
                }
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            final R v = this.value;
            if (v != null) {
                this.value = null;
                this.downstream.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public void onComplete() {
            final R v = this.value;
            if (v != null) {
                this.value = null;
                this.downstream.onSuccess(v);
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
