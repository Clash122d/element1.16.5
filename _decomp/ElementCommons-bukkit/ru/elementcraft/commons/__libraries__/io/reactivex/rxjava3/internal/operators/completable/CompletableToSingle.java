// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class CompletableToSingle<T> extends Single<T>
{
    final CompletableSource source;
    final Supplier<? extends T> completionValueSupplier;
    final T completionValue;
    
    public CompletableToSingle(final CompletableSource source, final Supplier<? extends T> completionValueSupplier, final T completionValue) {
        this.source = source;
        this.completionValue = completionValue;
        this.completionValueSupplier = completionValueSupplier;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        this.source.subscribe(new ToSingle(observer));
    }
    
    final class ToSingle implements CompletableObserver
    {
        private final SingleObserver<? super T> observer;
        
        ToSingle(final SingleObserver<? super T> observer) {
            this.observer = observer;
        }
        
        @Override
        public void onComplete() {
            T v = null;
            Label_0050: {
                if (CompletableToSingle.this.completionValueSupplier != null) {
                    try {
                        v = (T)CompletableToSingle.this.completionValueSupplier.get();
                        break Label_0050;
                    }
                    catch (final Throwable e) {
                        Exceptions.throwIfFatal(e);
                        this.observer.onError(e);
                        return;
                    }
                }
                v = CompletableToSingle.this.completionValue;
            }
            if (v == null) {
                this.observer.onError(new NullPointerException("The value supplied is null"));
            }
            else {
                this.observer.onSuccess(v);
            }
        }
        
        @Override
        public void onError(final Throwable e) {
            this.observer.onError(e);
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            this.observer.onSubscribe(d);
        }
    }
}
