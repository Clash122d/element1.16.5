// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class RedisMasterDownException extends RedisRetryException
{
    private static final long serialVersionUID = -2565335188503354660L;
    
    public RedisMasterDownException(final String message) {
        super(message);
    }
}
