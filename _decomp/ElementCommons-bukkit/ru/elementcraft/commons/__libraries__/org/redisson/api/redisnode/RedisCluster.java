// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.Collection;

public interface RedisCluster extends BaseRedisNodes
{
    Collection<RedisClusterMaster> getMasters();
    
    RedisClusterMaster getMaster(final String p0);
    
    Collection<RedisClusterSlave> getSlaves();
    
    RedisClusterSlave getSlave(final String p0);
}
