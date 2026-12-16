// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.resps.Slowlog;
import java.util.List;

public interface SlowlogCommands
{
    String slowlogReset();
    
    long slowlogLen();
    
    List<Slowlog> slowlogGet();
    
    List<Object> slowlogGetBinary();
    
    List<Slowlog> slowlogGet(final long p0);
    
    List<Object> slowlogGetBinary(final long p0);
}
