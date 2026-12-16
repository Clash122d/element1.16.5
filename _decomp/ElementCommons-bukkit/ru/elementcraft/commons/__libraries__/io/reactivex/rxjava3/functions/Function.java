// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions;

@FunctionalInterface
public interface Function<T, R>
{
    R apply(final T t) throws Throwable;
}
