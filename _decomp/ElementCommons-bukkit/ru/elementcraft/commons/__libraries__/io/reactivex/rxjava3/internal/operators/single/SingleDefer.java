// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleDefer<T> extends Single<T>
{
    final Supplier<? extends SingleSource<? extends T>> singleSupplier;
    
    public SingleDefer(final Supplier<? extends SingleSource<? extends T>> singleSupplier) {
        this.singleSupplier = singleSupplier;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        SingleSource<? extends T> next;
        try {
            next = Objects.requireNonNull((SingleSource<? extends T>)this.singleSupplier.get(), "The singleSupplier returned a null SingleSource");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, observer);
            return;
        }
        next.subscribe(observer);
    }
}
