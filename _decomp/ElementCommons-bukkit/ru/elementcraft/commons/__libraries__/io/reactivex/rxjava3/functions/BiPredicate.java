// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

@FunctionalInterface
public interface BiPredicate<T1, T2>
{
    boolean test(@NonNull final T1 t1, @NonNull final T2 t2) throws Throwable;
}
