// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.util.List;
import java.io.Serializable;

public class StreamGroupFullInfo implements Serializable
{
    public static final String NAME = "name";
    public static final String CONSUMERS = "consumers";
    public static final String PENDING = "pending";
    public static final String LAST_DELIVERED = "last-delivered-id";
    public static final String PEL_COUNT = "pel-count";
    private final String name;
    private final List<StreamConsumerFullInfo> consumers;
    private final List<List<Object>> pending;
    private final Long pelCount;
    private final StreamEntryID lastDeliveredId;
    private final Map<String, Object> groupFullInfo;
    
    public StreamGroupFullInfo(final Map<String, Object> map) {
        this.groupFullInfo = map;
        this.name = map.get("name");
        this.consumers = map.get("consumers");
        this.pending = map.get("pending");
        this.lastDeliveredId = map.get("last-delivered-id");
        this.pelCount = map.get("pel-count");
        this.pending.stream().forEach(entry -> entry.set(0, new StreamEntryID(entry.get(0))));
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<StreamConsumerFullInfo> getConsumers() {
        return this.consumers;
    }
    
    public List<List<Object>> getPending() {
        return this.pending;
    }
    
    public StreamEntryID getLastDeliveredId() {
        return this.lastDeliveredId;
    }
    
    public Map<String, Object> getGroupFullInfo() {
        return this.groupFullInfo;
    }
    
    public Long getPelCount() {
        return this.pelCount;
    }
}
