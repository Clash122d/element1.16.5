// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.List;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.Response;

public interface SetPipelineCommands
{
    Response<Long> sadd(final String p0, final String... p1);
    
    Response<Set<String>> smembers(final String p0);
    
    Response<Long> srem(final String p0, final String... p1);
    
    Response<String> spop(final String p0);
    
    Response<Set<String>> spop(final String p0, final long p1);
    
    Response<Long> scard(final String p0);
    
    Response<Boolean> sismember(final String p0, final String p1);
    
    Response<List<Boolean>> smismember(final String p0, final String... p1);
    
    Response<String> srandmember(final String p0);
    
    Response<List<String>> srandmember(final String p0, final int p1);
    
    default Response<ScanResult<String>> sscan(final String key, final String cursor) {
        return this.sscan(key, cursor, new ScanParams());
    }
    
    Response<ScanResult<String>> sscan(final String p0, final String p1, final ScanParams p2);
    
    Response<Set<String>> sdiff(final String... p0);
    
    Response<Long> sdiffstore(final String p0, final String... p1);
    
    Response<Set<String>> sinter(final String... p0);
    
    Response<Long> sinterstore(final String p0, final String... p1);
    
    Response<Long> sintercard(final String... p0);
    
    Response<Long> sintercard(final int p0, final String... p1);
    
    Response<Set<String>> sunion(final String... p0);
    
    Response<Long> sunionstore(final String p0, final String... p1);
    
    Response<Long> smove(final String p0, final String p1, final String p2);
}
