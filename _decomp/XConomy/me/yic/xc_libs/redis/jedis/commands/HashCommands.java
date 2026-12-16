// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.Set;
import java.util.List;
import java.util.Map;

public interface HashCommands
{
    long hset(final String p0, final String p1, final String p2);
    
    long hset(final String p0, final Map<String, String> p1);
    
    String hget(final String p0, final String p1);
    
    long hsetnx(final String p0, final String p1, final String p2);
    
    String hmset(final String p0, final Map<String, String> p1);
    
    List<String> hmget(final String p0, final String... p1);
    
    long hincrBy(final String p0, final String p1, final long p2);
    
    double hincrByFloat(final String p0, final String p1, final double p2);
    
    boolean hexists(final String p0, final String p1);
    
    long hdel(final String p0, final String... p1);
    
    long hlen(final String p0);
    
    Set<String> hkeys(final String p0);
    
    List<String> hvals(final String p0);
    
    Map<String, String> hgetAll(final String p0);
    
    String hrandfield(final String p0);
    
    List<String> hrandfield(final String p0, final long p1);
    
    Map<String, String> hrandfieldWithValues(final String p0, final long p1);
    
    default ScanResult<Map.Entry<String, String>> hscan(final String key, final String cursor) {
        return this.hscan(key, cursor, new ScanParams());
    }
    
    ScanResult<Map.Entry<String, String>> hscan(final String p0, final String p1, final ScanParams p2);
    
    long hstrlen(final String p0, final String p1);
}
