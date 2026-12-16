// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

@FunctionalInterface
public interface ThrowingBiFunction<A, B, R, E extends Throwable>
{
    R apply(final A p0, final B p1) throws E, Throwable;
}
