// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleOnErrorReturn<T> extends Single<T>
{
    final SingleSource<? extends T> source;
    final Function<? super Throwable, ? extends T> valueSupplier;
    final T value;
    
    public SingleOnErrorReturn(final SingleSource<? extends T> source, final Function<? super Throwable, ? extends T> valueSupplier, final T value) {
        this.source = source;
        this.valueSupplier = valueSupplier;
        this.value = value;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new OnErrorReturn(observer));
    }
    
    final class OnErrorReturn implements SingleObserver<T>
    {
        private final SingleObserver<? super T> observer;
        
        OnErrorReturn(final SingleObserver<? super T> observer) {
            this.observer = observer;
        }
        
        @Override
        public void onError(final Throwable e) {
            T v = null;
            Label_0069: {
                if (SingleOnErrorReturn.this.valueSupplier != null) {
                    try {
                        v = (T)SingleOnErrorReturn.this.valueSupplier.apply(e);
                        break Label_0069;
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.observer.onError(new CompositeException(new Throwable[] { e, ex }));
                        return;
                    }
                }
                v = SingleOnErrorReturn.this.value;
            }
            if (v == null) {
                final NullPointerException npe = new NullPointerException("Value supplied was null");
                npe.initCause(e);
                this.observer.onError(npe);
                return;
            }
            this.observer.onSuccess(v);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.observer.onSubscribe(d);
        }
        
        @Override
        public void onSuccess(final T value) {
            this.observer.onSuccess(value);
        }
    }
}
