// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.Module;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.FailoverParams;

public interface GenericControlCommands extends ConfigCommands, ScriptingControlCommands, SlowlogCommands
{
    String failover();
    
    String failover(final FailoverParams p0);
    
    String failoverAbort();
    
    List<Module> moduleList();
}
