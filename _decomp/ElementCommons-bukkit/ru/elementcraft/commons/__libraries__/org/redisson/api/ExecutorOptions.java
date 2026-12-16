// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;

@Deprecated
public final class ExecutorOptions
{
    private long taskRetryInterval;
    private IdGenerator idGenerator;
    
    private ExecutorOptions() {
        this.taskRetryInterval = 300000L;
        this.idGenerator = IdGenerator.random();
    }
    
    public static ExecutorOptions defaults() {
        return new ExecutorOptions();
    }
    
    public long getTaskRetryInterval() {
        return this.taskRetryInterval;
    }
    
    public ExecutorOptions taskRetryInterval(final long timeout, final TimeUnit unit) {
        this.taskRetryInterval = unit.toMillis(timeout);
        return this;
    }
    
    public IdGenerator getIdGenerator() {
        return this.idGenerator;
    }
    
    public ExecutorOptions idGenerator(final IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
        return this;
    }
}
