// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.time.Duration;

public interface RRateLimiterAsync extends RExpirableAsync
{
    @Deprecated
    RFuture<Boolean> trySetRateAsync(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    RFuture<Boolean> trySetRateAsync(final RateType p0, final long p1, final Duration p2);
    
    RFuture<Boolean> trySetRateAsync(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    RFuture<Boolean> tryAcquireAsync();
    
    RFuture<Boolean> tryAcquireAsync(final long p0);
    
    RFuture<Void> acquireAsync();
    
    RFuture<Void> acquireAsync(final long p0);
    
    @Deprecated
    RFuture<Boolean> tryAcquireAsync(final long p0, final TimeUnit p1);
    
    RFuture<Boolean> tryAcquireAsync(final Duration p0);
    
    @Deprecated
    RFuture<Boolean> tryAcquireAsync(final long p0, final long p1, final TimeUnit p2);
    
    RFuture<Boolean> tryAcquireAsync(final long p0, final Duration p1);
    
    @Deprecated
    RFuture<Void> setRateAsync(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    RFuture<Void> setRateAsync(final RateType p0, final long p1, final Duration p2);
    
    RFuture<Void> setRateAsync(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    RFuture<RateLimiterConfig> getConfigAsync();
    
    RFuture<Long> availablePermitsAsync();
}
