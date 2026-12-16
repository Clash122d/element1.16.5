// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.Set;
import java.util.List;
import java.util.Map;

public interface HashBinaryCommands
{
    long hset(final byte[] p0, final byte[] p1, final byte[] p2);
    
    long hset(final byte[] p0, final Map<byte[], byte[]> p1);
    
    byte[] hget(final byte[] p0, final byte[] p1);
    
    long hsetnx(final byte[] p0, final byte[] p1, final byte[] p2);
    
    String hmset(final byte[] p0, final Map<byte[], byte[]> p1);
    
    List<byte[]> hmget(final byte[] p0, final byte[]... p1);
    
    long hincrBy(final byte[] p0, final byte[] p1, final long p2);
    
    double hincrByFloat(final byte[] p0, final byte[] p1, final double p2);
    
    boolean hexists(final byte[] p0, final byte[] p1);
    
    long hdel(final byte[] p0, final byte[]... p1);
    
    long hlen(final byte[] p0);
    
    Set<byte[]> hkeys(final byte[] p0);
    
    List<byte[]> hvals(final byte[] p0);
    
    Map<byte[], byte[]> hgetAll(final byte[] p0);
    
    byte[] hrandfield(final byte[] p0);
    
    List<byte[]> hrandfield(final byte[] p0, final long p1);
    
    Map<byte[], byte[]> hrandfieldWithValues(final byte[] p0, final long p1);
    
    default ScanResult<Map.Entry<byte[], byte[]>> hscan(final byte[] key, final byte[] cursor) {
        return this.hscan(key, cursor, new ScanParams());
    }
    
    ScanResult<Map.Entry<byte[], byte[]>> hscan(final byte[] p0, final byte[] p1, final ScanParams p2);
    
    long hstrlen(final byte[] p0, final byte[] p1);
}
