// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public class StreamGroup
{
    private final String name;
    private final int consumers;
    private final int pending;
    private final StreamMessageId lastDeliveredId;
    private final int entriesRead;
    private final int lag;
    
    public StreamGroup(final String name, final int consumers, final int pending, final StreamMessageId lastDeliveredId) {
        this(name, consumers, pending, lastDeliveredId, 0, 0);
    }
    
    public StreamGroup(final String name, final int consumers, final int pending, final StreamMessageId lastDeliveredId, final int entriesRead, final int lag) {
        this.name = name;
        this.consumers = consumers;
        this.pending = pending;
        this.lastDeliveredId = lastDeliveredId;
        this.entriesRead = entriesRead;
        this.lag = lag;
    }
    
    public StreamMessageId getLastDeliveredId() {
        return this.lastDeliveredId;
    }
    
    public int getConsumers() {
        return this.consumers;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getPending() {
        return this.pending;
    }
    
    public int getEntriesRead() {
        return this.entriesRead;
    }
    
    public int getLag() {
        return this.lag;
    }
    
    @Override
    public String toString() {
        return "StreamGroup{name='" + this.name + '\'' + ", consumers=" + this.consumers + ", pending=" + this.pending + ", lastDeliveredId=" + this.lastDeliveredId + ", entriesRead=" + this.entriesRead + ", lag=" + this.lag + '}';
    }
}
