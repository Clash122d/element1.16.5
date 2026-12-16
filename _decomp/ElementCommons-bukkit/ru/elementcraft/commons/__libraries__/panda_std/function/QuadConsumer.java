// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

@FunctionalInterface
public interface QuadConsumer<A, B, C, D>
{
    void consume(final A p0, final B p1, final C p2, final D p3);
    
    default <A, B, C, D> QuadConsumer<A, B, C, D> empty() {
        return (first, second, third, fourth) -> {};
    }
}
