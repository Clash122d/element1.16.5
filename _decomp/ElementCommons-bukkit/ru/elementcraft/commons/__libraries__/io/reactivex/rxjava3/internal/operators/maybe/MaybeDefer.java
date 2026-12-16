// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeDefer<T> extends Maybe<T>
{
    final Supplier<? extends MaybeSource<? extends T>> maybeSupplier;
    
    public MaybeDefer(final Supplier<? extends MaybeSource<? extends T>> maybeSupplier) {
        this.maybeSupplier = maybeSupplier;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        MaybeSource<? extends T> source;
        try {
            source = Objects.requireNonNull((MaybeSource<? extends T>)this.maybeSupplier.get(), "The maybeSupplier returned a null MaybeSource");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptyDisposable.error(ex, observer);
            return;
        }
        source.subscribe(observer);
    }
}
