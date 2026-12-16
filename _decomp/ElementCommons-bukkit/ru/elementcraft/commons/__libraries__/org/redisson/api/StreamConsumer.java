// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public class StreamConsumer
{
    private final String name;
    private final int pending;
    private final long idleTime;
    private final long inactive;
    
    public StreamConsumer(final String name, final int pending, final long idleTime, final long inactive) {
        this.name = name;
        this.pending = pending;
        this.idleTime = idleTime;
        this.inactive = inactive;
    }
    
    public int getPending() {
        return this.pending;
    }
    
    public String getName() {
        return this.name;
    }
    
    public long getIdleTime() {
        return this.idleTime;
    }
    
    public long getInactive() {
        return this.inactive;
    }
}
