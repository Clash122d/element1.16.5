// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.TimeUnit;
import java.time.Instant;
import java.util.Date;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RLock;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;

public class RedissonReadWriteLock extends RedissonExpirable implements RReadWriteLock
{
    public RedissonReadWriteLock(final CommandAsyncExecutor commandExecutor, final String name) {
        super(commandExecutor, name);
    }
    
    @Override
    public RLock readLock() {
        return new RedissonReadLock(this.commandExecutor, this.getName());
    }
    
    @Override
    public RLock writeLock() {
        return new RedissonWriteLock(this.commandExecutor, this.getName());
    }
}
