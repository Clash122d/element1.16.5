// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.List;
import java.util.Set;

public interface SetBinaryCommands
{
    long sadd(final byte[] p0, final byte[]... p1);
    
    Set<byte[]> smembers(final byte[] p0);
    
    long srem(final byte[] p0, final byte[]... p1);
    
    byte[] spop(final byte[] p0);
    
    Set<byte[]> spop(final byte[] p0, final long p1);
    
    long scard(final byte[] p0);
    
    boolean sismember(final byte[] p0, final byte[] p1);
    
    List<Boolean> smismember(final byte[] p0, final byte[]... p1);
    
    byte[] srandmember(final byte[] p0);
    
    List<byte[]> srandmember(final byte[] p0, final int p1);
    
    default ScanResult<byte[]> sscan(final byte[] key, final byte[] cursor) {
        return this.sscan(key, cursor, new ScanParams());
    }
    
    ScanResult<byte[]> sscan(final byte[] p0, final byte[] p1, final ScanParams p2);
    
    Set<byte[]> sdiff(final byte[]... p0);
    
    long sdiffstore(final byte[] p0, final byte[]... p1);
    
    Set<byte[]> sinter(final byte[]... p0);
    
    long sinterstore(final byte[] p0, final byte[]... p1);
    
    long sintercard(final byte[]... p0);
    
    long sintercard(final int p0, final byte[]... p1);
    
    Set<byte[]> sunion(final byte[]... p0);
    
    long sunionstore(final byte[] p0, final byte[]... p1);
    
    long smove(final byte[] p0, final byte[] p1, final byte[] p2);
}
