// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.List;

public interface SampleKeyedCommands
{
    long waitReplicas(final String p0, final int p1, final long p2);
    
    Object eval(final String p0, final String p1);
    
    Object evalsha(final String p0, final String p1);
    
    Boolean scriptExists(final String p0, final String p1);
    
    List<Boolean> scriptExists(final String p0, final String... p1);
    
    String scriptLoad(final String p0, final String p1);
    
    String scriptFlush(final String p0);
    
    String scriptFlush(final String p0, final FlushMode p1);
    
    String scriptKill(final String p0);
}
