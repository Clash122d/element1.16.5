// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.rx;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockRx;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockRx;

public class RedissonReadWriteLockRx implements RReadWriteLockRx
{
    private final RReadWriteLock instance;
    private final CommandRxExecutor commandExecutor;
    
    public RedissonReadWriteLockRx(final CommandRxExecutor commandExecutor, final String name) {
        this.commandExecutor = commandExecutor;
        this.instance = new RedissonReadWriteLock(commandExecutor, name);
    }
    
    @Override
    public RLockRx readLock() {
        return RxProxyBuilder.create(this.commandExecutor, this.instance.readLock(), RLockRx.class);
    }
    
    @Override
    public RLockRx writeLock() {
        return RxProxyBuilder.create(this.commandExecutor, this.instance.writeLock(), RLockRx.class);
    }
}
