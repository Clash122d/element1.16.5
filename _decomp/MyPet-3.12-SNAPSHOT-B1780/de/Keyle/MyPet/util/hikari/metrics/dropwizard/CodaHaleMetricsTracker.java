// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hikari.metrics.dropwizard;

import java.util.concurrent.TimeUnit;
import com.codahale.metrics.Metric;
import de.Keyle.MyPet.util.hikari.metrics.PoolStats;
import com.codahale.metrics.MetricRegistry;
import com.codahale.metrics.Meter;
import com.codahale.metrics.Histogram;
import com.codahale.metrics.Timer;
import de.Keyle.MyPet.util.hikari.metrics.IMetricsTracker;

public final class CodaHaleMetricsTracker implements IMetricsTracker
{
    private final String poolName;
    private final Timer connectionObtainTimer;
    private final Histogram connectionUsage;
    private final Histogram connectionCreation;
    private final Meter connectionTimeoutMeter;
    private final MetricRegistry registry;
    private static final String METRIC_CATEGORY = "pool";
    private static final String METRIC_NAME_WAIT = "Wait";
    private static final String METRIC_NAME_USAGE = "Usage";
    private static final String METRIC_NAME_CONNECT = "ConnectionCreation";
    private static final String METRIC_NAME_TIMEOUT_RATE = "ConnectionTimeoutRate";
    private static final String METRIC_NAME_TOTAL_CONNECTIONS = "TotalConnections";
    private static final String METRIC_NAME_IDLE_CONNECTIONS = "IdleConnections";
    private static final String METRIC_NAME_ACTIVE_CONNECTIONS = "ActiveConnections";
    private static final String METRIC_NAME_PENDING_CONNECTIONS = "PendingConnections";
    private static final String METRIC_NAME_MAX_CONNECTIONS = "MaxConnections";
    private static final String METRIC_NAME_MIN_CONNECTIONS = "MinConnections";
    
    CodaHaleMetricsTracker(final String poolName, final PoolStats poolStats, final MetricRegistry registry) {
        this.poolName = poolName;
        this.registry = registry;
        this.connectionObtainTimer = registry.timer(MetricRegistry.name(poolName, new String[] { "pool", "Wait" }));
        this.connectionUsage = registry.histogram(MetricRegistry.name(poolName, new String[] { "pool", "Usage" }));
        this.connectionCreation = registry.histogram(MetricRegistry.name(poolName, new String[] { "pool", "ConnectionCreation" }));
        this.connectionTimeoutMeter = registry.meter(MetricRegistry.name(poolName, new String[] { "pool", "ConnectionTimeoutRate" }));
        registry.register(MetricRegistry.name(poolName, new String[] { "pool", "TotalConnections" }), (Metric)poolStats::getTotalConnections);
        registry.register(MetricRegistry.name(poolName, new String[] { "pool", "IdleConnections" }), (Metric)poolStats::getIdleConnections);
        registry.register(MetricRegistry.name(poolName, new String[] { "pool", "ActiveConnections" }), (Metric)poolStats::getActiveConnections);
        registry.register(MetricRegistry.name(poolName, new String[] { "pool", "PendingConnections" }), (Metric)poolStats::getPendingThreads);
        registry.register(MetricRegistry.name(poolName, new String[] { "pool", "MaxConnections" }), (Metric)poolStats::getMaxConnections);
        registry.register(MetricRegistry.name(poolName, new String[] { "pool", "MinConnections" }), (Metric)poolStats::getMinConnections);
    }
    
    @Override
    public void close() {
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "Wait" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "Usage" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "ConnectionCreation" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "ConnectionTimeoutRate" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "TotalConnections" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "IdleConnections" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "ActiveConnections" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "PendingConnections" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "MaxConnections" }));
        this.registry.remove(MetricRegistry.name(this.poolName, new String[] { "pool", "MinConnections" }));
    }
    
    @Override
    public void recordConnectionAcquiredNanos(final long elapsedAcquiredNanos) {
        this.connectionObtainTimer.update(elapsedAcquiredNanos, TimeUnit.NANOSECONDS);
    }
    
    @Override
    public void recordConnectionUsageMillis(final long elapsedBorrowedMillis) {
        this.connectionUsage.update(elapsedBorrowedMillis);
    }
    
    @Override
    public void recordConnectionTimeout() {
        this.connectionTimeoutMeter.mark();
    }
    
    @Override
    public void recordConnectionCreatedMillis(final long connectionCreatedMillis) {
        this.connectionCreation.update(connectionCreatedMillis);
    }
    
    public Timer getConnectionAcquisitionTimer() {
        return this.connectionObtainTimer;
    }
    
    public Histogram getConnectionDurationHistogram() {
        return this.connectionUsage;
    }
    
    public Histogram getConnectionCreationHistogram() {
        return this.connectionCreation;
    }
}
