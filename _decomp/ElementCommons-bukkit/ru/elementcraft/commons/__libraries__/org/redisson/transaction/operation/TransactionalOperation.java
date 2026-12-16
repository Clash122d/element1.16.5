// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction.operation;

import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public abstract class TransactionalOperation
{
    protected Codec codec;
    protected String name;
    protected long threadId;
    
    public TransactionalOperation() {
    }
    
    public TransactionalOperation(final String name, final Codec codec) {
        this.name = name;
        this.codec = codec;
    }
    
    public TransactionalOperation(final String name, final Codec codec, final long threadId) {
        this.name = name;
        this.codec = codec;
        this.threadId = threadId;
    }
    
    public long getThreadId() {
        return this.threadId;
    }
    
    public Codec getCodec() {
        return this.codec;
    }
    
    public String getName() {
        return this.name;
    }
    
    public abstract void commit(final CommandAsyncExecutor p0);
    
    public abstract void rollback(final CommandAsyncExecutor p0);
}
