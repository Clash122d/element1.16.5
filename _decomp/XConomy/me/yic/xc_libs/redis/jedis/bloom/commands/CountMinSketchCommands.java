// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.List;
import java.util.Map;
import java.util.Collections;

public interface CountMinSketchCommands
{
    String cmsInitByDim(final String p0, final long p1, final long p2);
    
    String cmsInitByProb(final String p0, final double p1, final double p2);
    
    default long cmsIncrBy(final String key, final String item, final long increment) {
        return this.cmsIncrBy(key, Collections.singletonMap(item, increment)).get(0);
    }
    
    List<Long> cmsIncrBy(final String p0, final Map<String, Long> p1);
    
    List<Long> cmsQuery(final String p0, final String... p1);
    
    String cmsMerge(final String p0, final String... p1);
    
    String cmsMerge(final String p0, final Map<String, Long> p1);
    
    Map<String, Object> cmsInfo(final String p0);
}
