// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableDefer extends Completable
{
    final Supplier<? extends CompletableSource> completableSupplier;
    
    public CompletableDefer(final Supplier<? extends CompletableSource> completableSupplier) {
        this.completableSupplier = completableSupplier;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        CompletableSource c;
        try {
            c = Objects.requireNonNull((CompletableSource)this.completableSupplier.get(), "The completableSupplier returned a null CompletableSource");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, observer);
            return;
        }
        c.subscribe(observer);
    }
}
