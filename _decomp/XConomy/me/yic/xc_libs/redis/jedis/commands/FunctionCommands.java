// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.resps.FunctionStats;
import me.yic.xc_libs.redis.jedis.args.FunctionRestorePolicy;
import me.yic.xc_libs.redis.jedis.resps.LibraryInfo;
import me.yic.xc_libs.redis.jedis.args.FlushMode;
import java.util.List;

public interface FunctionCommands
{
    Object fcall(final String p0, final List<String> p1, final List<String> p2);
    
    Object fcallReadonly(final String p0, final List<String> p1, final List<String> p2);
    
    String functionDelete(final String p0);
    
    byte[] functionDump();
    
    String functionFlush();
    
    String functionFlush(final FlushMode p0);
    
    String functionKill();
    
    List<LibraryInfo> functionList();
    
    List<LibraryInfo> functionList(final String p0);
    
    List<LibraryInfo> functionListWithCode();
    
    List<LibraryInfo> functionListWithCode(final String p0);
    
    String functionLoad(final String p0);
    
    String functionLoadReplace(final String p0);
    
    String functionRestore(final byte[] p0);
    
    String functionRestore(final byte[] p0, final FunctionRestorePolicy p1);
    
    FunctionStats functionStats();
}
