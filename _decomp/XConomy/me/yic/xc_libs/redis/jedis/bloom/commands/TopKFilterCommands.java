// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.Map;
import java.util.List;

public interface TopKFilterCommands
{
    String topkReserve(final String p0, final long p1);
    
    String topkReserve(final String p0, final long p1, final long p2, final long p3, final double p4);
    
    List<String> topkAdd(final String p0, final String... p1);
    
    List<String> topkIncrBy(final String p0, final Map<String, Long> p1);
    
    List<Boolean> topkQuery(final String p0, final String... p1);
    
    @Deprecated
    List<Long> topkCount(final String p0, final String... p1);
    
    List<String> topkList(final String p0);
    
    Map<String, Object> topkInfo(final String p0);
}
