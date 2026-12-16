// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.util.List;

public interface RPermitExpirableSemaphoreAsync extends RExpirableAsync
{
    RFuture<String> acquireAsync();
    
    RFuture<List<String>> acquireAsync(final int p0);
    
    RFuture<String> acquireAsync(final long p0, final TimeUnit p1);
    
    RFuture<List<String>> acquireAsync(final int p0, final long p1, final TimeUnit p2);
    
    RFuture<String> tryAcquireAsync();
    
    RFuture<List<String>> tryAcquireAsync(final int p0);
    
    RFuture<String> tryAcquireAsync(final long p0, final TimeUnit p1);
    
    RFuture<String> tryAcquireAsync(final long p0, final long p1, final TimeUnit p2);
    
    RFuture<List<String>> tryAcquireAsync(final int p0, final long p1, final long p2, final TimeUnit p3);
    
    RFuture<Boolean> tryReleaseAsync(final String p0);
    
    RFuture<Integer> tryReleaseAsync(final List<String> p0);
    
    RFuture<Void> releaseAsync(final String p0);
    
    RFuture<Void> releaseAsync(final List<String> p0);
    
    RFuture<Integer> availablePermitsAsync();
    
    RFuture<Integer> getPermitsAsync();
    
    RFuture<Integer> acquiredPermitsAsync();
    
    RFuture<Boolean> trySetPermitsAsync(final int p0);
    
    RFuture<Void> setPermitsAsync(final int p0);
    
    RFuture<Void> addPermitsAsync(final int p0);
    
    RFuture<Boolean> updateLeaseTimeAsync(final String p0, final long p1, final TimeUnit p2);
    
    RFuture<Long> getLeaseTimeAsync(final String p0);
}
