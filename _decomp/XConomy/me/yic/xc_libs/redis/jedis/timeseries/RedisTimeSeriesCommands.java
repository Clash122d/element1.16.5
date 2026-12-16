// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import java.util.List;
import java.util.Map;

public interface RedisTimeSeriesCommands
{
    String tsCreate(final String p0);
    
    String tsCreate(final String p0, final TSCreateParams p1);
    
    long tsDel(final String p0, final long p1, final long p2);
    
    String tsAlter(final String p0, final TSAlterParams p1);
    
    long tsAdd(final String p0, final double p1);
    
    long tsAdd(final String p0, final long p1, final double p2);
    
    long tsAdd(final String p0, final long p1, final double p2, final TSCreateParams p3);
    
    List<Long> tsMAdd(final Map.Entry<String, TSElement>... p0);
    
    long tsIncrBy(final String p0, final double p1);
    
    long tsIncrBy(final String p0, final double p1, final long p2);
    
    long tsDecrBy(final String p0, final double p1);
    
    long tsDecrBy(final String p0, final double p1, final long p2);
    
    List<TSElement> tsRange(final String p0, final long p1, final long p2);
    
    List<TSElement> tsRange(final String p0, final TSRangeParams p1);
    
    List<TSElement> tsRevRange(final String p0, final long p1, final long p2);
    
    List<TSElement> tsRevRange(final String p0, final TSRangeParams p1);
    
    List<TSKeyedElements> tsMRange(final long p0, final long p1, final String... p2);
    
    List<TSKeyedElements> tsMRange(final TSMRangeParams p0);
    
    List<TSKeyedElements> tsMRevRange(final long p0, final long p1, final String... p2);
    
    List<TSKeyedElements> tsMRevRange(final TSMRangeParams p0);
    
    TSElement tsGet(final String p0);
    
    TSElement tsGet(final String p0, final TSGetParams p1);
    
    List<TSKeyValue<TSElement>> tsMGet(final TSMGetParams p0, final String... p1);
    
    String tsCreateRule(final String p0, final String p1, final AggregationType p2, final long p3);
    
    String tsCreateRule(final String p0, final String p1, final AggregationType p2, final long p3, final long p4);
    
    String tsDeleteRule(final String p0, final String p1);
    
    List<String> tsQueryIndex(final String... p0);
    
    TSInfo tsInfo(final String p0);
    
    TSInfo tsInfoDebug(final String p0);
}
