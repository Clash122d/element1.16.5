// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;

public interface RBloomFilter<T> extends RExpirable, RBloomFilterAsync<T>
{
    boolean add(final T p0);
    
    long add(final Collection<T> p0);
    
    boolean contains(final T p0);
    
    long contains(final Collection<T> p0);
    
    boolean tryInit(final long p0, final double p1);
    
    long getExpectedInsertions();
    
    double getFalseProbability();
    
    long getSize();
    
    int getHashIterations();
    
    long count();
}
