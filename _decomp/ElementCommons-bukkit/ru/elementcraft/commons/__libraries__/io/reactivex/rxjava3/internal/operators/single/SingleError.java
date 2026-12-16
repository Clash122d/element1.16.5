// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleError<T> extends Single<T>
{
    final Supplier<? extends Throwable> errorSupplier;
    
    public SingleError(final Supplier<? extends Throwable> errorSupplier) {
        this.errorSupplier = errorSupplier;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        Throwable error;
        try {
            error = ExceptionHelper.nullCheck((Throwable)this.errorSupplier.get(), "Supplier returned a null Throwable.");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            error = e;
        }
        EmptyDisposable.error(error, observer);
    }
}
