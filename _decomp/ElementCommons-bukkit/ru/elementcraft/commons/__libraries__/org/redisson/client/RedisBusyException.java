// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class RedisBusyException extends RedisRetryException
{
    private static final long serialVersionUID = -5658453331593019251L;
    
    public RedisBusyException(final String message) {
        super(message);
    }
}
