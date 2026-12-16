// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public class PendingEntry
{
    private StreamMessageId id;
    private String consumerName;
    private long idleTime;
    private long lastTimeDelivered;
    
    public PendingEntry(final StreamMessageId id, final String consumerName, final long idleTime, final long lastTimeDelivered) {
        this.id = id;
        this.consumerName = consumerName;
        this.idleTime = idleTime;
        this.lastTimeDelivered = lastTimeDelivered;
    }
    
    public StreamMessageId getId() {
        return this.id;
    }
    
    public String getConsumerName() {
        return this.consumerName;
    }
    
    public long getIdleTime() {
        return this.idleTime;
    }
    
    public long getLastTimeDelivered() {
        return this.lastTimeDelivered;
    }
    
    @Override
    public String toString() {
        return "PendingEntry{id=" + this.id + ", consumerName='" + this.consumerName + '\'' + ", idleTime=" + this.idleTime + ", lastTimeDelivered=" + this.lastTimeDelivered + '}';
    }
}
