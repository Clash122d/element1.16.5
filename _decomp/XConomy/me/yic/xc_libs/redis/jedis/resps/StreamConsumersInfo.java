// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.Map;

public class StreamConsumersInfo
{
    public static final String NAME = "name";
    public static final String IDLE = "idle";
    public static final String PENDING = "pending";
    private final String name;
    private final long idle;
    private final long pending;
    private final Map<String, Object> consumerInfo;
    
    public StreamConsumersInfo(final Map<String, Object> map) {
        this.consumerInfo = map;
        this.name = map.get("name");
        this.idle = map.get("idle");
        this.pending = map.get("pending");
    }
    
    public String getName() {
        return this.name;
    }
    
    public long getIdle() {
        return this.idle;
    }
    
    public long getPending() {
        return this.pending;
    }
    
    public Map<String, Object> getConsumerInfo() {
        return this.consumerInfo;
    }
}
