// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableError<T> extends Observable<T>
{
    final Supplier<? extends Throwable> errorSupplier;
    
    public ObservableError(final Supplier<? extends Throwable> errorSupplier) {
        this.errorSupplier = errorSupplier;
    }
    
    public void subscribeActual(final Observer<? super T> observer) {
        Throwable error;
        try {
            error = ExceptionHelper.nullCheck((Throwable)this.errorSupplier.get(), "Supplier returned a null Throwable.");
        }
        catch (final Throwable t) {
            Exceptions.throwIfFatal(t);
            error = t;
        }
        EmptyDisposable.error(error, observer);
    }
}
