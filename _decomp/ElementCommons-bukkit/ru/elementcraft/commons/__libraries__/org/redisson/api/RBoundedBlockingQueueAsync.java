// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RBoundedBlockingQueueAsync<V> extends RBlockingQueueAsync<V>
{
    RFuture<Boolean> trySetCapacityAsync(final int p0);
    
    RFuture<Boolean> offerAsync(final V p0, final long p1, final TimeUnit p2);
}
