// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;

public final class ClientSideCachingParams implements ClientSideCachingOptions
{
    private EvictionPolicy evictionPolicy;
    private int size;
    private Duration ttl;
    private Duration idleTime;
    
    public ClientSideCachingParams() {
        this.evictionPolicy = EvictionPolicy.NONE;
        this.ttl = Duration.ZERO;
        this.idleTime = Duration.ZERO;
    }
    
    @Override
    public ClientSideCachingOptions evictionPolicy(final EvictionPolicy evictionPolicy) {
        this.evictionPolicy = evictionPolicy;
        return this;
    }
    
    @Override
    public ClientSideCachingOptions size(final int size) {
        this.size = size;
        return this;
    }
    
    @Override
    public ClientSideCachingOptions timeToLive(final Duration ttl) {
        this.ttl = ttl;
        return this;
    }
    
    @Override
    public ClientSideCachingOptions maxIdle(final Duration idleTime) {
        this.idleTime = idleTime;
        return this;
    }
    
    public EvictionPolicy getEvictionPolicy() {
        return this.evictionPolicy;
    }
    
    public int getSize() {
        return this.size;
    }
    
    public long getTtl() {
        return this.ttl.toMillis();
    }
    
    public long getIdleTime() {
        return this.idleTime.toMillis();
    }
}
