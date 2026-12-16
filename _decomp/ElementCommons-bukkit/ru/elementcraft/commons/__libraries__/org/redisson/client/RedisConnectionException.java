// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class RedisConnectionException extends RedisException
{
    private static final long serialVersionUID = -4756928186967834601L;
    
    public RedisConnectionException(final Throwable cause) {
        super(cause);
    }
    
    public RedisConnectionException(final String msg) {
        super(msg);
    }
    
    public RedisConnectionException(final String msg, final Throwable e) {
        super(msg, e);
    }
}
