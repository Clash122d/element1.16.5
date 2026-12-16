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
import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;

public interface StreamCommands
{
    StreamEntryID xadd(final String p0, final StreamEntryID p1, final Map<String, String> p2);
    
    default StreamEntryID xadd(final String key, final Map<String, String> hash, final XAddParams params) {
        return this.xadd(key, params, hash);
    }
    
    StreamEntryID xadd(final String p0, final XAddParams p1, final Map<String, String> p2);
    
    long xlen(final String p0);
    
    List<StreamEntry> xrange(final String p0, final StreamEntryID p1, final StreamEntryID p2);
    
    List<StreamEntry> xrange(final String p0, final StreamEntryID p1, final StreamEntryID p2, final int p3);
    
    List<StreamEntry> xrevrange(final String p0, final StreamEntryID p1, final StreamEntryID p2);
    
    List<StreamEntry> xrevrange(final String p0, final StreamEntryID p1, final StreamEntryID p2, final int p3);
    
    List<StreamEntry> xrange(final String p0, final String p1, final String p2);
    
    List<StreamEntry> xrange(final String p0, final String p1, final String p2, final int p3);
    
    List<StreamEntry> xrevrange(final String p0, final String p1, final String p2);
    
    List<StreamEntry> xrevrange(final String p0, final String p1, final String p2, final int p3);
    
    long xack(final String p0, final String p1, final StreamEntryID... p2);
    
    String xgroupCreate(final String p0, final String p1, final StreamEntryID p2, final boolean p3);
    
    String xgroupSetID(final String p0, final String p1, final StreamEntryID p2);
    
    long xgroupDestroy(final String p0, final String p1);
    
    boolean xgroupCreateConsumer(final String p0, final String p1, final String p2);
    
    long xgroupDelConsumer(final String p0, final String p1, final String p2);
    
    StreamPendingSummary xpending(final String p0, final String p1);
    
    @Deprecated
    List<StreamPendingEntry> xpending(final String p0, final String p1, final StreamEntryID p2, final StreamEntryID p3, final int p4, final String p5);
    
    List<StreamPendingEntry> xpending(final String p0, final String p1, final XPendingParams p2);
    
    long xdel(final String p0, final StreamEntryID... p1);
    
    long xtrim(final String p0, final long p1, final boolean p2);
    
    long xtrim(final String p0, final XTrimParams p1);
    
    List<StreamEntry> xclaim(final String p0, final String p1, final String p2, final long p3, final XClaimParams p4, final StreamEntryID... p5);
    
    List<StreamEntryID> xclaimJustId(final String p0, final String p1, final String p2, final long p3, final XClaimParams p4, final StreamEntryID... p5);
    
    Map.Entry<StreamEntryID, List<StreamEntry>> xautoclaim(final String p0, final String p1, final String p2, final long p3, final StreamEntryID p4, final XAutoClaimParams p5);
    
    Map.Entry<StreamEntryID, List<StreamEntryID>> xautoclaimJustId(final String p0, final String p1, final String p2, final long p3, final StreamEntryID p4, final XAutoClaimParams p5);
    
    StreamInfo xinfoStream(final String p0);
    
    StreamFullInfo xinfoStreamFull(final String p0);
    
    StreamFullInfo xinfoStreamFull(final String p0, final int p1);
    
    @Deprecated
    List<StreamGroupInfo> xinfoGroup(final String p0);
    
    List<StreamGroupInfo> xinfoGroups(final String p0);
    
    List<StreamConsumersInfo> xinfoConsumers(final String p0, final String p1);
    
    List<Map.Entry<String, List<StreamEntry>>> xread(final XReadParams p0, final Map<String, StreamEntryID> p1);
    
    List<Map.Entry<String, List<StreamEntry>>> xreadGroup(final String p0, final String p1, final XReadGroupParams p2, final Map<String, StreamEntryID> p3);
}
