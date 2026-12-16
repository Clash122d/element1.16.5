// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.io.Closeable;

abstract class AutoCloseBase implements Closeable
{
    private static final AtomicIntegerFieldUpdater<AutoCloseBase> SHARED_LOCK_UPDATER;
    private static final int SHARED_LOCK_CLOSED = -1;
    private boolean finalize;
    private volatile int sharedLock;
    
    AutoCloseBase() {
        this.finalize = true;
    }
    
    public void setFinalize(final boolean finalize) {
        this.finalize = finalize;
    }
    
    void storeFence() {
        this.sharedLock = 0;
    }
    
    void acquireSharedLock() {
        while (true) {
            final int sharedLock = this.sharedLock;
            if (sharedLock < 0) {
                throw new IllegalStateException("Closed");
            }
            if (sharedLock == Integer.MAX_VALUE) {
                throw new IllegalStateException("Shared lock overflow");
            }
            if (AutoCloseBase.SHARED_LOCK_UPDATER.compareAndSet(this, sharedLock, sharedLock + 1)) {
                return;
            }
        }
    }
    
    void releaseSharedLock() {
        while (true) {
            final int sharedLock = this.sharedLock;
            if (sharedLock < 0) {
                throw new IllegalStateException("Closed");
            }
            if (sharedLock == 0) {
                throw new IllegalStateException("Shared lock underflow");
            }
            if (AutoCloseBase.SHARED_LOCK_UPDATER.compareAndSet(this, sharedLock, sharedLock - 1)) {
                return;
            }
        }
    }
    
    abstract void doClose();
    
    @Override
    public void close() {
        synchronized (this) {
            if (this.sharedLock == -1) {
                return;
            }
            if (!AutoCloseBase.SHARED_LOCK_UPDATER.compareAndSet(this, 0, -1)) {
                throw new IllegalStateException("Attempt to close while in use");
            }
            this.doClose();
        }
    }
    
    @Override
    protected void finalize() {
        if (this.finalize) {
            this.close();
        }
    }
    
    static {
        SHARED_LOCK_UPDATER = AtomicIntegerFieldUpdater.newUpdater(AutoCloseBase.class, "sharedLock");
    }
}
