// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function;

@FunctionalInterface
public interface QuadFunction<T, U, V, W, R>
{
    R apply(final T t, final U u, final V v, final W w);
}
