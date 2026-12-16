// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import java.util.List;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.Response;

public interface RedisTimeSeriesPipelineCommands
{
    Response<String> tsCreate(final String p0);
    
    Response<String> tsCreate(final String p0, final TSCreateParams p1);
    
    Response<Long> tsDel(final String p0, final long p1, final long p2);
    
    Response<String> tsAlter(final String p0, final TSAlterParams p1);
    
    Response<Long> tsAdd(final String p0, final double p1);
    
    Response<Long> tsAdd(final String p0, final long p1, final double p2);
    
    Response<Long> tsAdd(final String p0, final long p1, final double p2, final TSCreateParams p3);
    
    Response<List<Long>> tsMAdd(final Map.Entry<String, TSElement>... p0);
    
    Response<Long> tsIncrBy(final String p0, final double p1);
    
    Response<Long> tsIncrBy(final String p0, final double p1, final long p2);
    
    Response<Long> tsDecrBy(final String p0, final double p1);
    
    Response<Long> tsDecrBy(final String p0, final double p1, final long p2);
    
    Response<List<TSElement>> tsRange(final String p0, final long p1, final long p2);
    
    Response<List<TSElement>> tsRange(final String p0, final TSRangeParams p1);
    
    Response<List<TSElement>> tsRevRange(final String p0, final long p1, final long p2);
    
    Response<List<TSElement>> tsRevRange(final String p0, final TSRangeParams p1);
    
    Response<List<TSKeyedElements>> tsMRange(final long p0, final long p1, final String... p2);
    
    Response<List<TSKeyedElements>> tsMRange(final TSMRangeParams p0);
    
    Response<List<TSKeyedElements>> tsMRevRange(final long p0, final long p1, final String... p2);
    
    Response<List<TSKeyedElements>> tsMRevRange(final TSMRangeParams p0);
    
    Response<TSElement> tsGet(final String p0);
    
    Response<TSElement> tsGet(final String p0, final TSGetParams p1);
    
    Response<List<TSKeyValue<TSElement>>> tsMGet(final TSMGetParams p0, final String... p1);
    
    Response<String> tsCreateRule(final String p0, final String p1, final AggregationType p2, final long p3);
    
    Response<String> tsCreateRule(final String p0, final String p1, final AggregationType p2, final long p3, final long p4);
    
    Response<String> tsDeleteRule(final String p0, final String p1);
    
    Response<List<String>> tsQueryIndex(final String... p0);
}
