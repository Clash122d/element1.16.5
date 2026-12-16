// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonLock;

public class RedissonTransactionalLock extends RedissonLock
{
    private final String transactionId;
    
    public RedissonTransactionalLock(final CommandAsyncExecutor commandExecutor, final String name, final String transactionId) {
        super(commandExecutor, name);
        this.transactionId = transactionId;
    }
    
    @Override
    protected String getLockName(final long threadId) {
        return super.getLockName(threadId) + ":" + this.transactionId;
    }
}
