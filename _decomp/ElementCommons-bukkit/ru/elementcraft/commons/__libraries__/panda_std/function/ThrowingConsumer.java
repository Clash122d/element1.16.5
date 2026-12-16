// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

@FunctionalInterface
public interface ThrowingConsumer<T, E extends Throwable>
{
    void accept(final T p0) throws E, Throwable;
}
