// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

@FunctionalInterface
public interface SingleOperator<Downstream, Upstream>
{
    @NonNull
    SingleObserver<? super Upstream> apply(@NonNull final SingleObserver<? super Downstream> observer) throws Throwable;
}
