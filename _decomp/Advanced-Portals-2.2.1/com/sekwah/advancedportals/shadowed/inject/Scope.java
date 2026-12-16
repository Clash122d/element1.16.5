// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject;

public interface Scope
{
     <T> Provider<T> scope(final Key<T> p0, final Provider<T> p1);
    
    String toString();
}
