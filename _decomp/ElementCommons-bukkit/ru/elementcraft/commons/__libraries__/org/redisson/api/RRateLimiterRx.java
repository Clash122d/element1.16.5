// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RRateLimiterRx extends RExpirableRx
{
    @Deprecated
    Single<Boolean> trySetRate(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    Single<Boolean> trySetRate(final RateType p0, final long p1, final Duration p2);
    
    Single<Boolean> trySetRate(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    @Deprecated
    Single<Void> setRate(final RateType p0, final long p1, final long p2, final RateIntervalUnit p3);
    
    Single<Void> setRate(final RateType p0, final long p1, final Duration p2);
    
    Single<Void> setRate(final RateType p0, final long p1, final Duration p2, final Duration p3);
    
    Single<Boolean> tryAcquire();
    
    Single<Boolean> tryAcquire(final long p0);
    
    Completable acquire();
    
    Completable acquire(final long p0);
    
    @Deprecated
    Single<Boolean> tryAcquire(final long p0, final TimeUnit p1);
    
    Single<Boolean> tryAcquire(final Duration p0);
    
    @Deprecated
    Single<Boolean> tryAcquire(final long p0, final long p1, final TimeUnit p2);
    
    Single<Boolean> tryAcquire(final long p0, final Duration p1);
    
    Single<Long> availablePermits();
}
