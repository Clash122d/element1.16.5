// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.MaterializeSingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class CompletableMaterialize<T> extends Single<Notification<T>>
{
    final Completable source;
    
    public CompletableMaterialize(final Completable source) {
        this.source = source;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super Notification<T>> observer) {
        this.source.subscribe(new MaterializeSingleObserver<Object>((SingleObserver<? super Notification<?>>)observer));
    }
}
