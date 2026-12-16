// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.function.Supplier;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;

public final class WrappedLock
{
    private final Lock lock;
    
    public WrappedLock() {
        this.lock = new ReentrantLock();
    }
    
    public void execute(final Runnable r) {
        this.lock.lock();
        try {
            r.run();
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public <T> T execute(final Supplier<T> r) {
        this.lock.lock();
        try {
            return r.get();
        }
        finally {
            this.lock.unlock();
        }
    }
}
