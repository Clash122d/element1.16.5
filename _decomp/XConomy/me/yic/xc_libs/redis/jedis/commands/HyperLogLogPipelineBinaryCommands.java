// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.Response;

public interface HyperLogLogPipelineBinaryCommands
{
    Response<Long> pfadd(final byte[] p0, final byte[]... p1);
    
    Response<String> pfmerge(final byte[] p0, final byte[]... p1);
    
    Response<Long> pfcount(final byte[] p0);
    
    Response<Long> pfcount(final byte[]... p0);
}
