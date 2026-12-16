// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi;

@FunctionalInterface
public interface StrategyCreator<T>
{
    T create(final Class<? extends T> p0);
}
