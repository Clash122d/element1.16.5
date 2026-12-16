// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import java.util.Collection;
import java.util.Set;

public interface RSetAsync<V> extends RCollectionAsync<V>, RSortableAsync<Set<V>>
{
    RFuture<Set<V>> removeRandomAsync(final int p0);
    
    RFuture<V> removeRandomAsync();
    
    RFuture<V> randomAsync();
    
    RFuture<Set<V>> randomAsync(final int p0);
    
    RFuture<Boolean> moveAsync(final String p0, final V p1);
    
    RFuture<Set<V>> readAllAsync();
    
    RFuture<Integer> unionAsync(final String... p0);
    
    RFuture<Set<V>> readUnionAsync(final String... p0);
    
    RFuture<Integer> diffAsync(final String... p0);
    
    RFuture<Set<V>> readDiffAsync(final String... p0);
    
    RFuture<Integer> intersectionAsync(final String... p0);
    
    RFuture<Set<V>> readIntersectionAsync(final String... p0);
    
    RFuture<Integer> countIntersectionAsync(final String... p0);
    
    RFuture<Integer> countIntersectionAsync(final int p0, final String... p1);
    
    RFuture<Boolean> tryAddAsync(final V... p0);
    
    RFuture<Integer> addAllCountedAsync(final Collection<? extends V> p0);
    
    RFuture<Integer> removeAllCountedAsync(final Collection<? extends V> p0);
    
    RFuture<List<V>> containsEachAsync(final Collection<V> p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
