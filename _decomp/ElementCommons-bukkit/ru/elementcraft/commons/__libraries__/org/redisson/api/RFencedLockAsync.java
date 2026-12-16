// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RFencedLockAsync extends RLockAsync
{
    RFuture<Long> getTokenAsync();
    
    RFuture<Long> lockAndGetTokenAsync();
    
    RFuture<Long> lockAndGetTokenAsync(final long p0, final TimeUnit p1);
    
    RFuture<Long> tryLockAndGetTokenAsync();
    
    RFuture<Long> tryLockAndGetTokenAsync(final long p0, final TimeUnit p1);
    
    RFuture<Long> tryLockAndGetTokenAsync(final long p0, final long p1, final TimeUnit p2);
}
