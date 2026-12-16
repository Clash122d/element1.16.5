// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.Response;

public interface HyperLogLogPipelineCommands
{
    Response<Long> pfadd(final String p0, final String... p1);
    
    Response<String> pfmerge(final String p0, final String... p1);
    
    Response<Long> pfcount(final String p0);
    
    Response<Long> pfcount(final String... p0);
}
