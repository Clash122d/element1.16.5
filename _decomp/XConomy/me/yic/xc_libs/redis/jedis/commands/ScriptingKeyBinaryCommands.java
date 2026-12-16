// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.List;

public interface ScriptingKeyBinaryCommands
{
    Object eval(final byte[] p0);
    
    Object eval(final byte[] p0, final int p1, final byte[]... p2);
    
    Object eval(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Object evalReadonly(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Object evalsha(final byte[] p0);
    
    Object evalsha(final byte[] p0, final int p1, final byte[]... p2);
    
    Object evalsha(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Object evalshaReadonly(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
}
