// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeJust<T> extends Maybe<T> implements ScalarSupplier<T>
{
    final T value;
    
    public MaybeJust(final T value) {
        this.value = value;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        observer.onSubscribe(Disposable.disposed());
        observer.onSuccess(this.value);
    }
    
    @Override
    public T get() {
        return this.value;
    }
}
