// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal;

@FunctionalInterface
public interface LazyServiceResolver<T>
{
    Class<? extends T> resolve(final String p0);
}
