// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

@FunctionalInterface
public interface Diffable<T>
{
    DiffResult<T> diff(final T p0);
}
