// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.bloom.CFInsertParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.bloom.CFReserveParams;

public interface CuckooFilterCommands
{
    String cfReserve(final String p0, final long p1);
    
    String cfReserve(final String p0, final long p1, final CFReserveParams p2);
    
    boolean cfAdd(final String p0, final String p1);
    
    boolean cfAddNx(final String p0, final String p1);
    
    List<Boolean> cfInsert(final String p0, final String... p1);
    
    List<Boolean> cfInsert(final String p0, final CFInsertParams p1, final String... p2);
    
    List<Boolean> cfInsertNx(final String p0, final String... p1);
    
    List<Boolean> cfInsertNx(final String p0, final CFInsertParams p1, final String... p2);
    
    boolean cfExists(final String p0, final String p1);
    
    List<Boolean> cfMExists(final String p0, final String... p1);
    
    boolean cfDel(final String p0, final String p1);
    
    long cfCount(final String p0, final String p1);
    
    Map.Entry<Long, byte[]> cfScanDump(final String p0, final long p1);
    
    String cfLoadChunk(final String p0, final long p1, final byte[] p2);
    
    Map<String, Object> cfInfo(final String p0);
}
