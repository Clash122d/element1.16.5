// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.Map;
import java.io.Serializable;

public class PendingResult implements Serializable
{
    private static final long serialVersionUID = -5525031552305408248L;
    private long total;
    private StreamMessageId lowestId;
    private StreamMessageId highestId;
    private Map<String, Long> consumerNames;
    
    public PendingResult() {
    }
    
    public PendingResult(final long total, final StreamMessageId lowestId, final StreamMessageId highestId, final Map<String, Long> consumerNames) {
        this.total = total;
        this.lowestId = lowestId;
        this.highestId = highestId;
        this.consumerNames = consumerNames;
    }
    
    public long getTotal() {
        return this.total;
    }
    
    public StreamMessageId getLowestId() {
        return this.lowestId;
    }
    
    public StreamMessageId getHighestId() {
        return this.highestId;
    }
    
    public Map<String, Long> getConsumerNames() {
        return this.consumerNames;
    }
}
