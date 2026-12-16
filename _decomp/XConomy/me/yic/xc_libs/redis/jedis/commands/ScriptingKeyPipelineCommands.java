// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface ScriptingKeyPipelineCommands
{
    Response<Object> eval(final String p0);
    
    Response<Object> eval(final String p0, final int p1, final String... p2);
    
    Response<Object> eval(final String p0, final List<String> p1, final List<String> p2);
    
    Response<Object> evalReadonly(final String p0, final List<String> p1, final List<String> p2);
    
    Response<Object> evalsha(final String p0);
    
    Response<Object> evalsha(final String p0, final int p1, final String... p2);
    
    Response<Object> evalsha(final String p0, final List<String> p1, final List<String> p2);
    
    Response<Object> evalshaReadonly(final String p0, final List<String> p1, final List<String> p2);
}
