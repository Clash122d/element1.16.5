// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.time.Duration;

public interface RRateLimiter extends RRateLimiterAsync, RExpirable
{
    @Deprecated
    boolean trySetRate(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    boolean trySetRate(final RateType p0, final long p1, final Duration p2);
    
    boolean trySetRate(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    @Deprecated
    void setRate(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    void setRate(final RateType p0, final long p1, final Duration p2);
    
    void setRate(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    boolean tryAcquire();
    
    boolean tryAcquire(final long p0);
    
    void acquire();
    
    void acquire(final long p0);
    
    @Deprecated
    boolean tryAcquire(final long p0, final TimeUnit p1);
    
    boolean tryAcquire(final Duration p0);
    
    @Deprecated
    boolean tryAcquire(final long p0, final long p1, final TimeUnit p2);
    
    boolean tryAcquire(final long p0, final Duration p1);
    
    RateLimiterConfig getConfig();
    
    long availablePermits();
}
