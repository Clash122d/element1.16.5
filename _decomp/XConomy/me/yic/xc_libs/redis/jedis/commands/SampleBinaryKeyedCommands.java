// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.List;

public interface SampleBinaryKeyedCommands
{
    long waitReplicas(final byte[] p0, final int p1, final long p2);
    
    Object eval(final byte[] p0, final byte[] p1);
    
    Object evalsha(final byte[] p0, final byte[] p1);
    
    Boolean scriptExists(final byte[] p0, final byte[] p1);
    
    List<Boolean> scriptExists(final byte[] p0, final byte[]... p1);
    
    byte[] scriptLoad(final byte[] p0, final byte[] p1);
    
    String scriptFlush(final byte[] p0);
    
    String scriptFlush(final byte[] p0, final FlushMode p1);
    
    String scriptKill(final byte[] p0);
}
