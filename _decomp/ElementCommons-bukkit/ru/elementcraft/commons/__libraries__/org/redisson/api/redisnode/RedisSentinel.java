// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;

public interface RedisSentinel extends RedisNode, RedisSentinelAsync
{
    RedisURI getMasterAddr(final String p0);
    
    List<Map<String, String>> getSentinels(final String p0);
    
    List<Map<String, String>> getMasters();
    
    List<Map<String, String>> getSlaves(final String p0);
    
    Map<String, String> getMaster(final String p0);
    
    void failover(final String p0);
}
