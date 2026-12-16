// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.zaxxer.hikari.util;

import java.sql.SQLTransientException;
import java.util.concurrent.Semaphore;

public class SuspendResumeLock
{
    public static final SuspendResumeLock FAUX_LOCK;
    private static final int MAX_PERMITS = 10000;
    private final Semaphore acquisitionSemaphore;
    
    public SuspendResumeLock() {
        this(true);
    }
    
    private SuspendResumeLock(final boolean b) {
        this.acquisitionSemaphore = (b ? new Semaphore(10000, true) : null);
    }
    
    public void acquire() {
        if (this.acquisitionSemaphore.tryAcquire()) {
            return;
        }
        if (Boolean.getBoolean("me.jet315.antiafkpro.libs.com.zaxxer.hikari.throwIfSuspended")) {
            throw new SQLTransientException("The pool is currently suspended and configured to throw exceptions upon acquisition");
        }
        this.acquisitionSemaphore.acquireUninterruptibly();
    }
    
    public void release() {
        this.acquisitionSemaphore.release();
    }
    
    public void suspend() {
        this.acquisitionSemaphore.acquireUninterruptibly(10000);
    }
    
    public void resume() {
        this.acquisitionSemaphore.release(10000);
    }
    
    static {
        FAUX_LOCK = new SuspendResumeLock(false) {
            @Override
            public void acquire() {
            }
            
            @Override
            public void release() {
            }
            
            @Override
            public void suspend() {
            }
            
            @Override
            public void resume() {
            }
        };
    }
}
