// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;

public interface RBloomFilterAsync<T> extends RExpirableAsync
{
    RFuture<Boolean> addAsync(final T p0);
    
    RFuture<Long> addAsync(final Collection<T> p0);
    
    RFuture<Boolean> containsAsync(final T p0);
    
    RFuture<Long> containsAsync(final Collection<T> p0);
    
    RFuture<Boolean> tryInitAsync(final long p0, final double p1);
    
    RFuture<Long> getExpectedInsertionsAsync();
    
    RFuture<Double> getFalseProbabilityAsync();
    
    RFuture<Long> getSizeAsync();
    
    RFuture<Integer> getHashIterationsAsync();
    
    RFuture<Long> countAsync();
}
