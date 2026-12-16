// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util;

import java.util.concurrent.locks.ReentrantLock;

public final class ClosableLock extends ReentrantLock implements AutoCloseable
{
    private static final long serialVersionUID = -8041187539350329669L;
    
    public ClosableLock closeableLock() {
        this.lock();
        return this;
    }
    
    @Override
    public void close() {
        this.unlock();
    }
}
