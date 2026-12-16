// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import me.yic.xc_libs.redis.jedis.StreamEntryID;
import java.util.Map;
import java.util.List;
import java.io.Serializable;

public class StreamConsumerFullInfo implements Serializable
{
    public static final String NAME = "name";
    public static final String SEEN_TIME = "seen-time";
    public static final String PEL_COUNT = "pel-count";
    public static final String PENDING = "pending";
    private final String name;
    private final Long seenTime;
    private final Long pelCount;
    private final List<List<Object>> pending;
    private final Map<String, Object> consumerInfo;
    
    public StreamConsumerFullInfo(final Map<String, Object> map) {
        this.consumerInfo = map;
        this.name = map.get("name");
        this.seenTime = map.get("seen-time");
        this.pending = map.get("pending");
        this.pelCount = map.get("pel-count");
        this.pending.stream().forEach(entry -> entry.set(0, new StreamEntryID(entry.get(0))));
    }
    
    public String getName() {
        return this.name;
    }
    
    public long getSeenTime() {
        return this.seenTime;
    }
    
    public Long getPelCount() {
        return this.pelCount;
    }
    
    public List<List<Object>> getPending() {
        return this.pending;
    }
    
    public Map<String, Object> getConsumerInfo() {
        return this.consumerInfo;
    }
}
