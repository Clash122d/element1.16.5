// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class ObservableOnErrorReturn<T> extends AbstractObservableWithUpstream<T, T>
{
    final Function<? super Throwable, ? extends T> valueSupplier;
    
    public ObservableOnErrorReturn(final ObservableSource<T> source, final Function<? super Throwable, ? extends T> valueSupplier) {
        super(source);
        this.valueSupplier = valueSupplier;
    }
    
    public void subscribeActual(final Observer<? super T> t) {
        this.source.subscribe(new OnErrorReturnObserver<Object>((Observer<? super T>)t, (Function<? super Throwable, ? extends T>)this.valueSupplier));
    }
    
    static final class OnErrorReturnObserver<T> implements Observer<T>, Disposable
    {
        final Observer<? super T> downstream;
        final Function<? super Throwable, ? extends T> valueSupplier;
        Disposable upstream;
        
        OnErrorReturnObserver(final Observer<? super T> actual, final Function<? super Throwable, ? extends T> valueSupplier) {
            this.downstream = actual;
            this.valueSupplier = valueSupplier;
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
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            T v;
            try {
                v = (T)this.valueSupplier.apply(t);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.downstream.onError(new CompositeException(new Throwable[] { t, e }));
                return;
            }
            if (v == null) {
                final NullPointerException e2 = new NullPointerException("The supplied value is null");
                e2.initCause(t);
                this.downstream.onError(e2);
                return;
            }
            this.downstream.onNext(v);
            this.downstream.onComplete();
        }
        
        @Override
        public void onComplete() {
            this.downstream.onComplete();
        }
    }
}
