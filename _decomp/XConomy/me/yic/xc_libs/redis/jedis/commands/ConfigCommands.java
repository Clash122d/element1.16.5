// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.List;

public interface ConfigCommands
{
    List<String> configGet(final String p0);
    
    List<String> configGet(final String... p0);
    
    List<byte[]> configGet(final byte[] p0);
    
    List<byte[]> configGet(final byte[]... p0);
    
    String configSet(final String p0, final String p1);
    
    String configSet(final String... p0);
    
    String configSet(final byte[] p0, final byte[] p1);
    
    String configSet(final byte[]... p0);
    
    String configResetStat();
    
    String configRewrite();
}
