// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableError extends Completable
{
    final Throwable error;
    
    public CompletableError(final Throwable error) {
        this.error = error;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        EmptyDisposable.error(this.error, observer);
    }
}
