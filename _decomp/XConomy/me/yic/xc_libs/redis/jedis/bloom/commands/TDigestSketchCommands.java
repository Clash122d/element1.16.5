// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.List;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.bloom.TDigestMergeParams;

public interface TDigestSketchCommands
{
    String tdigestCreate(final String p0);
    
    String tdigestCreate(final String p0, final int p1);
    
    String tdigestReset(final String p0);
    
    String tdigestMerge(final String p0, final String... p1);
    
    String tdigestMerge(final TDigestMergeParams p0, final String p1, final String... p2);
    
    Map<String, Object> tdigestInfo(final String p0);
    
    String tdigestAdd(final String p0, final double... p1);
    
    List<Double> tdigestCDF(final String p0, final double... p1);
    
    List<Double> tdigestQuantile(final String p0, final double... p1);
    
    double tdigestMin(final String p0);
    
    double tdigestMax(final String p0);
    
    double tdigestTrimmedMean(final String p0, final double p1, final double p2);
    
    List<Long> tdigestRank(final String p0, final double... p1);
    
    List<Long> tdigestRevRank(final String p0, final double... p1);
    
    List<Double> tdigestByRank(final String p0, final long... p1);
    
    List<Double> tdigestByRevRank(final String p0, final long... p1);
}
