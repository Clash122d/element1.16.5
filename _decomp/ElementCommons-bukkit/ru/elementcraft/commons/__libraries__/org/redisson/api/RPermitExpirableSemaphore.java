// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.util.List;

public interface RPermitExpirableSemaphore extends RExpirable, RPermitExpirableSemaphoreAsync
{
    String acquire() throws InterruptedException;
    
    List<String> acquire(final int p0) throws InterruptedException;
    
    String acquire(final long p0, final TimeUnit p1) throws InterruptedException;
    
    List<String> acquire(final int p0, final long p1, final TimeUnit p2) throws InterruptedException;
    
    String tryAcquire();
    
    List<String> tryAcquire(final int p0);
    
    String tryAcquire(final long p0, final TimeUnit p1) throws InterruptedException;
    
    String tryAcquire(final long p0, final long p1, final TimeUnit p2) throws InterruptedException;
    
    List<String> tryAcquire(final int p0, final long p1, final long p2, final TimeUnit p3) throws InterruptedException;
    
    boolean tryRelease(final String p0);
    
    int tryRelease(final List<String> p0);
    
    void release(final String p0);
    
    void release(final List<String> p0);
    
    int availablePermits();
    
    int getPermits();
    
    int acquiredPermits();
    
    boolean trySetPermits(final int p0);
    
    void setPermits(final int p0);
    
    void addPermits(final int p0);
    
    boolean updateLeaseTime(final String p0, final long p1, final TimeUnit p2);
    
    long getLeaseTime(final String p0);
}
