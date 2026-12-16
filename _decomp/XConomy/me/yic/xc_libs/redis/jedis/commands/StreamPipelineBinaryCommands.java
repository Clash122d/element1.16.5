// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.XReadGroupParams;
import me.yic.xc_libs.redis.jedis.params.XReadParams;
import me.yic.xc_libs.redis.jedis.params.XAutoClaimParams;
import me.yic.xc_libs.redis.jedis.params.XClaimParams;
import me.yic.xc_libs.redis.jedis.params.XPendingParams;
import me.yic.xc_libs.redis.jedis.params.XTrimParams;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Response;
import me.yic.xc_libs.redis.jedis.params.XAddParams;
import java.util.Map;

public interface StreamPipelineBinaryCommands
{
    default Response<byte[]> xadd(final byte[] key, final Map<byte[], byte[]> hash, final XAddParams params) {
        return this.xadd(key, params, hash);
    }
    
    Response<byte[]> xadd(final byte[] p0, final XAddParams p1, final Map<byte[], byte[]> p2);
    
    Response<Long> xlen(final byte[] p0);
    
    Response<List<byte[]>> xrange(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> xrange(final byte[] p0, final byte[] p1, final byte[] p2, final int p3);
    
    Response<List<byte[]>> xrevrange(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<List<byte[]>> xrevrange(final byte[] p0, final byte[] p1, final byte[] p2, final int p3);
    
    Response<Long> xack(final byte[] p0, final byte[] p1, final byte[]... p2);
    
    Response<String> xgroupCreate(final byte[] p0, final byte[] p1, final byte[] p2, final boolean p3);
    
    Response<String> xgroupSetID(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<Long> xgroupDestroy(final byte[] p0, final byte[] p1);
    
    Response<Boolean> xgroupCreateConsumer(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<Long> xgroupDelConsumer(final byte[] p0, final byte[] p1, final byte[] p2);
    
    Response<Long> xdel(final byte[] p0, final byte[]... p1);
    
    Response<Long> xtrim(final byte[] p0, final long p1, final boolean p2);
    
    Response<Long> xtrim(final byte[] p0, final XTrimParams p1);
    
    Response<Object> xpending(final byte[] p0, final byte[] p1);
    
    @Deprecated
    Response<List<Object>> xpending(final byte[] p0, final byte[] p1, final byte[] p2, final byte[] p3, final int p4, final byte[] p5);
    
    Response<List<Object>> xpending(final byte[] p0, final byte[] p1, final XPendingParams p2);
    
    Response<List<byte[]>> xclaim(final byte[] p0, final byte[] p1, final byte[] p2, final long p3, final XClaimParams p4, final byte[]... p5);
    
    Response<List<byte[]>> xclaimJustId(final byte[] p0, final byte[] p1, final byte[] p2, final long p3, final XClaimParams p4, final byte[]... p5);
    
    Response<List<Object>> xautoclaim(final byte[] p0, final byte[] p1, final byte[] p2, final long p3, final byte[] p4, final XAutoClaimParams p5);
    
    Response<List<Object>> xautoclaimJustId(final byte[] p0, final byte[] p1, final byte[] p2, final long p3, final byte[] p4, final XAutoClaimParams p5);
    
    Response<Object> xinfoStream(final byte[] p0);
    
    Response<Object> xinfoStreamFull(final byte[] p0);
    
    Response<Object> xinfoStreamFull(final byte[] p0, final int p1);
    
    @Deprecated
    Response<List<Object>> xinfoGroup(final byte[] p0);
    
    Response<List<Object>> xinfoGroups(final byte[] p0);
    
    Response<List<Object>> xinfoConsumers(final byte[] p0, final byte[] p1);
    
    Response<List<byte[]>> xread(final XReadParams p0, final Map.Entry<byte[], byte[]>... p1);
    
    Response<List<byte[]>> xreadGroup(final byte[] p0, final byte[] p1, final XReadGroupParams p2, final Map.Entry<byte[], byte[]>... p3);
}
