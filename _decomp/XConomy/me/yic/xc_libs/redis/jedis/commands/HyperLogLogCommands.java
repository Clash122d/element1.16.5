// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

public interface HyperLogLogCommands
{
    long pfadd(final String p0, final String... p1);
    
    String pfmerge(final String p0, final String... p1);
    
    long pfcount(final String p0);
    
    long pfcount(final String... p0);
}
