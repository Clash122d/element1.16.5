// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Map;
import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.io.Serializable;

public class StreamGroupInfo implements Serializable
{
    public static final String NAME = "name";
    public static final String CONSUMERS = "consumers";
    public static final String PENDING = "pending";
    public static final String LAST_DELIVERED = "last-delivered-id";
    private final String name;
    private final long consumers;
    private final long pending;
    private final StreamEntryID lastDeliveredId;
    private final Map<String, Object> groupInfo;
    
    public StreamGroupInfo(final Map<String, Object> map) {
        this.groupInfo = map;
        this.name = map.get("name");
        this.consumers = map.get("consumers");
        this.pending = map.get("pending");
        this.lastDeliveredId = map.get("last-delivered-id");
    }
    
    public String getName() {
        return this.name;
    }
    
    public long getConsumers() {
        return this.consumers;
    }
    
    public long getPending() {
        return this.pending;
    }
    
    public StreamEntryID getLastDeliveredId() {
        return this.lastDeliveredId;
    }
    
    public Map<String, Object> getGroupInfo() {
        return this.groupInfo;
    }
}
