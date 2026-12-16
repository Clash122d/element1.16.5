// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;

public interface RHyperLogLog<V> extends RExpirable, RHyperLogLogAsync<V>
{
    boolean add(final V p0);
    
    boolean addAll(final Collection<V> p0);
    
    long count();
    
    long countWith(final String... p0);
    
    void mergeWith(final String... p0);
}
