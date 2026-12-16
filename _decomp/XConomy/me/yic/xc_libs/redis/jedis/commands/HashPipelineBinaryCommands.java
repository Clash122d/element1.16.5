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

public interface HashPipelineBinaryCommands
{
    Response<Long> hset(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<Long> hset(final byte[] p0, final Map<byte[], byte[]> p1);
    
    Response<byte[]> hget(final byte[] p0, final byte[] p1);
    
    Response<Long> hsetnx(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<String> hmset(final byte[] p0, final Map<byte[], byte[]> p1);
    
    Response<List<byte[]>> hmget(final byte[] p0, final byte[]... p1);
    
    Response<Long> hincrBy(final byte[] p0, final byte[] p1, final long p2);
    
    Response<Double> hincrByFloat(final byte[] p0, final byte[] p1, final double p2);
    
    Response<Boolean> hexists(final byte[] p0, final byte[] p1);
    
    Response<Long> hdel(final byte[] p0, final byte[]... p1);
    
    Response<Long> hlen(final byte[] p0);
    
    Response<Set<byte[]>> hkeys(final byte[] p0);
    
    Response<List<byte[]>> hvals(final byte[] p0);
    
    Response<Map<byte[], byte[]>> hgetAll(final byte[] p0);
    
    Response<byte[]> hrandfield(final byte[] p0);
    
    Response<List<byte[]>> hrandfield(final byte[] p0, final long p1);
    
    Response<Map<byte[], byte[]>> hrandfieldWithValues(final byte[] p0, final long p1);
    
    default Response<ScanResult<Map.Entry<byte[], byte[]>>> hscan(final byte[] key, final byte[] cursor) {
        return this.hscan(key, cursor, new ScanParams());
    }
    
    Response<ScanResult<Map.Entry<byte[], byte[]>>> hscan(final byte[] p0, final byte[] p1, final ScanParams p2);
    
    Response<Long> hstrlen(final byte[] p0, final byte[] p1);
}
