// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

@FunctionalInterface
public interface ThrowingSupplier<T, E extends Throwable>
{
    T get() throws E, Throwable;
}
