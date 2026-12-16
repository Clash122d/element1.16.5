// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleNever extends Single<Object>
{
    public static final Single<Object> INSTANCE;
    
    private SingleNever() {
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super Object> observer) {
        observer.onSubscribe(EmptyDisposable.NEVER);
    }
    
    static {
        INSTANCE = new SingleNever();
    }
}
