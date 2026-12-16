// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.dropwizard;

import java.util.concurrent.TimeUnit;
import io.dropwizard.metrics5.MetricName;
import io.dropwizard.metrics5.Metric;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.PoolStats;
import io.dropwizard.metrics5.MetricRegistry;
import io.dropwizard.metrics5.Meter;
import io.dropwizard.metrics5.Histogram;
import io.dropwizard.metrics5.Timer;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.metrics.IMetricsTracker;

public class Dropwizard5MetricsTracker implements IMetricsTracker
{
    private final String poolName;
    private final Timer connectionObtainTimer;
    private final Histogram connectionUsage;
    private final Histogram connectionCreation;
    private final Meter connectionTimeoutMeter;
    private final MetricRegistry registry;
    
    Dropwizard5MetricsTracker(final String poolName, final PoolStats poolStats, final MetricRegistry registry) {
        this.poolName = poolName;
        this.registry = registry;
        this.connectionObtainTimer = registry.timer(MetricRegistry.name(poolName, new String[] { "pool", "Wait" }));
        this.connectionUsage = registry.histogram(MetricRegistry.name(poolName, new String[] { "pool", "Usage" }));
        this.connectionCreation = registry.histogram(MetricRegistry.name(poolName, new String[] { "pool", "ConnectionCreation" }));
        this.connectionTimeoutMeter = registry.meter(MetricRegistry.name(poolName, new String[] { "pool", "ConnectionTimeoutRate" }));
        final MetricName name = MetricRegistry.name(poolName, new String[] { "pool", "TotalConnections" });
        Objects.requireNonNull(poolStats);
        registry.register(name, (Metric)poolStats::getTotalConnections);
        final MetricName name2 = MetricRegistry.name(poolName, new String[] { "pool", "IdleConnections" });
        Objects.requireNonNull(poolStats);
        registry.register(name2, (Metric)poolStats::getIdleConnections);
        final MetricName name3 = MetricRegistry.name(poolName, new String[] { "pool", "ActiveConnections" });
        Objects.requireNonNull(poolStats);
        registry.register(name3, (Metric)poolStats::getActiveConnections);
        final MetricName name4 = MetricRegistry.name(poolName, new String[] { "pool", "PendingConnections" });
        Objects.requireNonNull(poolStats);
        registry.register(name4, (Metric)poolStats::getPendingThreads);
        final MetricName name5 = MetricRegistry.name(poolName, new String[] { "pool", "MaxConnections" });
        Objects.requireNonNull(poolStats);
        registry.register(name5, (Metric)poolStats::getMaxConnections);
        final MetricName name6 = MetricRegistry.name(poolName, new String[] { "pool", "MinConnections" });
        Objects.requireNonNull(poolStats);
        registry.register(name6, (Metric)poolStats::getMinConnections);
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
