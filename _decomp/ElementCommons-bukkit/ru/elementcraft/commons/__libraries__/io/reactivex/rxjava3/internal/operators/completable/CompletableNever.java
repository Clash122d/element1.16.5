// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableNever extends Completable
{
    public static final Completable INSTANCE;
    
    private CompletableNever() {
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        observer.onSubscribe(EmptyDisposable.NEVER);
    }
    
    static {
        INSTANCE = new CompletableNever();
    }
}
