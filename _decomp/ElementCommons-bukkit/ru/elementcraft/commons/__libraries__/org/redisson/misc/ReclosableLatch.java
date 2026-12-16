// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;

public class ReclosableLatch extends AbstractQueuedSynchronizer
{
    private static final long serialVersionUID = 1744280161777661090L;
    private static final int OPEN_STATE = 0;
    private static final int CLOSED_STATE = 1;
    
    public ReclosableLatch() {
        this.setState(1);
    }
    
    public ReclosableLatch(final boolean defaultOpen) {
        this.setState(defaultOpen ? 0 : 1);
    }
    
    public final int tryAcquireShared(final int ignored) {
        return (this.getState() == 0) ? 1 : -1;
    }
    
    public final boolean tryReleaseShared(final int state) {
        this.setState(state);
        return true;
    }
    
    public final void open() {
        this.releaseShared(0);
    }
    
    public final void close() {
        this.releaseShared(1);
    }
    
    public boolean isOpened() {
        return this.getState() == 0;
    }
    
    public final void await() throws InterruptedException {
        this.acquireSharedInterruptibly(1);
    }
    
    public final void awaitUninterruptibly() {
        try {
            this.await();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public final boolean await(final long time, final TimeUnit unit) throws InterruptedException {
        return this.tryAcquireSharedNanos(1, unit.toNanos(time));
    }
    
    @Override
    public String toString() {
        final int s = this.getState();
        final String q = this.hasQueuedThreads() ? "non" : "";
        return "ReclosableLatch [State = " + s + ", " + q + "empty queue]";
    }
}
