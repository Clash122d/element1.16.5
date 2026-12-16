// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class RedisException extends RuntimeException
{
    private static final long serialVersionUID = 3389820652701696154L;
    
    public RedisException() {
    }
    
    public RedisException(final Throwable cause) {
        super(cause);
    }
    
    public RedisException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public RedisException(final String message) {
        super(message);
    }
}
