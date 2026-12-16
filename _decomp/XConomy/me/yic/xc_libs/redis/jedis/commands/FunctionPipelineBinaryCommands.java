// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.args.FlushMode;
import me.yic.xc_libs.redis.jedis.Response;
import java.util.List;

public interface FunctionPipelineBinaryCommands
{
    Response<Object> fcall(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Response<Object> fcallReadonly(final byte[] p0, final List<byte[]> p1, final List<byte[]> p2);
    
    Response<String> functionDelete(final byte[] p0);
    
    Response<byte[]> functionDump();
    
    Response<String> functionFlush();
    
    Response<String> functionFlush(final FlushMode p0);
    
    Response<String> functionKill();
    
    Response<List<Object>> functionListBinary();
    
    Response<List<Object>> functionList(final byte[] p0);
    
    Response<List<Object>> functionListWithCodeBinary();
    
    Response<List<Object>> functionListWithCode(final byte[] p0);
    
    Response<String> functionLoad(final byte[] p0);
    
    Response<String> functionLoadReplace(final byte[] p0);
    
    Response<String> functionRestore(final byte[] p0);
    
    Response<String> functionRestore(final byte[] p0, final FunctionRestorePolicy p1);
    
    Response<Object> functionStatsBinary();
}
