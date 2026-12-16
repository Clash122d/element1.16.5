// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisException;

public class RedissonShutdownException extends RedisException
{
    private static final long serialVersionUID = -2694051226420789395L;
    
    public RedissonShutdownException(final String message) {
        super(message);
    }
}
