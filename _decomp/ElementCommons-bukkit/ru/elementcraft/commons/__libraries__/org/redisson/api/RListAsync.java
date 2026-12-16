// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Collection;
import java.util.RandomAccess;
import java.util.List;

public interface RListAsync<V> extends RCollectionAsync<V>, RSortableAsync<List<V>>, RandomAccess
{
    RFuture<List<V>> getAsync(final int... p0);
    
    RFuture<Integer> addAfterAsync(final V p0, final V p1);
    
    RFuture<Integer> addBeforeAsync(final V p0, final V p1);
    
    RFuture<Boolean> addAsync(final int p0, final V p1);
    
    RFuture<Boolean> addAllAsync(final int p0, final Collection<? extends V> p1);
    
    RFuture<Integer> lastIndexOfAsync(final Object p0);
    
    RFuture<Integer> indexOfAsync(final Object p0);
    
    RFuture<Void> fastSetAsync(final int p0, final V p1);
    
    RFuture<V> setAsync(final int p0, final V p1);
    
    RFuture<V> getAsync(final int p0);
    
    RFuture<List<V>> readAllAsync();
    
    RFuture<Void> trimAsync(final int p0, final int p1);
    
    RFuture<Void> fastRemoveAsync(final int p0);
    
    RFuture<V> removeAsync(final int p0);
    
    RFuture<Boolean> removeAsync(final Object p0, final int p1);
    
    RFuture<List<V>> rangeAsync(final int p0);
    
    RFuture<List<V>> rangeAsync(final int p0, final int p1);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
