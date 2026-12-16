// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.libs.com.zaxxer.hikari.metrics.prometheus;

import java.util.concurrent.ConcurrentHashMap;
import io.prometheus.client.CollectorRegistry;
import java.util.Map;
import io.prometheus.client.Histogram;
import io.prometheus.client.Counter;
import me.jet315.antiafkpro.libs.com.zaxxer.hikari.metrics.IMetricsTracker;

class PrometheusHistogramMetricsTracker implements IMetricsTracker
{
    private static final Counter CONNECTION_TIMEOUT_COUNTER;
    private static final Histogram ELAPSED_ACQUIRED_HISTOGRAM;
    private static final Histogram ELAPSED_BORROWED_HISTOGRAM;
    private static final Histogram ELAPSED_CREATION_HISTOGRAM;
    private final Counter.Child connectionTimeoutCounterChild;
    private static final Map<CollectorRegistry, PrometheusMetricsTrackerFactory.RegistrationStatus> registrationStatuses;
    private final String poolName;
    private final HikariCPCollector hikariCPCollector;
    private final Histogram.Child elapsedAcquiredHistogramChild;
    private final Histogram.Child elapsedBorrowedHistogramChild;
    private final Histogram.Child elapsedCreationHistogramChild;
    
    private static Histogram registerHistogram(final String s, final String s2, final double n) {
        return ((Histogram.Builder)((Histogram.Builder)((Histogram.Builder)Histogram.build().name(s)).labelNames(new String[] { "pool" })).help(s2)).exponentialBuckets(n, 2.0, 11).create();
    }
    
    PrometheusHistogramMetricsTracker(final String poolName, final CollectorRegistry collectorRegistry, final HikariCPCollector hikariCPCollector) {
        this.registerMetrics(collectorRegistry);
        this.poolName = poolName;
        this.hikariCPCollector = hikariCPCollector;
        this.connectionTimeoutCounterChild = (Counter.Child)PrometheusHistogramMetricsTracker.CONNECTION_TIMEOUT_COUNTER.labels(new String[] { poolName });
        this.elapsedAcquiredHistogramChild = (Histogram.Child)PrometheusHistogramMetricsTracker.ELAPSED_ACQUIRED_HISTOGRAM.labels(new String[] { poolName });
        this.elapsedBorrowedHistogramChild = (Histogram.Child)PrometheusHistogramMetricsTracker.ELAPSED_BORROWED_HISTOGRAM.labels(new String[] { poolName });
        this.elapsedCreationHistogramChild = (Histogram.Child)PrometheusHistogramMetricsTracker.ELAPSED_CREATION_HISTOGRAM.labels(new String[] { poolName });
    }
    
    private void registerMetrics(final CollectorRegistry key) {
        if (PrometheusHistogramMetricsTracker.registrationStatuses.putIfAbsent(key, PrometheusMetricsTrackerFactory.RegistrationStatus.REGISTERED) == null) {
            PrometheusHistogramMetricsTracker.CONNECTION_TIMEOUT_COUNTER.register(key);
            PrometheusHistogramMetricsTracker.ELAPSED_ACQUIRED_HISTOGRAM.register(key);
            PrometheusHistogramMetricsTracker.ELAPSED_BORROWED_HISTOGRAM.register(key);
            PrometheusHistogramMetricsTracker.ELAPSED_CREATION_HISTOGRAM.register(key);
        }
    }
    
    @Override
    public void recordConnectionAcquiredNanos(final long n) {
        this.elapsedAcquiredHistogramChild.observe((double)n);
    }
    
    @Override
    public void recordConnectionUsageMillis(final long n) {
        this.elapsedBorrowedHistogramChild.observe((double)n);
    }
    
    @Override
    public void recordConnectionCreatedMillis(final long n) {
        this.elapsedCreationHistogramChild.observe((double)n);
    }
    
    @Override
    public void recordConnectionTimeout() {
        this.connectionTimeoutCounterChild.inc();
    }
    
    @Override
    public void close() {
        this.hikariCPCollector.remove(this.poolName);
        PrometheusHistogramMetricsTracker.CONNECTION_TIMEOUT_COUNTER.remove(new String[] { this.poolName });
        PrometheusHistogramMetricsTracker.ELAPSED_ACQUIRED_HISTOGRAM.remove(new String[] { this.poolName });
        PrometheusHistogramMetricsTracker.ELAPSED_BORROWED_HISTOGRAM.remove(new String[] { this.poolName });
        PrometheusHistogramMetricsTracker.ELAPSED_CREATION_HISTOGRAM.remove(new String[] { this.poolName });
    }
    
    static {
        CONNECTION_TIMEOUT_COUNTER = ((Counter.Builder)((Counter.Builder)((Counter.Builder)Counter.build().name("hikaricp_connection_timeout_total")).labelNames(new String[] { "pool" })).help("Connection timeout total count")).create();
        ELAPSED_ACQUIRED_HISTOGRAM = registerHistogram("hikaricp_connection_acquired_nanos", "Connection acquired time (ns)", 1000.0);
        ELAPSED_BORROWED_HISTOGRAM = registerHistogram("hikaricp_connection_usage_millis", "Connection usage (ms)", 1.0);
        ELAPSED_CREATION_HISTOGRAM = registerHistogram("hikaricp_connection_creation_millis", "Connection creation (ms)", 1.0);
        registrationStatuses = new ConcurrentHashMap<CollectorRegistry, PrometheusMetricsTrackerFactory.RegistrationStatus>();
    }
}
