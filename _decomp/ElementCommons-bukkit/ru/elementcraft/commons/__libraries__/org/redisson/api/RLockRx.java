// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public interface RLockRx extends RObservableRx
{
    String getName();
    
    Single<Boolean> forceUnlock();
    
    Completable unlock();
    
    Completable unlock(final long p0);
    
    Single<Boolean> tryLock();
    
    Completable lock();
    
    Completable lock(final long p0);
    
    Completable lock(final long p0, final TimeUnit p1);
    
    Completable lock(final long p0, final TimeUnit p1, final long p2);
    
    Single<Boolean> tryLock(final long p0);
    
    Single<Boolean> tryLock(final long p0, final TimeUnit p1);
    
    Single<Boolean> tryLock(final long p0, final long p1, final TimeUnit p2);
    
    Single<Boolean> tryLock(final long p0, final long p1, final TimeUnit p2, final long p3);
    
    Single<Integer> getHoldCount();
    
    Single<Boolean> isLocked();
    
    Single<Boolean> isHeldByThread(final long p0);
    
    Single<Long> remainTimeToLive();
}
