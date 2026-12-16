// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.resps.FunctionStats;
import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.resps.LibraryInfo;
import me.yic.xc_libs.redis.jedis.args.FlushMode;
import me.yic.xc_libs.redis.jedis.Response;
import java.util.List;

public interface FunctionPipelineCommands
{
    Response<Object> fcall(final String p0, final List<String> p1, final List<String> p2);
    
    Response<Object> fcallReadonly(final String p0, final List<String> p1, final List<String> p2);
    
    Response<String> functionDelete(final String p0);
    
    Response<byte[]> functionDump();
    
    Response<String> functionFlush();
    
    Response<String> functionFlush(final FlushMode p0);
    
    Response<String> functionKill();
    
    Response<List<LibraryInfo>> functionList();
    
    Response<List<LibraryInfo>> functionList(final String p0);
    
    Response<List<LibraryInfo>> functionListWithCode();
    
    Response<List<LibraryInfo>> functionListWithCode(final String p0);
    
    Response<String> functionLoad(final String p0);
    
    Response<String> functionLoadReplace(final String p0);
    
    Response<String> functionRestore(final byte[] p0);
    
    Response<String> functionRestore(final byte[] p0, final FunctionRestorePolicy p1);
    
    Response<FunctionStats> functionStats();
}
