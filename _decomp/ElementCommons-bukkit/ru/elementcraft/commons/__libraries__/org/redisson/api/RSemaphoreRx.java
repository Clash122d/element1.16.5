// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RSemaphoreRx extends RExpirableRx
{
    Single<Boolean> tryAcquire();
    
    Single<Boolean> tryAcquire(final int p0);
    
    Completable acquire();
    
    Completable acquire(final int p0);
    
    Completable release();
    
    Completable release(final int p0);
    
    Single<Boolean> trySetPermits(final int p0);
    
    Single<Boolean> trySetPermits(final int p0, final Duration p1);
    
    @Deprecated
    Single<Boolean> tryAcquire(final long p0, final TimeUnit p1);
    
    Single<Boolean> tryAcquire(final Duration p0);
    
    @Deprecated
    Single<Boolean> tryAcquire(final int p0, final long p1, final TimeUnit p2);
    
    Single<Boolean> tryAcquire(final int p0, final Duration p1);
    
    Completable addPermits(final int p0);
    
    Single<Integer> availablePermits();
    
    Single<Integer> drainPermits();
}
