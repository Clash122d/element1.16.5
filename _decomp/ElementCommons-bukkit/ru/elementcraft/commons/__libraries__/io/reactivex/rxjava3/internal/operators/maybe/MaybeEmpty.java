// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class MaybeEmpty extends Maybe<Object> implements ScalarSupplier<Object>
{
    public static final MaybeEmpty INSTANCE;
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super Object> observer) {
        EmptyDisposable.complete(observer);
    }
    
    @Override
    public Object get() {
        return null;
    }
    
    static {
        INSTANCE = new MaybeEmpty();
    }
}
