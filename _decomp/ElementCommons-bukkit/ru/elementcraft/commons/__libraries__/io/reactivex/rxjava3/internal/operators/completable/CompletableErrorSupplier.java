// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableErrorSupplier extends Completable
{
    final Supplier<? extends Throwable> errorSupplier;
    
    public CompletableErrorSupplier(final Supplier<? extends Throwable> errorSupplier) {
        this.errorSupplier = errorSupplier;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        Throwable error;
        try {
            error = Objects.requireNonNull((Throwable)this.errorSupplier.get(), "The error returned is null");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            error = e;
        }
        EmptyDisposable.error(error, observer);
    }
}
