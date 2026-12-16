// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.List;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.Response;

public interface CountMinSketchPipelineCommands
{
    Response<String> cmsInitByDim(final String p0, final long p1, final long p2);
    
    Response<String> cmsInitByProb(final String p0, final double p1, final double p2);
    
    Response<List<Long>> cmsIncrBy(final String p0, final Map<String, Long> p1);
    
    Response<List<Long>> cmsQuery(final String p0, final String... p1);
    
    Response<String> cmsMerge(final String p0, final String... p1);
    
    Response<String> cmsMerge(final String p0, final Map<String, Long> p1);
    
    Response<Map<String, Object>> cmsInfo(final String p0);
}
