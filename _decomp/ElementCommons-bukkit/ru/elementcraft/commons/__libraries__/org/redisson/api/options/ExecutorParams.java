// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.IdGenerator;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public final class ExecutorParams extends BaseOptions<ExecutorOptions, Codec> implements ExecutorOptions
{
    private final String name;
    private int taskRetryInterval;
    private IdGenerator idGenerator;
    
    ExecutorParams(final String name) {
        this.taskRetryInterval = 300000;
        this.idGenerator = IdGenerator.random();
        this.name = name;
    }
    
    @Override
    public ExecutorOptions taskRetryInterval(final Duration interval) {
        this.taskRetryInterval = (int)interval.toMillis();
        return this;
    }
    
    @Override
    public ExecutorOptions idGenerator(final IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getTaskRetryInterval() {
        return this.taskRetryInterval;
    }
    
    public IdGenerator getIdGenerator() {
        return this.idGenerator;
    }
}
