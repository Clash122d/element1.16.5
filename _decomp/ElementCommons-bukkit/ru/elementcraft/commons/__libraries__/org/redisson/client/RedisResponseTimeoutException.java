// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class RedisResponseTimeoutException extends RedisTimeoutException
{
    private static final long serialVersionUID = 2829224148153662863L;
    
    public RedisResponseTimeoutException(final String message) {
        super(message);
    }
}
