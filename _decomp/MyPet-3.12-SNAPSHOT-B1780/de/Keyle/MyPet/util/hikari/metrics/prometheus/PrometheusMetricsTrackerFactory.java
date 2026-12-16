// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hikari.metrics.prometheus;

import java.util.concurrent.ConcurrentHashMap;
import io.prometheus.client.Collector;
import de.Keyle.MyPet.util.hikari.metrics.IMetricsTracker;
import de.Keyle.MyPet.util.hikari.metrics.PoolStats;
import io.prometheus.client.CollectorRegistry;
import java.util.Map;
import de.Keyle.MyPet.util.hikari.metrics.MetricsTrackerFactory;

public class PrometheusMetricsTrackerFactory implements MetricsTrackerFactory
{
    private static final Map<CollectorRegistry, RegistrationStatus> registrationStatuses;
    private final HikariCPCollector collector;
    private final CollectorRegistry collectorRegistry;
    
    public PrometheusMetricsTrackerFactory() {
        this(CollectorRegistry.defaultRegistry);
    }
    
    public PrometheusMetricsTrackerFactory(final CollectorRegistry collectorRegistry) {
        this.collector = new HikariCPCollector();
        this.collectorRegistry = collectorRegistry;
    }
    
    @Override
    public IMetricsTracker create(final String poolName, final PoolStats poolStats) {
        this.registerCollector(this.collector, this.collectorRegistry);
        this.collector.add(poolName, poolStats);
        return new PrometheusMetricsTracker(poolName, this.collectorRegistry, this.collector);
    }
    
    private void registerCollector(final Collector collector, final CollectorRegistry collectorRegistry) {
        if (PrometheusMetricsTrackerFactory.registrationStatuses.putIfAbsent(collectorRegistry, RegistrationStatus.REGISTERED) == null) {
            collector.register(collectorRegistry);
        }
    }
    
    static {
        registrationStatuses = new ConcurrentHashMap<CollectorRegistry, RegistrationStatus>();
    }
    
    public enum RegistrationStatus
    {
        REGISTERED;
    }
}
