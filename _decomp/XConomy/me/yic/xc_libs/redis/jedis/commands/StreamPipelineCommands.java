// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.params.XReadGroupParams;
import me.yic.xc_libs.redis.jedis.params.XReadParams;
import me.yic.xc_libs.redis.jedis.resps.StreamConsumersInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamGroupInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamFullInfo;
import me.yic.xc_libs.redis.jedis.resps.StreamInfo;
import me.yic.xc_libs.redis.jedis.params.XAutoClaimParams;
import me.yic.xc_libs.redis.jedis.params.XClaimParams;
import me.yic.xc_libs.redis.jedis.params.XTrimParams;
import me.yic.xc_libs.redis.jedis.params.XPendingParams;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingEntry;
import me.yic.xc_libs.redis.jedis.resps.StreamPendingSummary;
import me.yic.xc_libs.redis.jedis.resps.StreamEntry;
import java.util.List;
import me.yic.xc_libs.redis.jedis.params.XAddParams;
import me.yic.xc_libs.redis.jedis.Response;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;

public interface StreamPipelineCommands
{
    Response<StreamEntryID> xadd(final String p0, final StreamEntryID p1, final Map<String, String> p2);
    
    default Response<StreamEntryID> xadd(final String key, final Map<String, String> hash, final XAddParams params) {
        return this.xadd(key, params, hash);
    }
    
    Response<StreamEntryID> xadd(final String p0, final XAddParams p1, final Map<String, String> p2);
    
    Response<Long> xlen(final String p0);
    
    Response<List<StreamEntry>> xrange(final String p0, final StreamEntryID p1, final StreamEntryID p2);
    
    Response<List<StreamEntry>> xrange(final String p0, final StreamEntryID p1, final StreamEntryID p2, final int p3);
    
    Response<List<StreamEntry>> xrevrange(final String p0, final StreamEntryID p1, final StreamEntryID p2);
    
    Response<List<StreamEntry>> xrevrange(final String p0, final StreamEntryID p1, final StreamEntryID p2, final int p3);
    
    Response<List<StreamEntry>> xrange(final String p0, final String p1, final String p2);
    
    Response<List<StreamEntry>> xrange(final String p0, final String p1, final String p2, final int p3);
    
    Response<List<StreamEntry>> xrevrange(final String p0, final String p1, final String p2);
    
    Response<List<StreamEntry>> xrevrange(final String p0, final String p1, final String p2, final int p3);
    
    Response<Long> xack(final String p0, final String p1, final StreamEntryID... p2);
    
    Response<String> xgroupCreate(final String p0, final String p1, final StreamEntryID p2, final boolean p3);
    
    Response<String> xgroupSetID(final String p0, final String p1, final StreamEntryID p2);
    
    Response<Long> xgroupDestroy(final String p0, final String p1);
    
    Response<Boolean> xgroupCreateConsumer(final String p0, final String p1, final String p2);
    
    Response<Long> xgroupDelConsumer(final String p0, final String p1, final String p2);
    
    Response<StreamPendingSummary> xpending(final String p0, final String p1);
    
    @Deprecated
    Response<List<StreamPendingEntry>> xpending(final String p0, final String p1, final StreamEntryID p2, final StreamEntryID p3, final int p4, final String p5);
    
    Response<List<StreamPendingEntry>> xpending(final String p0, final String p1, final XPendingParams p2);
    
    Response<Long> xdel(final String p0, final StreamEntryID... p1);
    
    Response<Long> xtrim(final String p0, final long p1, final boolean p2);
    
    Response<Long> xtrim(final String p0, final XTrimParams p1);
    
    Response<List<StreamEntry>> xclaim(final String p0, final String p1, final String p2, final long p3, final XClaimParams p4, final StreamEntryID... p5);
    
    Response<List<StreamEntryID>> xclaimJustId(final String p0, final String p1, final String p2, final long p3, final XClaimParams p4, final StreamEntryID... p5);
    
    Response<Map.Entry<StreamEntryID, List<StreamEntry>>> xautoclaim(final String p0, final String p1, final String p2, final long p3, final StreamEntryID p4, final XAutoClaimParams p5);
    
    Response<Map.Entry<StreamEntryID, List<StreamEntryID>>> xautoclaimJustId(final String p0, final String p1, final String p2, final long p3, final StreamEntryID p4, final XAutoClaimParams p5);
    
    Response<StreamInfo> xinfoStream(final String p0);
    
    Response<StreamFullInfo> xinfoStreamFull(final String p0);
    
    Response<StreamFullInfo> xinfoStreamFull(final String p0, final int p1);
    
    @Deprecated
    Response<List<StreamGroupInfo>> xinfoGroup(final String p0);
    
    Response<List<StreamGroupInfo>> xinfoGroups(final String p0);
    
    Response<List<StreamConsumersInfo>> xinfoConsumers(final String p0, final String p1);
    
    Response<List<Map.Entry<String, List<StreamEntry>>>> xread(final XReadParams p0, final Map<String, StreamEntryID> p1);
    
    Response<List<Map.Entry<String, List<StreamEntry>>>> xreadGroup(final String p0, final String p1, final XReadGroupParams p2, final Map<String, StreamEntryID> p3);
}
