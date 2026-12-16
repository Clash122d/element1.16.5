// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.Module;
import java.util.List;

public interface ModuleCommands
{
    String moduleLoad(final String p0);
    
    String moduleLoad(final String p0, final String... p1);
    
    String moduleUnload(final String p0);
    
    List<Module> moduleList();
}
