// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class RedisTimeoutException extends RedisException
{
    private static final long serialVersionUID = -8418769175260962404L;
    
    public RedisTimeoutException() {
    }
    
    public RedisTimeoutException(final String message) {
        super(message);
    }
}
