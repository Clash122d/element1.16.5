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
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class ObservableReduceMaybe<T> extends Maybe<T>
{
    final ObservableSource<T> source;
    final BiFunction<T, T, T> reducer;
    
    public ObservableReduceMaybe(final ObservableSource<T> source, final BiFunction<T, T, T> reducer) {
        this.source = source;
        this.reducer = reducer;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new ReduceObserver<Object>(observer, this.reducer));
    }
    
    static final class ReduceObserver<T> implements Observer<T>, Disposable
    {
        final MaybeObserver<? super T> downstream;
        final BiFunction<T, T, T> reducer;
        boolean done;
        T value;
        Disposable upstream;
        
        ReduceObserver(final MaybeObserver<? super T> observer, final BiFunction<T, T, T> reducer) {
            this.downstream = observer;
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
            if (!this.done) {
                final T v = this.value;
                if (v == null) {
                    this.value = value;
                }
                else {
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
        }
        
        @Override
        public void onError(final Throwable e) {
            if (this.done) {
                RxJavaPlugins.onError(e);
                return;
            }
            this.done = true;
            this.value = null;
            this.downstream.onError(e);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            final T v = this.value;
            this.value = null;
            if (v != null) {
                this.downstream.onSuccess(v);
            }
            else {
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
