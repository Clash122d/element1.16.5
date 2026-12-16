// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromSupplier<T> extends Observable<T> implements Supplier<T>
{
    final Supplier<? extends T> supplier;
    
    public ObservableFromSupplier(final Supplier<? extends T> supplier) {
        this.supplier = supplier;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        final DeferredScalarDisposable<T> d = new DeferredScalarDisposable<T>(observer);
        observer.onSubscribe(d);
        if (d.isDisposed()) {
            return;
        }
        T value;
        try {
            value = ExceptionHelper.nullCheck((T)this.supplier.get(), "Supplier returned a null value.");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            if (!d.isDisposed()) {
                observer.onError(e);
            }
            else {
                RxJavaPlugins.onError(e);
            }
            return;
        }
        d.complete(value);
    }
    
    @Override
    public T get() throws Throwable {
        return ExceptionHelper.nullCheck((T)this.supplier.get(), "The supplier returned a null value.");
    }
}
