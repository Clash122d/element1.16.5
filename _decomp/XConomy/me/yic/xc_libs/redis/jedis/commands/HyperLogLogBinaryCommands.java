// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

public interface HyperLogLogBinaryCommands
{
    long pfadd(final byte[] p0, final byte[]... p1);
    
    String pfmerge(final byte[] p0, final byte[]... p1);
    
    long pfcount(final byte[] p0);
    
    long pfcount(final byte[]... p0);
}
