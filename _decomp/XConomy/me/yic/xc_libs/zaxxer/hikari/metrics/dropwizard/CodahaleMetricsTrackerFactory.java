// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.zaxxer.hikari.metrics.dropwizard;

import me.yic.xc_libs.zaxxer.hikari.metrics.IMetricsTracker;
import me.yic.xc_libs.zaxxer.hikari.metrics.PoolStats;
import com.codahale.metrics.MetricRegistry;
import me.yic.xc_libs.zaxxer.hikari.metrics.MetricsTrackerFactory;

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
