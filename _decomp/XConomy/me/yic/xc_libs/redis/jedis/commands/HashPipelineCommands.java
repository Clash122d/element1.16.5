// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.Set;
import java.util.List;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.Response;

public interface HashPipelineCommands
{
    Response<Long> hset(final String p0, final String p1, final String p2);
    
    Response<Long> hset(final String p0, final Map<String, String> p1);
    
    Response<String> hget(final String p0, final String p1);
    
    Response<Long> hsetnx(final String p0, final String p1, final String p2);
    
    Response<String> hmset(final String p0, final Map<String, String> p1);
    
    Response<List<String>> hmget(final String p0, final String... p1);
    
    Response<Long> hincrBy(final String p0, final String p1, final long p2);
    
    Response<Double> hincrByFloat(final String p0, final String p1, final double p2);
    
    Response<Boolean> hexists(final String p0, final String p1);
    
    Response<Long> hdel(final String p0, final String... p1);
    
    Response<Long> hlen(final String p0);
    
    Response<Set<String>> hkeys(final String p0);
    
    Response<List<String>> hvals(final String p0);
    
    Response<Map<String, String>> hgetAll(final String p0);
    
    Response<String> hrandfield(final String p0);
    
    Response<List<String>> hrandfield(final String p0, final long p1);
    
    Response<Map<String, String>> hrandfieldWithValues(final String p0, final long p1);
    
    default Response<ScanResult<Map.Entry<String, String>>> hscan(final String key, final String cursor) {
        return this.hscan(key, cursor, new ScanParams());
    }
    
    Response<ScanResult<Map.Entry<String, String>>> hscan(final String p0, final String p1, final ScanParams p2);
    
    Response<Long> hstrlen(final String p0, final String p1);
}
