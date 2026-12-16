// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.misc;

public interface EqualityComparator<T>
{
    int hashCode(final T p0);
    
    boolean equals(final T p0, final T p1);
}
