// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import java.util.concurrent.Semaphore;

public class DelegateSemaphore extends Semaphore
{
    private final Semaphore delegate;
    
    public DelegateSemaphore(final int permits, final Semaphore delegate) {
        super(permits);
        this.delegate = delegate;
    }
    
    @Override
    public synchronized boolean tryAcquire() {
        if (this.delegate == null) {
            return true;
        }
        try {
            this.delegate.acquire();
            return true;
        }
        catch (final InterruptedException e) {
            return true;
        }
    }
    
    @Override
    public synchronized void acquire() throws InterruptedException {
        if (this.delegate == null) {
            return;
        }
        this.delegate.acquire();
    }
    
    @Override
    public void release() {
        if (this.delegate == null) {
            return;
        }
        this.delegate.release();
    }
}
