// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RDelayedQueue<V> extends RQueue<V>, RDestroyable
{
    void offer(final V p0, final long p1, final TimeUnit p2);
    
    RFuture<Void> offerAsync(final V p0, final long p1, final TimeUnit p2);
}
