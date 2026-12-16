// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.List;

public interface ScriptingKeyCommands
{
    Object eval(final String p0);
    
    Object eval(final String p0, final int p1, final String... p2);
    
    Object eval(final String p0, final List<String> p1, final List<String> p2);
    
    Object evalReadonly(final String p0, final List<String> p1, final List<String> p2);
    
    Object evalsha(final String p0);
    
    Object evalsha(final String p0, final int p1, final String... p2);
    
    Object evalsha(final String p0, final List<String> p1, final List<String> p2);
    
    Object evalshaReadonly(final String p0, final List<String> p1, final List<String> p2);
}
