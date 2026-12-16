// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hikari.metrics.micrometer;

import de.Keyle.MyPet.util.hikari.metrics.IMetricsTracker;
import de.Keyle.MyPet.util.hikari.metrics.PoolStats;
import io.micrometer.core.instrument.MeterRegistry;
import de.Keyle.MyPet.util.hikari.metrics.MetricsTrackerFactory;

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
