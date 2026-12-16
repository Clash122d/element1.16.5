// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.time.Duration;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.concurrent.TimeUnit;

public interface RSetCacheRx<V> extends RCollectionRx<V>, RDestroyable
{
    RPermitExpirableSemaphoreRx getPermitExpirableSemaphore(final V p0);
    
    RSemaphoreRx getSemaphore(final V p0);
    
    RLockRx getFairLock(final V p0);
    
    RReadWriteLockRx getReadWriteLock(final V p0);
    
    RLockRx getLock(final V p0);
    
    Single<Boolean> add(final V p0, final long p1, final TimeUnit p2);
    
    Single<Integer> size();
    
    Single<Set<V>> readAll();
    
    Single<Boolean> tryAdd(final V... p0);
    
    @Deprecated
    Single<Boolean> tryAdd(final long p0, final TimeUnit p1, final V... p2);
    
    Single<Boolean> addIfAbsent(final Map<V, Duration> p0);
    
    Single<Boolean> addIfAbsent(final Duration p0, final V p1);
    
    Single<Boolean> addIfExists(final Duration p0, final V p1);
    
    Single<Boolean> addIfLess(final Duration p0, final V p1);
    
    Single<Boolean> addIfGreater(final Duration p0, final V p1);
    
    Single<Integer> addAll(final Map<V, Duration> p0);
    
    Single<Integer> addAllIfAbsent(final Map<V, Duration> p0);
    
    Single<Integer> addAllIfExist(final Map<V, Duration> p0);
    
    Single<Integer> addAllIfGreater(final Map<V, Duration> p0);
    
    Single<Integer> addAllIfLess(final Map<V, Duration> p0);
    
    Single<Integer> addListener(final ObjectListener p0);
}
