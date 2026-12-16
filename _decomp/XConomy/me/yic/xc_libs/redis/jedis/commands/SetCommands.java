// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.ScanParams;
import me.yic.xc_libs.redis.jedis.resps.ScanResult;
import java.util.List;
import java.util.Set;

public interface SetCommands
{
    long sadd(final String p0, final String... p1);
    
    Set<String> smembers(final String p0);
    
    long srem(final String p0, final String... p1);
    
    String spop(final String p0);
    
    Set<String> spop(final String p0, final long p1);
    
    long scard(final String p0);
    
    boolean sismember(final String p0, final String p1);
    
    List<Boolean> smismember(final String p0, final String... p1);
    
    String srandmember(final String p0);
    
    List<String> srandmember(final String p0, final int p1);
    
    default ScanResult<String> sscan(final String key, final String cursor) {
        return this.sscan(key, cursor, new ScanParams());
    }
    
    ScanResult<String> sscan(final String p0, final String p1, final ScanParams p2);
    
    Set<String> sdiff(final String... p0);
    
    long sdiffstore(final String p0, final String... p1);
    
    Set<String> sinter(final String... p0);
    
    long sinterstore(final String p0, final String... p1);
    
    long sintercard(final String... p0);
    
    long sintercard(final int p0, final String... p1);
    
    Set<String> sunion(final String... p0);
    
    long sunionstore(final String p0, final String... p1);
    
    long smove(final String p0, final String p1, final String p2);
}
