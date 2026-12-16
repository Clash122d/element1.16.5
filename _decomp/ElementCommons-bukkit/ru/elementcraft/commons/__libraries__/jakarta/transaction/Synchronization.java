// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

public interface Synchronization
{
    void beforeCompletion();
    
    void afterCompletion(final int p0);
}
