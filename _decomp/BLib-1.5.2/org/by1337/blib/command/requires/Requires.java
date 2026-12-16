// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.requires;

@FunctionalInterface
public interface Requires<T>
{
    boolean check(final T p0);
}
