// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

public interface Scope
{
     <T> Provider<T> scope(final Key<T> key, final Provider<T> unscoped);
    
    String toString();
}
