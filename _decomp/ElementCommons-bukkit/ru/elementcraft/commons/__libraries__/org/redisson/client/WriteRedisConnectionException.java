// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class WriteRedisConnectionException extends RedisConnectionException
{
    private static final long serialVersionUID = -4756928186967834601L;
    
    public WriteRedisConnectionException(final String msg) {
        super(msg);
    }
    
    public WriteRedisConnectionException(final String msg, final Throwable e) {
        super(msg, e);
    }
}
