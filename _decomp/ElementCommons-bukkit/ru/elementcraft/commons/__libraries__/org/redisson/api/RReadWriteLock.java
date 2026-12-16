// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;

public interface RReadWriteLock extends ReadWriteLock
{
    RLock readLock();
    
    RLock writeLock();
}
