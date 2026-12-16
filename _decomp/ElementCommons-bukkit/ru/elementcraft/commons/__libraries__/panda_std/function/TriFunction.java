// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

import ru.elementcraft.commons.__libraries__.panda_std.Triple;

@FunctionalInterface
public interface TriFunction<A, B, C, R>
{
    R apply(final A p0, final B p1, final C p2);
    
    default <A, B, C> TriFunction<A, B, C, Triple<A, B, C>> identity() {
        return Triple::of;
    }
}
