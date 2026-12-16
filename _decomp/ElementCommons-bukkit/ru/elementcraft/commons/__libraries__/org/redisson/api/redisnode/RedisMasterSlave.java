// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.Collection;

public interface RedisMasterSlave extends BaseRedisNodes
{
    RedisMaster getMaster();
    
    RedisMaster getMaster(final String p0);
    
    Collection<RedisSlave> getSlaves();
    
    RedisSlave getSlave(final String p0);
}
