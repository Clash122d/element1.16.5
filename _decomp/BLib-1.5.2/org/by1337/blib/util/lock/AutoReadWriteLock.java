// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.lock;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReadWriteLock;

public class AutoReadWriteLock implements ReadWriteLock
{
    private final ReentrantReadWriteLock lock;
    
    public AutoReadWriteLock() {
        this.lock = new ReentrantReadWriteLock();
    }
    
    @NotNull
    @Override
    public Lock readLock() {
        return this.lock.readLock();
    }
    
    @NotNull
    @Override
    public Lock writeLock() {
        return this.lock.writeLock();
    }
    
    @NotNull
    public AutoLock autoReadLock() {
        return new AutoLock(this.lock.readLock());
    }
    
    @NotNull
    public AutoLock autoWriteLock() {
        return new AutoLock(this.lock.writeLock());
    }
    
    @NotNull
    public AutoLock readLockAndLock() {
        final AutoLock l = this.autoReadLock();
        l.lock();
        return l;
    }
    
    @NotNull
    public AutoLock writeLockAndLock() {
        final AutoLock l = this.autoWriteLock();
        l.lock();
        return l;
    }
    
    public ReentrantReadWriteLock getSource() {
        return this.lock;
    }
    
    public static class AutoLock implements Lock, AutoCloseable
    {
        private final Lock lock;
        
        public AutoLock(final Lock lock) {
            this.lock = lock;
        }
        
        @Override
        public void lock() {
            this.lock.lock();
        }
        
        @Override
        public void lockInterruptibly() throws InterruptedException {
            this.lock.lockInterruptibly();
        }
        
        @Override
        public boolean tryLock() {
            return this.lock.tryLock();
        }
        
        @Override
        public boolean tryLock(final long time, @NotNull final TimeUnit unit) throws InterruptedException {
            return this.lock.tryLock(time, unit);
        }
        
        @Override
        public void unlock() {
            this.lock.unlock();
        }
        
        @NotNull
        @Override
        public Condition newCondition() {
            return this.lock.newCondition();
        }
        
        @Override
        public void close() {
            this.unlock();
        }
    }
}
