// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.reactive;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RLockReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLock;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RReadWriteLockReactive;

public class RedissonReadWriteLockReactive implements RReadWriteLockReactive
{
    private final RReadWriteLock instance;
    private final CommandReactiveExecutor commandExecutor;
    
    public RedissonReadWriteLockReactive(final CommandReactiveExecutor commandExecutor, final String name) {
        this.commandExecutor = commandExecutor;
        this.instance = new RedissonReadWriteLock(commandExecutor, name);
    }
    
    @Override
    public RLockReactive readLock() {
        return ReactiveProxyBuilder.create(this.commandExecutor, this.instance.readLock(), RLockReactive.class);
    }
    
    @Override
    public RLockReactive writeLock() {
        return ReactiveProxyBuilder.create(this.commandExecutor, this.instance.writeLock(), RLockReactive.class);
    }
}
