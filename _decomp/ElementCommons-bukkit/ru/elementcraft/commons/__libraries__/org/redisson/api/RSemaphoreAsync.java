// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.time.Duration;

public interface RSemaphoreAsync extends RExpirableAsync
{
    RFuture<Boolean> tryAcquireAsync();
    
    RFuture<Boolean> tryAcquireAsync(final int p0);
    
    RFuture<Void> acquireAsync();
    
    RFuture<Void> acquireAsync(final int p0);
    
    RFuture<Void> releaseAsync();
    
    RFuture<Void> releaseAsync(final int p0);
    
    RFuture<Boolean> trySetPermitsAsync(final int p0);
    
    RFuture<Boolean> trySetPermitsAsync(final int p0, final Duration p1);
    
    @Deprecated
    RFuture<Boolean> tryAcquireAsync(final long p0, final TimeUnit p1);
    
    RFuture<Boolean> tryAcquireAsync(final Duration p0);
    
    @Deprecated
    RFuture<Boolean> tryAcquireAsync(final int p0, final long p1, final TimeUnit p2);
    
    RFuture<Boolean> tryAcquireAsync(final int p0, final Duration p1);
    
    RFuture<Void> addPermitsAsync(final int p0);
    
    RFuture<Integer> availablePermitsAsync();
    
    RFuture<Integer> drainPermitsAsync();
}
