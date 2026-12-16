// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import java.util.concurrent.TimeUnit;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RPermitExpirableSemaphoreRx extends RExpirableRx
{
    Single<String> acquire();
    
    Single<List<String>> acquire(final int p0);
    
    Single<String> acquire(final long p0, final TimeUnit p1);
    
    Single<List<String>> acquire(final int p0, final long p1, final TimeUnit p2);
    
    Maybe<String> tryAcquire();
    
    Single<List<String>> tryAcquire(final int p0);
    
    Maybe<String> tryAcquire(final long p0, final TimeUnit p1);
    
    Maybe<String> tryAcquire(final long p0, final long p1, final TimeUnit p2);
    
    Single<List<String>> tryAcquire(final int p0, final long p1, final long p2, final TimeUnit p3);
    
    Single<Boolean> tryRelease(final String p0);
    
    Single<Integer> tryRelease(final List<String> p0);
    
    Completable release(final String p0);
    
    Completable release(final List<String> p0);
    
    Single<Integer> availablePermits();
    
    Single<Integer> getPermits();
    
    Single<Integer> acquiredPermits();
    
    Single<Boolean> trySetPermits(final int p0);
    
    Single<Void> setPermits(final int p0);
    
    Completable addPermits(final int p0);
    
    Single<Boolean> updateLeaseTime(final String p0, final long p1, final TimeUnit p2);
    
    Single<Long> getLeaseTime(final String p0);
}
