// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;

public interface ScriptingKeyPipelineBinaryCommands
{
    Response<Object> eval(final byte[] p0);
    
    Response<Object> eval(final byte[] p0, final int p1, final byte[]... p2);
    
    Response<Object> eval(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Response<Object> evalReadonly(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Response<Object> evalsha(final byte[] p0);
    
    Response<Object> evalsha(final byte[] p0, final int p1, final byte[]... p2);
    
    Response<Object> evalsha(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Response<Object> evalshaReadonly(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
}
