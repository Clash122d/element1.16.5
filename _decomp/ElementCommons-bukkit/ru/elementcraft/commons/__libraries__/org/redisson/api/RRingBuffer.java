// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RRingBuffer<V> extends RQueue<V>, RRingBufferAsync<V>
{
    boolean trySetCapacity(final int p0);
    
    void setCapacity(final int p0);
    
    int remainingCapacity();
    
    int capacity();
}
