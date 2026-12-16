// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.factory;

@FunctionalInterface
public interface OneArgSupplier<T, E>
{
    T create(final E p0);
}
