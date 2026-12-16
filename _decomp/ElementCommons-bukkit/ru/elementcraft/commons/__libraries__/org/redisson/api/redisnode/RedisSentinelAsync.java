// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.redisnode;

import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.misc.RedisURI;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;

public interface RedisSentinelAsync extends RedisNodeAsync
{
    RFuture<RedisURI> getMasterAddrAsync(final String p0);
    
    RFuture<List<Map<String, String>>> getSentinelsAsync(final String p0);
    
    RFuture<List<Map<String, String>>> getMastersAsync();
    
    RFuture<List<Map<String, String>>> getSlavesAsync(final String p0);
    
    RFuture<Map<String, String>> getMasterAsync(final String p0);
    
    RFuture<Void> failoverAsync(final String p0);
}
