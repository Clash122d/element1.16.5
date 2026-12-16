// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.bloom.BFInsertParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.bloom.BFReserveParams;

public interface BloomFilterCommands
{
    String bfReserve(final String p0, final double p1, final long p2);
    
    String bfReserve(final String p0, final double p1, final long p2, final BFReserveParams p3);
    
    boolean bfAdd(final String p0, final String p1);
    
    List<Boolean> bfMAdd(final String p0, final String... p1);
    
    List<Boolean> bfInsert(final String p0, final String... p1);
    
    List<Boolean> bfInsert(final String p0, final BFInsertParams p1, final String... p2);
    
    boolean bfExists(final String p0, final String p1);
    
    List<Boolean> bfMExists(final String p0, final String... p1);
    
    Map.Entry<Long, byte[]> bfScanDump(final String p0, final long p1);
    
    String bfLoadChunk(final String p0, final long p1, final byte[] p2);
    
    Map<String, Object> bfInfo(final String p0);
}
