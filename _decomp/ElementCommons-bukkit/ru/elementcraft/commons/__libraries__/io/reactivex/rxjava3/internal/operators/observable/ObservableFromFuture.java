// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableFromFuture<T> extends Observable<T>
{
    final Future<? extends T> future;
    final long timeout;
    final TimeUnit unit;
    
    public ObservableFromFuture(final Future<? extends T> future, final long timeout, final TimeUnit unit) {
        this.future = future;
        this.timeout = timeout;
        this.unit = unit;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        final DeferredScalarDisposable<T> d = new DeferredScalarDisposable<T>(observer);
        observer.onSubscribe(d);
        if (!d.isDisposed()) {
            T v;
            try {
                v = ExceptionHelper.nullCheck((T)((this.unit != null) ? this.future.get(this.timeout, this.unit) : this.future.get()), "Future returned a null value.");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                if (!d.isDisposed()) {
                    observer.onError(ex);
                }
                return;
            }
            d.complete(v);
        }
    }
}
