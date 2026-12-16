// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import java.time.Duration;

public interface ClientSideCachingOptions
{
    default ClientSideCachingOptions defaults() {
        return new ClientSideCachingParams();
    }
    
    ClientSideCachingOptions evictionPolicy(final EvictionPolicy p0);
    
    ClientSideCachingOptions size(final int p0);
    
    ClientSideCachingOptions timeToLive(final Duration p0);
    
    ClientSideCachingOptions maxIdle(final Duration p0);
    
    public enum EvictionPolicy
    {
        NONE, 
        LRU, 
        LFU, 
        SOFT, 
        WEAK;
    }
}
