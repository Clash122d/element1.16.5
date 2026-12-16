// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.List;
import java.util.Set;
import me.yic.xc_libs.redis.jedis.Response;

public interface SetPipelineBinaryCommands
{
    Response<Long> sadd(final byte[] p0, final byte[]... p1);
    
    Response<Set<byte[]>> smembers(final byte[] p0);
    
    Response<Long> srem(final byte[] p0, final byte[]... p1);
    
    Response<byte[]> spop(final byte[] p0);
    
    Response<Set<byte[]>> spop(final byte[] p0, final long p1);
    
    Response<Long> scard(final byte[] p0);
    
    Response<Boolean> sismember(final byte[] p0, final byte[] p1);
    
    Response<List<Boolean>> smismember(final byte[] p0, final byte[]... p1);
    
    Response<byte[]> srandmember(final byte[] p0);
    
    Response<List<byte[]>> srandmember(final byte[] p0, final int p1);
    
    default Response<ScanResult<byte[]>> sscan(final byte[] key, final byte[] cursor) {
        return this.sscan(key, cursor, new ScanParams());
    }
    
    Response<ScanResult<byte[]>> sscan(final byte[] p0, final byte[] p1, final ScanParams p2);
    
    Response<Set<byte[]>> sdiff(final byte[]... p0);
    
    Response<Long> sdiffstore(final byte[] p0, final byte[]... p1);
    
    Response<Set<byte[]>> sinter(final byte[]... p0);
    
    Response<Long> sinterstore(final byte[] p0, final byte[]... p1);
    
    Response<Long> sintercard(final byte[]... p0);
    
    Response<Long> sintercard(final int p0, final byte[]... p1);
    
    Response<Set<byte[]>> sunion(final byte[]... p0);
    
    Response<Long> sunionstore(final byte[] p0, final byte[]... p1);
    
    Response<Long> smove(final byte[] p0, final byte[] p1, final byte[] p2);
}
