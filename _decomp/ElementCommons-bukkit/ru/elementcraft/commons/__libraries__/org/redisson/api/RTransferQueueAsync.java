// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import java.util.concurrent.TimeUnit;

public interface RTransferQueueAsync<V> extends RBlockingQueueAsync<V>
{
    RFuture<Boolean> tryTransferAsync(final V p0);
    
    RFuture<Void> transferAsync(final V p0);
    
    RFuture<Boolean> tryTransferAsync(final V p0, final long p1, final TimeUnit p2);
    
    List<V> readAll();
}
