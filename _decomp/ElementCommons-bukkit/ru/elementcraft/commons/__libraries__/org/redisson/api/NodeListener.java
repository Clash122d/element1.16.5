// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;

public interface NodeListener
{
    void onConnect(final RedisClient p0);
    
    void onDisconnect(final RedisClient p0);
}
