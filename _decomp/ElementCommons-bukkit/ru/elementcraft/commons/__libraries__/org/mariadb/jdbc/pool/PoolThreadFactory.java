// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.pool;

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ThreadFactory;

public class PoolThreadFactory implements ThreadFactory
{
    private final ThreadFactory parentFactory;
    private final AtomicInteger threadId;
    private final String threadName;
    
    public PoolThreadFactory(final String threadName) {
        this.parentFactory = Executors.defaultThreadFactory();
        this.threadId = new AtomicInteger();
        this.threadName = threadName;
    }
    
    @Override
    public Thread newThread(final Runnable runnable) {
        final Thread result = this.parentFactory.newThread(runnable);
        result.setName(this.threadName + "-" + this.threadId.incrementAndGet());
        result.setDaemon(true);
        return result;
    }
}
