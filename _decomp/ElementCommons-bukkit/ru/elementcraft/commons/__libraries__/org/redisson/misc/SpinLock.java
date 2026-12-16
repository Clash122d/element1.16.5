// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.function.Supplier;
import java.util.concurrent.atomic.AtomicReference;

public final class SpinLock
{
    private final AtomicReference<Thread> acquired;
    private final int spinLimit = 7000;
    private int nestedLevel;
    private final boolean reentrant;
    
    public SpinLock() {
        this(true);
    }
    
    public SpinLock(final boolean reentrant) {
        this.acquired = new AtomicReference<Thread>();
        this.reentrant = reentrant;
    }
    
    private void lockInterruptibly() throws InterruptedException {
        int spins = 0;
        while (!Thread.interrupted()) {
            if (this.reentrant && this.acquired.get() == Thread.currentThread()) {
                ++this.nestedLevel;
                return;
            }
            if (this.acquired.get() == null && this.acquired.compareAndSet(null, Thread.currentThread())) {
                this.nestedLevel = 1;
                return;
            }
            if (spins >= 7000) {
                Thread.yield();
            }
            else {
                ++spins;
            }
        }
        throw new InterruptedException();
    }
    
    private void unlock() {
        if (this.acquired.get() == Thread.currentThread()) {
            --this.nestedLevel;
            if (this.nestedLevel == 0) {
                this.acquired.set(null);
            }
        }
    }
    
    public void execute(final Runnable r) {
        try {
            this.lockInterruptibly();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        try {
            r.run();
        }
        finally {
            this.unlock();
        }
    }
    
    public <T> T execute(final Supplier<T> r) {
        try {
            this.lockInterruptibly();
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
        try {
            return r.get();
        }
        finally {
            this.unlock();
        }
    }
    
    public void executeInterruptibly(final Runnable r) throws InterruptedException {
        this.lockInterruptibly();
        try {
            r.run();
        }
        finally {
            this.unlock();
        }
    }
}
