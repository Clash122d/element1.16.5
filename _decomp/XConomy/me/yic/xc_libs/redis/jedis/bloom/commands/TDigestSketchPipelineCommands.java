// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.List;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.bloom.TDigestMergeParams;
import me.yic.xc_libs.redis.jedis.Response;

public interface TDigestSketchPipelineCommands
{
    Response<String> tdigestCreate(final String p0);
    
    Response<String> tdigestCreate(final String p0, final int p1);
    
    Response<String> tdigestReset(final String p0);
    
    Response<String> tdigestMerge(final String p0, final String... p1);
    
    Response<String> tdigestMerge(final TDigestMergeParams p0, final String p1, final String... p2);
    
    Response<Map<String, Object>> tdigestInfo(final String p0);
    
    Response<String> tdigestAdd(final String p0, final double... p1);
    
    Response<List<Double>> tdigestCDF(final String p0, final double... p1);
    
    Response<List<Double>> tdigestQuantile(final String p0, final double... p1);
    
    Response<Double> tdigestMin(final String p0);
    
    Response<Double> tdigestMax(final String p0);
    
    Response<Double> tdigestTrimmedMean(final String p0, final double p1, final double p2);
    
    Response<List<Long>> tdigestRank(final String p0, final double... p1);
    
    Response<List<Long>> tdigestRevRank(final String p0, final double... p1);
    
    Response<List<Double>> tdigestByRank(final String p0, final long... p1);
    
    Response<List<Double>> tdigestByRevRank(final String p0, final long... p1);
}
