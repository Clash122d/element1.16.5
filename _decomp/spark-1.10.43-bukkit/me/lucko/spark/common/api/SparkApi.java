// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.api;

import me.lucko.spark.api.SparkProvider;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import me.lucko.spark.common.monitor.memory.GarbageCollectorStatistics;
import me.lucko.spark.api.gc.GarbageCollector;
import java.util.Map;
import me.lucko.spark.api.statistic.misc.DoubleAverageInfo;
import me.lucko.spark.api.statistic.types.GenericStatistic;
import me.lucko.spark.common.monitor.tick.TickStatistics;
import me.lucko.spark.common.monitor.cpu.CpuMonitor;
import me.lucko.spark.api.statistic.StatisticWindow;
import me.lucko.spark.api.statistic.types.DoubleStatistic;
import me.lucko.spark.common.SparkPlatform;
import java.lang.reflect.Method;
import me.lucko.spark.api.Spark;

public class SparkApi implements Spark
{
    private static final Method SINGLETON_SET_METHOD;
    private final SparkPlatform platform;
    
    public SparkApi(final SparkPlatform platform) {
        this.platform = platform;
    }
    
    @Override
    public DoubleStatistic<StatisticWindow.CpuUsage> cpuProcess() {
        return new AbstractStatistic.Double<StatisticWindow.CpuUsage>("CPU Process Usage", StatisticWindow.CpuUsage.class) {
            @Override
            public double poll(final StatisticWindow.CpuUsage window) {
                switch (window) {
                    case SECONDS_10: {
                        return CpuMonitor.processLoad10SecAvg();
                    }
                    case MINUTES_1: {
                        return CpuMonitor.processLoad1MinAvg();
                    }
                    case MINUTES_15: {
                        return CpuMonitor.processLoad15MinAvg();
                    }
                    default: {
                        throw new AssertionError(window);
                    }
                }
            }
        };
    }
    
    @Override
    public DoubleStatistic<StatisticWindow.CpuUsage> cpuSystem() {
        return new AbstractStatistic.Double<StatisticWindow.CpuUsage>("CPU System Usage", StatisticWindow.CpuUsage.class) {
            @Override
            public double poll(final StatisticWindow.CpuUsage window) {
                switch (window) {
                    case SECONDS_10: {
                        return CpuMonitor.systemLoad10SecAvg();
                    }
                    case MINUTES_1: {
                        return CpuMonitor.systemLoad1MinAvg();
                    }
                    case MINUTES_15: {
                        return CpuMonitor.systemLoad15MinAvg();
                    }
                    default: {
                        throw new AssertionError(window);
                    }
                }
            }
        };
    }
    
    @Override
    public DoubleStatistic<StatisticWindow.TicksPerSecond> tps() {
        final TickStatistics stats = this.platform.getTickStatistics();
        if (stats == null) {
            return null;
        }
        return new AbstractStatistic.Double<StatisticWindow.TicksPerSecond>("Ticks Per Second", StatisticWindow.TicksPerSecond.class) {
            @Override
            public double poll(final StatisticWindow.TicksPerSecond window) {
                switch (window) {
                    case SECONDS_5: {
                        return stats.tps5Sec();
                    }
                    case SECONDS_10: {
                        return stats.tps10Sec();
                    }
                    case MINUTES_1: {
                        return stats.tps1Min();
                    }
                    case MINUTES_5: {
                        return stats.tps5Min();
                    }
                    case MINUTES_15: {
                        return stats.tps15Min();
                    }
                    default: {
                        throw new AssertionError(window);
                    }
                }
            }
        };
    }
    
    @Override
    public GenericStatistic<DoubleAverageInfo, StatisticWindow.MillisPerTick> mspt() {
        final TickStatistics stats = this.platform.getTickStatistics();
        if (stats == null || !stats.isDurationSupported()) {
            return null;
        }
        return new AbstractStatistic.Generic<DoubleAverageInfo, StatisticWindow.MillisPerTick>("Milliseconds Per Tick", DoubleAverageInfo.class, StatisticWindow.MillisPerTick.class) {
            @Override
            public DoubleAverageInfo poll(final StatisticWindow.MillisPerTick window) {
                switch (window) {
                    case SECONDS_10: {
                        return stats.duration10Sec();
                    }
                    case MINUTES_1: {
                        return stats.duration1Min();
                    }
                    case MINUTES_5: {
                        return stats.duration5Min();
                    }
                    default: {
                        throw new AssertionError(window);
                    }
                }
            }
        };
    }
    
    @Override
    public Map<String, GarbageCollector> gc() {
        final long serverUptime = System.currentTimeMillis() - this.platform.getServerNormalOperationStartTime();
        final Map<String, GarbageCollectorStatistics> stats = GarbageCollectorStatistics.pollStatsSubtractInitial(this.platform.getStartupGcStatistics());
        final Map<String, GarbageCollector> map = new HashMap<String, GarbageCollector>(stats.size());
        for (final Map.Entry<String, GarbageCollectorStatistics> entry : stats.entrySet()) {
            map.put(entry.getKey(), new GarbageCollectorInfo(entry.getKey(), entry.getValue(), serverUptime));
        }
        return (Map<String, GarbageCollector>)ImmutableMap.copyOf((Map)map);
    }
    
    public static void register(final Spark spark) {
        try {
            SparkApi.SINGLETON_SET_METHOD.invoke(null, spark);
        }
        catch (final ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
    
    public static void unregister() {
        try {
            SparkApi.SINGLETON_SET_METHOD.invoke(null, null);
        }
        catch (final ReflectiveOperationException e) {
            e.printStackTrace();
        }
    }
    
    static {
        try {
            (SINGLETON_SET_METHOD = SparkProvider.class.getDeclaredMethod("set", Spark.class)).setAccessible(true);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
