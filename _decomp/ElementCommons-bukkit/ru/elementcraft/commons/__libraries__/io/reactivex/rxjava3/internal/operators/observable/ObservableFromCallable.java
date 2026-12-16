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
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromCallable<T> extends Observable<T> implements Supplier<T>
{
    final Callable<? extends T> callable;
    
    public ObservableFromCallable(final Callable<? extends T> callable) {
        this.callable = callable;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        final DeferredScalarDisposable<T> d = new DeferredScalarDisposable<T>(observer);
        observer.onSubscribe(d);
        if (d.isDisposed()) {
            return;
        }
        T value;
        try {
            value = ExceptionHelper.nullCheck((T)this.callable.call(), "Callable returned a null value.");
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
        return ExceptionHelper.nullCheck((T)this.callable.call(), "The Callable returned a null value.");
    }
}
