// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hikari.metrics.prometheus;

import de.Keyle.MyPet.util.hikari.metrics.IMetricsTracker;
import de.Keyle.MyPet.util.hikari.metrics.PoolStats;
import io.prometheus.client.CollectorRegistry;
import de.Keyle.MyPet.util.hikari.metrics.MetricsTrackerFactory;

public class PrometheusHistogramMetricsTrackerFactory implements MetricsTrackerFactory
{
    private HikariCPCollector collector;
    private CollectorRegistry collectorRegistry;
    
    public PrometheusHistogramMetricsTrackerFactory() {
        this.collectorRegistry = CollectorRegistry.defaultRegistry;
    }
    
    public PrometheusHistogramMetricsTrackerFactory(final CollectorRegistry collectorRegistry) {
        this.collectorRegistry = collectorRegistry;
    }
    
    @Override
    public IMetricsTracker create(final String poolName, final PoolStats poolStats) {
        this.getCollector().add(poolName, poolStats);
        return new PrometheusHistogramMetricsTracker(poolName, this.collectorRegistry);
    }
    
    private HikariCPCollector getCollector() {
        if (this.collector == null) {
            this.collector = (HikariCPCollector)new HikariCPCollector().register(this.collectorRegistry);
        }
        return this.collector;
    }
}
