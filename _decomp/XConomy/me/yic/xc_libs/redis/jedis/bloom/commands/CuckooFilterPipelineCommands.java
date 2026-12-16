// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom.commands;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.bloom.CFInsertParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.bloom.CFReserveParams;
import me.yic.xc_libs.redis.jedis.Response;

public interface CuckooFilterPipelineCommands
{
    Response<String> cfReserve(final String p0, final long p1);
    
    Response<String> cfReserve(final String p0, final long p1, final CFReserveParams p2);
    
    Response<Boolean> cfAdd(final String p0, final String p1);
    
    Response<Boolean> cfAddNx(final String p0, final String p1);
    
    Response<List<Boolean>> cfInsert(final String p0, final String... p1);
    
    Response<List<Boolean>> cfInsert(final String p0, final CFInsertParams p1, final String... p2);
    
    Response<List<Boolean>> cfInsertNx(final String p0, final String... p1);
    
    Response<List<Boolean>> cfInsertNx(final String p0, final CFInsertParams p1, final String... p2);
    
    Response<Boolean> cfExists(final String p0, final String p1);
    
    Response<Boolean> cfDel(final String p0, final String p1);
    
    Response<Long> cfCount(final String p0, final String p1);
    
    Response<Map.Entry<Long, byte[]>> cfScanDump(final String p0, final long p1);
    
    Response<String> cfLoadChunk(final String p0, final long p1, final byte[] p2);
    
    Response<Map<String, Object>> cfInfo(final String p0);
}
