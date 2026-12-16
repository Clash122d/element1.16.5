// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RReadWriteLockReactive
{
    RLockReactive readLock();
    
    RLockReactive writeLock();
}
