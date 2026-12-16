// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;

public interface RQueueAsync<V> extends RCollectionAsync<V>
{
    RFuture<V> peekAsync();
    
    RFuture<V> pollAsync();
    
    RFuture<Boolean> offerAsync(final V p0);
    
    RFuture<V> pollLastAndOfferFirstToAsync(final String p0);
    
    RFuture<List<V>> readAllAsync();
    
    RFuture<List<V>> pollAsync(final int p0);
    
    RFuture<Integer> addListenerAsync(final ObjectListener p0);
}
