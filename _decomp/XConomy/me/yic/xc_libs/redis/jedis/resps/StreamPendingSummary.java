// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.io.Serializable;

public class StreamPendingSummary implements Serializable
{
    private static final long serialVersionUID = 1L;
    private final long total;
    private final StreamEntryID minId;
    private final StreamEntryID maxId;
    private final Map<String, Long> consumerMessageCount;
    
    public StreamPendingSummary(final long total, final StreamEntryID minId, final StreamEntryID maxId, final Map<String, Long> consumerMessageCount) {
        this.total = total;
        this.minId = minId;
        this.maxId = maxId;
        this.consumerMessageCount = consumerMessageCount;
    }
    
    public long getTotal() {
        return this.total;
    }
    
    public StreamEntryID getMinId() {
        return this.minId;
    }
    
    public StreamEntryID getMaxId() {
        return this.maxId;
    }
    
    public Map<String, Long> getConsumerMessageCount() {
        return this.consumerMessageCount;
    }
}
