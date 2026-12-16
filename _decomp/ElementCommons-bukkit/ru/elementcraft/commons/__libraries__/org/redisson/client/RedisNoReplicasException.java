// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

public class RedisNoReplicasException extends RedisRetryException
{
    private static final long serialVersionUID = -5658453331593029252L;
    
    public RedisNoReplicasException(final String message) {
        super(message);
    }
}
