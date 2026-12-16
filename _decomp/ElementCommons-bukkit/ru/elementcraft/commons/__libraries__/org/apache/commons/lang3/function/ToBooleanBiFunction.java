// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

@FunctionalInterface
public interface ToBooleanBiFunction<T, U>
{
    boolean applyAsBoolean(final T p0, final U p1);
}
