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
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class ObservableScan<T> extends AbstractObservableWithUpstream<T, T>
{
    final BiFunction<T, T, T> accumulator;
    
    public ObservableScan(final ObservableSource<T> source, final BiFunction<T, T, T> accumulator) {
        super(source);
        this.accumulator = accumulator;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new ScanObserver<Object>((Observer<? super T>)t, (BiFunction<? super T, ? super T, ? super T>)this.accumulator));
    }
    
    static final class ScanObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final BiFunction<T, T, T> accumulator;
        Disposable upstream;
        T value;
        boolean done;
        
        ScanObserver(final Observer<? super T> actual, final BiFunction<T, T, T> accumulator) {
            this.downstream = actual;
            this.accumulator = accumulator;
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
            final Observer<? super T> a = this.downstream;
            final T v = this.value;
            if (v == null) {
                a.onNext(this.value = t);
            }
            else {
                T u;
                try {
                    u = Objects.requireNonNull(this.accumulator.apply(v, t), "The value returned by the accumulator is null");
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    this.upstream.dispose();
                    this.onError(e);
                    return;
                }
                a.onNext(this.value = u);
            }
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
            this.downstream.onComplete();
        }
    }
}
