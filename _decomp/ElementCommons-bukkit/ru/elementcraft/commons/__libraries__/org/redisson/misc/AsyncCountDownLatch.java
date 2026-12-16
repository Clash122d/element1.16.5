// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.concurrent.atomic.AtomicInteger;

public final class AsyncCountDownLatch
{
    private final AtomicInteger commandsSent;
    private volatile Runnable callback;
    
    public AsyncCountDownLatch() {
        this.commandsSent = new AtomicInteger();
    }
    
    public void countDown() {
        if (this.commandsSent.incrementAndGet() == 0) {
            this.callback.run();
        }
    }
    
    public void latch(final Runnable callback, final int count) {
        if (this.callback != null) {
            throw new IllegalStateException("Latch can't be called twice");
        }
        this.callback = callback;
        if (this.commandsSent.addAndGet(-count) == 0) {
            callback.run();
        }
    }
}
