// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

@FunctionalInterface
public interface ThrowingTriConsumer<A, B, C, E extends Throwable>
{
    void accept(final A p0, final B p1, final C p2) throws E, Throwable;
}
