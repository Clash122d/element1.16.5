// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.time.Duration;

public interface RSemaphore extends RExpirable, RSemaphoreAsync
{
    void acquire() throws InterruptedException;
    
    void acquire(final int p0) throws InterruptedException;
    
    boolean tryAcquire();
    
    boolean tryAcquire(final int p0);
    
    boolean tryAcquire(final Duration p0) throws InterruptedException;
    
    @Deprecated
    boolean tryAcquire(final long p0, final TimeUnit p1) throws InterruptedException;
    
    @Deprecated
    boolean tryAcquire(final int p0, final long p1, final TimeUnit p2) throws InterruptedException;
    
    boolean tryAcquire(final int p0, final Duration p1) throws InterruptedException;
    
    void release();
    
    void release(final int p0);
    
    int availablePermits();
    
    int drainPermits();
    
    boolean trySetPermits(final int p0);
    
    boolean trySetPermits(final int p0, final Duration p1);
    
    void addPermits(final int p0);
}
