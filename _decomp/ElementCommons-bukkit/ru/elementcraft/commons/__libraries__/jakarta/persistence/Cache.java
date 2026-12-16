// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

public interface Cache
{
    boolean contains(final Class p0, final Object p1);
    
    void evict(final Class p0, final Object p1);
    
    void evict(final Class p0);
    
    void evictAll();
    
     <T> T unwrap(final Class<T> p0);
}
