// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableFromUnsafeSource extends Completable
{
    final CompletableSource source;
    
    public CompletableFromUnsafeSource(final CompletableSource source) {
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(observer);
    }
}
