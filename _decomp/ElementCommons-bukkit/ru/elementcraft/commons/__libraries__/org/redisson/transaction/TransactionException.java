// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;

public class TransactionException extends RedisException
{
    private static final long serialVersionUID = 7126673140273327142L;
    
    public TransactionException(final String message) {
        super(message);
    }
    
    public TransactionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
