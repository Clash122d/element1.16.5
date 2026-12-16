// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.zaxxer.hikari.metrics.micrometer;

import me.jet315.antiafkpro.libs.com.zaxxer.hikari.metrics.IMetricsTracker;
import me.jet315.antiafkpro.libs.com.zaxxer.hikari.metrics.PoolStats;
import io.micrometer.core.instrument.MeterRegistry;
import me.jet315.antiafkpro.libs.com.zaxxer.hikari.metrics.MetricsTrackerFactory;

public class MicrometerMetricsTrackerFactory implements MetricsTrackerFactory
{
    private final MeterRegistry registry;
    
    public MicrometerMetricsTrackerFactory(final MeterRegistry registry) {
        this.registry = registry;
    }
    
    @Override
    public IMetricsTracker create(final String s, final PoolStats poolStats) {
        return new MicrometerMetricsTracker(s, poolStats, this.registry);
    }
}
