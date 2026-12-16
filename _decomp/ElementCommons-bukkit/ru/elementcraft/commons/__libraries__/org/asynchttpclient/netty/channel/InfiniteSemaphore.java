// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.channel;

import java.util.Collections;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Semaphore;

public class InfiniteSemaphore extends Semaphore
{
    public static final InfiniteSemaphore INSTANCE;
    private static final long serialVersionUID = 1L;
    
    private InfiniteSemaphore() {
        super(Integer.MAX_VALUE);
    }
    
    @Override
    public void acquire() {
    }
    
    @Override
    public void acquireUninterruptibly() {
    }
    
    @Override
    public boolean tryAcquire() {
        return true;
    }
    
    @Override
    public boolean tryAcquire(final long timeout, final TimeUnit unit) {
        return true;
    }
    
    @Override
    public void release() {
    }
    
    @Override
    public void acquire(final int permits) {
    }
    
    @Override
    public void acquireUninterruptibly(final int permits) {
    }
    
    @Override
    public boolean tryAcquire(final int permits) {
        return true;
    }
    
    @Override
    public boolean tryAcquire(final int permits, final long timeout, final TimeUnit unit) {
        return true;
    }
    
    @Override
    public void release(final int permits) {
    }
    
    @Override
    public int availablePermits() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public int drainPermits() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    protected void reducePermits(final int reduction) {
    }
    
    @Override
    public boolean isFair() {
        return true;
    }
    
    @Override
    protected Collection<Thread> getQueuedThreads() {
        return (Collection<Thread>)Collections.emptyList();
    }
    
    static {
        INSTANCE = new InfiniteSemaphore();
    }
}
