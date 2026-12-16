// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.List;

public interface ScriptingControlCommands
{
    Boolean scriptExists(final String p0);
    
    List<Boolean> scriptExists(final String... p0);
    
    Boolean scriptExists(final byte[] p0);
    
    List<Boolean> scriptExists(final byte[]... p0);
    
    String scriptLoad(final String p0);
    
    byte[] scriptLoad(final byte[] p0);
    
    String scriptFlush();
    
    String scriptFlush(final FlushMode p0);
    
    String scriptKill();
}
