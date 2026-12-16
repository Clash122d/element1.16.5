// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.impl;

import java.time.Duration;

public class EvictionConfig
{
    private static final Duration MAX_DURATION;
    private final Duration idleEvictDuration;
    private final Duration idleSoftEvictDuration;
    private final int minIdle;
    
    public EvictionConfig(final Duration idleEvictDuration, final Duration idleSoftEvictDuration, final int minIdle) {
        this.idleEvictDuration = (PoolImplUtils.isPositive(idleEvictDuration) ? idleEvictDuration : EvictionConfig.MAX_DURATION);
        this.idleSoftEvictDuration = (PoolImplUtils.isPositive(idleSoftEvictDuration) ? idleSoftEvictDuration : EvictionConfig.MAX_DURATION);
        this.minIdle = minIdle;
    }
    
    @Deprecated
    public EvictionConfig(final long poolIdleEvictMillis, final long poolIdleSoftEvictMillis, final int minIdle) {
        this(Duration.ofMillis(poolIdleEvictMillis), Duration.ofMillis(poolIdleSoftEvictMillis), minIdle);
    }
    
    public Duration getIdleEvictDuration() {
        return this.idleEvictDuration;
    }
    
    @Deprecated
    public long getIdleEvictTime() {
        return this.idleEvictDuration.toMillis();
    }
    
    @Deprecated
    public Duration getIdleEvictTimeDuration() {
        return this.idleEvictDuration;
    }
    
    public Duration getIdleSoftEvictDuration() {
        return this.idleSoftEvictDuration;
    }
    
    @Deprecated
    public long getIdleSoftEvictTime() {
        return this.idleSoftEvictDuration.toMillis();
    }
    
    @Deprecated
    public Duration getIdleSoftEvictTimeDuration() {
        return this.idleSoftEvictDuration;
    }
    
    public int getMinIdle() {
        return this.minIdle;
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("EvictionConfig [idleEvictDuration=");
        builder.append(this.idleEvictDuration);
        builder.append(", idleSoftEvictDuration=");
        builder.append(this.idleSoftEvictDuration);
        builder.append(", minIdle=");
        builder.append(this.minIdle);
        builder.append("]");
        return builder.toString();
    }
    
    static {
        MAX_DURATION = Duration.ofMillis(Long.MAX_VALUE);
    }
}
