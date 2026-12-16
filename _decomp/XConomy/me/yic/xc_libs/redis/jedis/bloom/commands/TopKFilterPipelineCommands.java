// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.Map;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface TopKFilterPipelineCommands
{
    Response<String> topkReserve(final String p0, final long p1);
    
    Response<String> topkReserve(final String p0, final long p1, final long p2, final long p3, final double p4);
    
    Response<List<String>> topkAdd(final String p0, final String... p1);
    
    Response<List<String>> topkIncrBy(final String p0, final Map<String, Long> p1);
    
    Response<List<Boolean>> topkQuery(final String p0, final String... p1);
    
    @Deprecated
    Response<List<Long>> topkCount(final String p0, final String... p1);
    
    Response<List<String>> topkList(final String p0);
    
    Response<Map<String, Object>> topkInfo(final String p0);
}
