// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

public interface RLockAsync extends RObservableAsync
{
    RFuture<Boolean> forceUnlockAsync();
    
    RFuture<Void> unlockAsync();
    
    RFuture<Void> unlockAsync(final long p0);
    
    RFuture<Boolean> tryLockAsync();
    
    RFuture<Void> lockAsync();
    
    RFuture<Void> lockAsync(final long p0);
    
    RFuture<Void> lockAsync(final long p0, final TimeUnit p1);
    
    RFuture<Void> lockAsync(final long p0, final TimeUnit p1, final long p2);
    
    RFuture<Boolean> tryLockAsync(final long p0);
    
    RFuture<Boolean> tryLockAsync(final long p0, final TimeUnit p1);
    
    RFuture<Boolean> tryLockAsync(final long p0, final long p1, final TimeUnit p2);
    
    RFuture<Boolean> tryLockAsync(final long p0, final long p1, final TimeUnit p2, final long p3);
    
    RFuture<Boolean> isHeldByThreadAsync(final long p0);
    
    RFuture<Integer> getHoldCountAsync();
    
    RFuture<Boolean> isLockedAsync();
    
    RFuture<Long> remainTimeToLiveAsync();
}
