// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableEmpty extends Completable
{
    public static final Completable INSTANCE;
    
    private CompletableEmpty() {
    }
    
    public void subscribeActual(final CompletableObserver observer) {
        EmptyDisposable.complete(observer);
    }
    
    static {
        INSTANCE = new CompletableEmpty();
    }
}
