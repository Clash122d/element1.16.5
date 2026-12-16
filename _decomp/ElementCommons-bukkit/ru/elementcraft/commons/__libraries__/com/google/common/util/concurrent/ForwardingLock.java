// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.locks.Lock;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
abstract class ForwardingLock implements Lock
{
    abstract Lock delegate();
    
    @Override
    public void lock() {
        this.delegate().lock();
    }
    
    @Override
    public void lockInterruptibly() throws InterruptedException {
        this.delegate().lockInterruptibly();
    }
    
    @Override
    public boolean tryLock() {
        return this.delegate().tryLock();
    }
    
    @Override
    public boolean tryLock(final long time, final TimeUnit unit) throws InterruptedException {
        return this.delegate().tryLock(time, unit);
    }
    
    @Override
    public void unlock() {
        this.delegate().unlock();
    }
    
    @Override
    public Condition newCondition() {
        return this.delegate().newCondition();
    }
}
