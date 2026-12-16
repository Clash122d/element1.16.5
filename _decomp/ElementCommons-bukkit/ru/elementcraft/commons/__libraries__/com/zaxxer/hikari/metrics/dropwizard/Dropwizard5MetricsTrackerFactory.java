// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.dropwizard;

import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.IMetricsTracker;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.PoolStats;
import io.dropwizard.metrics5.MetricRegistry;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.MetricsTrackerFactory;

public class Dropwizard5MetricsTrackerFactory implements MetricsTrackerFactory
{
    private final MetricRegistry registry;
    
    public Dropwizard5MetricsTrackerFactory(final MetricRegistry registry) {
        this.registry = registry;
    }
    
    public MetricRegistry getRegistry() {
        return this.registry;
    }
    
    @Override
    public IMetricsTracker create(final String poolName, final PoolStats poolStats) {
        return new Dropwizard5MetricsTracker(poolName, poolStats, this.registry);
    }
}
