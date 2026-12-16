// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.responses;

import java.util.Objects;

public final class EclipseCacheData
{
    final CacheState state;
    final long createdAt;
    
    public EclipseCacheData(final CacheState state, final long createdAt) {
        this.state = state;
        this.createdAt = createdAt;
    }
    
    public CacheState state() {
        return this.state;
    }
    
    public long createdAt() {
        return this.createdAt;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EclipseCacheData)) {
            return false;
        }
        final EclipseCacheData eclipseCacheData = (EclipseCacheData)o;
        return Objects.equals(this.state, eclipseCacheData.state) && this.createdAt == eclipseCacheData.createdAt;
    }
    
    @Override
    public int hashCode() {
        return (0 * 31 + Objects.hashCode(this.state)) * 31 + Long.hashCode(this.createdAt);
    }
    
    @Override
    public String toString() {
        return String.format("%s[state=%s, createdAt=%s]", this.getClass().getSimpleName(), Objects.toString(this.state), Long.toString(this.createdAt));
    }
    
    public enum CacheState
    {
        HIT, 
        MISS;
        
        static {
            $VALUES = new CacheState[] { CacheState.HIT, CacheState.MISS };
        }
    }
}
