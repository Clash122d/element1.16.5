// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.List;

public interface FunctionBinaryCommands
{
    Object fcall(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Object fcallReadonly(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    String functionDelete(final byte[] p0);
    
    byte[] functionDump();
    
    String functionFlush();
    
    String functionFlush(final FlushMode p0);
    
    String functionKill();
    
    List<Object> functionListBinary();
    
    List<Object> functionList(final byte[] p0);
    
    List<Object> functionListWithCodeBinary();
    
    List<Object> functionListWithCode(final byte[] p0);
    
    String functionLoad(final byte[] p0);
    
    String functionLoadReplace(final byte[] p0);
    
    String functionRestore(final byte[] p0);
    
    String functionRestore(final byte[] p0, final FunctionRestorePolicy p1);
    
    Object functionStatsBinary();
}
