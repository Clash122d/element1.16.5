// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeErrorCallable<T> extends Maybe<T>
{
    final Supplier<? extends Throwable> errorSupplier;
    
    public MaybeErrorCallable(final Supplier<? extends Throwable> errorSupplier) {
        this.errorSupplier = errorSupplier;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        observer.onSubscribe(Disposable.disposed());
        Throwable ex;
        try {
            ex = ExceptionHelper.nullCheck((Throwable)this.errorSupplier.get(), "Supplier returned a null Throwable.");
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            ex = ex2;
        }
        observer.onError(ex);
    }
}
