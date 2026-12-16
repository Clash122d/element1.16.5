// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

import ru.elementcraft.commons.__libraries__.panda_std.Triple;

@FunctionalInterface
public interface ThrowingTriFunction<A, B, C, R, E extends Throwable>
{
    R apply(final A p0, final B p1, final C p2) throws E, Throwable;
    
    default <A, B, C, R, E extends Throwable> ThrowingTriFunction<A, B, C, Triple<A, B, C>, E> identity() {
        return Triple::of;
    }
}
