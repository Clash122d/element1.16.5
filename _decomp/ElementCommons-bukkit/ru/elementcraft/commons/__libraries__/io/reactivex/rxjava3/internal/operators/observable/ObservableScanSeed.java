// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;

public final class ObservableScanSeed<T, R> extends AbstractObservableWithUpstream<T, R>
{
    final BiFunction<R, ? super T, R> accumulator;
    final Supplier<R> seedSupplier;
    
    public ObservableScanSeed(final ObservableSource<T> source, final Supplier<R> seedSupplier, final BiFunction<R, ? super T, R> accumulator) {
        super(source);
        this.accumulator = accumulator;
        this.seedSupplier = seedSupplier;
    }
    
    public void subscribeActual(final Observer<? super R> t) {
        R r;
        try {
            r = Objects.requireNonNull(this.seedSupplier.get(), "The seed supplied is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, t);
            return;
        }
        this.source.subscribe(new ScanSeedObserver<Object, Object>(t, this.accumulator, r));
    }
    
    static final class ScanSeedObserver<T, R> implements Observer<T>, Disposable
    {
        final Observer<? super R> downstream;
        final BiFunction<R, ? super T, R> accumulator;
        R value;
        Disposable upstream;
        boolean done;
        
        ScanSeedObserver(final Observer<? super R> actual, final BiFunction<R, ? super T, R> accumulator, final R value) {
            this.downstream = actual;
            this.accumulator = accumulator;
            this.value = value;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
                this.downstream.onNext(this.value);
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
            final R v = this.value;
            R u;
            try {
                u = Objects.requireNonNull(this.accumulator.apply(v, t), "The accumulator returned a null value");
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.upstream.dispose();
                this.onError(e);
                return;
            }
            this.value = u;
            this.downstream.onNext(u);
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
