// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hikari.metrics.dropwizard;

import de.Keyle.MyPet.util.hikari.metrics.IMetricsTracker;
import de.Keyle.MyPet.util.hikari.metrics.PoolStats;
import com.codahale.metrics.MetricRegistry;
import de.Keyle.MyPet.util.hikari.metrics.MetricsTrackerFactory;

public final class CodahaleMetricsTrackerFactory implements MetricsTrackerFactory
{
    private final MetricRegistry registry;
    
    public CodahaleMetricsTrackerFactory(final MetricRegistry registry) {
        this.registry = registry;
    }
    
    public MetricRegistry getRegistry() {
        return this.registry;
    }
    
    @Override
    public IMetricsTracker create(final String poolName, final PoolStats poolStats) {
        return new CodaHaleMetricsTracker(poolName, poolStats, this.registry);
    }
}
