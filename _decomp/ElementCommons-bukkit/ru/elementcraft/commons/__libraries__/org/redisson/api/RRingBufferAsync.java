// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RRingBufferAsync<V> extends RQueueAsync<V>
{
    RFuture<Boolean> trySetCapacityAsync(final int p0);
    
    RFuture<Void> setCapacityAsync(final int p0);
    
    RFuture<Integer> remainingCapacityAsync();
    
    RFuture<Integer> capacityAsync();
}
