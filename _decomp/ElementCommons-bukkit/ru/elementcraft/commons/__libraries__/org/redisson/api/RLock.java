// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

public interface RLock extends Lock, RLockAsync, RObservable
{
    String getName();
    
    void lockInterruptibly(final long p0, final TimeUnit p1) throws InterruptedException;
    
    boolean tryLock(final long p0, final long p1, final TimeUnit p2) throws InterruptedException;
    
    void lock(final long p0, final TimeUnit p1);
    
    boolean forceUnlock();
    
    boolean isLocked();
    
    boolean isHeldByThread(final long p0);
    
    boolean isHeldByCurrentThread();
    
    int getHoldCount();
    
    long remainTimeToLive();
}
