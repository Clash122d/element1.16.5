// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

@FunctionalInterface
public interface ThrowingQuadFunction<A, B, C, D, R, E extends Throwable>
{
    R apply(final A p0, final B p1, final C p2, final D p3) throws E, Throwable;
}
