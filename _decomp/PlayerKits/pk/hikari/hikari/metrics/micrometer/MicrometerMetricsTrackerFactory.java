// 
// Decompiled by Procyon v0.6.0
// 

package pk.hikari.hikari.metrics.micrometer;

import pk.hikari.hikari.metrics.IMetricsTracker;
import pk.hikari.hikari.metrics.PoolStats;
import io.micrometer.core.instrument.MeterRegistry;
import pk.hikari.hikari.metrics.MetricsTrackerFactory;

public class MicrometerMetricsTrackerFactory implements MetricsTrackerFactory
{
    private final MeterRegistry registry;
    
    public MicrometerMetricsTrackerFactory(final MeterRegistry registry) {
        this.registry = registry;
    }
    
    @Override
    public IMetricsTracker create(final String poolName, final PoolStats poolStats) {
        return new MicrometerMetricsTracker(poolName, poolStats, this.registry);
    }
}
