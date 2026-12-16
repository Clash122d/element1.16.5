// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.platform;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.common.monitor.ping.PingStatistics;
import me.lucko.spark.common.monitor.tick.TickStatistics;
import java.lang.management.MemoryUsage;
import me.lucko.spark.common.platform.world.WorldStatisticsProvider;
import me.lucko.spark.common.platform.world.AsyncWorldInfoProvider;
import me.lucko.spark.common.monitor.net.NetworkInterfaceAverages;
import java.util.Map;
import java.lang.management.RuntimeMXBean;
import me.lucko.spark.api.statistic.misc.DoubleAverageInfo;
import me.lucko.spark.common.monitor.net.NetworkMonitor;
import me.lucko.spark.common.monitor.memory.GarbageCollectorStatistics;
import me.lucko.spark.common.monitor.disk.DiskUsage;
import me.lucko.spark.common.monitor.memory.MemoryInfo;
import me.lucko.spark.common.monitor.cpu.CpuInfo;
import me.lucko.spark.common.monitor.cpu.CpuMonitor;
import me.lucko.spark.common.monitor.os.OperatingSystemInfo;
import java.lang.management.ManagementFactory;
import me.lucko.spark.proto.SparkProtos;
import me.lucko.spark.common.SparkPlatform;

public class PlatformStatisticsProvider
{
    private final SparkPlatform platform;
    
    public PlatformStatisticsProvider(final SparkPlatform platform) {
        this.platform = platform;
    }
    
    public SparkProtos.SystemStatistics getSystemStatistics() {
        final RuntimeMXBean runtimeBean = ManagementFactory.getRuntimeMXBean();
        final OperatingSystemInfo osInfo = OperatingSystemInfo.poll();
        final SparkProtos.SystemStatistics.Builder builder = SparkProtos.SystemStatistics.newBuilder().setCpu(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Cpu, BuilderType>)SparkProtos.SystemStatistics.Cpu.newBuilder().setThreads(Runtime.getRuntime().availableProcessors()).setProcessUsage(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Cpu.Usage, BuilderType>)SparkProtos.SystemStatistics.Cpu.Usage.newBuilder().setLast1M(CpuMonitor.processLoad1MinAvg()).setLast15M(CpuMonitor.processLoad15MinAvg())).build()).setSystemUsage(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Cpu.Usage, BuilderType>)SparkProtos.SystemStatistics.Cpu.Usage.newBuilder().setLast1M(CpuMonitor.systemLoad1MinAvg()).setLast15M(CpuMonitor.systemLoad15MinAvg())).build()).setModelName(CpuInfo.queryCpuModel())).build()).setMemory(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Memory, BuilderType>)SparkProtos.SystemStatistics.Memory.newBuilder().setPhysical(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Memory.MemoryPool, BuilderType>)SparkProtos.SystemStatistics.Memory.MemoryPool.newBuilder().setUsed(MemoryInfo.getUsedPhysicalMemory()).setTotal(MemoryInfo.getTotalPhysicalMemory())).build()).setSwap(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Memory.MemoryPool, BuilderType>)SparkProtos.SystemStatistics.Memory.MemoryPool.newBuilder().setUsed(MemoryInfo.getUsedSwap()).setTotal(MemoryInfo.getTotalSwap())).build())).build()).setDisk(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Disk, BuilderType>)SparkProtos.SystemStatistics.Disk.newBuilder().setTotal(DiskUsage.getTotal()).setUsed(DiskUsage.getUsed())).build()).setOs(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Os, BuilderType>)SparkProtos.SystemStatistics.Os.newBuilder().setArch(osInfo.arch()).setName(osInfo.name()).setVersion(osInfo.version())).build()).setJava(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Java, BuilderType>)SparkProtos.SystemStatistics.Java.newBuilder().setVendor(System.getProperty("java.vendor", "unknown")).setVersion(System.getProperty("java.version", "unknown")).setVendorVersion(System.getProperty("java.vendor.version", "unknown")).setVmArgs(String.join(" ", runtimeBean.getInputArguments()))).build());
        final long uptime = runtimeBean.getUptime();
        builder.setUptime(uptime);
        final Map<String, GarbageCollectorStatistics> gcStats = GarbageCollectorStatistics.pollStats();
        gcStats.forEach((name, statistics) -> builder.putGc(name, ((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.Gc, BuilderType>)SparkProtos.SystemStatistics.Gc.newBuilder().setTotal(statistics.getCollectionCount()).setAvgTime(statistics.getAverageCollectionTime()).setAvgFrequency((double)statistics.getAverageCollectionFrequency(uptime))).build()));
        final Map<String, NetworkInterfaceAverages> networkInterfaceStats = NetworkMonitor.systemAverages();
        networkInterfaceStats.forEach((name, statistics) -> builder.putNet(name, ((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics.NetInterface, BuilderType>)SparkProtos.SystemStatistics.NetInterface.newBuilder().setRxBytesPerSecond(rollingAvgProto(statistics.rxBytesPerSecond())).setRxPacketsPerSecond(rollingAvgProto(statistics.rxPacketsPerSecond())).setTxBytesPerSecond(rollingAvgProto(statistics.txBytesPerSecond())).setTxPacketsPerSecond(rollingAvgProto(statistics.txPacketsPerSecond()))).build()));
        return ((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics, BuilderType>)builder).build();
    }
    
    public SparkProtos.PlatformStatistics getPlatformStatistics(final Map<String, GarbageCollectorStatistics> startingGcStatistics, final boolean includeWorld) {
        final SparkProtos.PlatformStatistics.Builder builder = SparkProtos.PlatformStatistics.newBuilder();
        final MemoryUsage memoryUsage = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage();
        builder.setMemory(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics.Memory, BuilderType>)SparkProtos.PlatformStatistics.Memory.newBuilder().setHeap(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics.Memory.MemoryPool, BuilderType>)SparkProtos.PlatformStatistics.Memory.MemoryPool.newBuilder().setUsed(memoryUsage.getUsed()).setTotal(memoryUsage.getCommitted())).build())).build());
        final long uptime = System.currentTimeMillis() - this.platform.getServerNormalOperationStartTime();
        builder.setUptime(uptime);
        if (startingGcStatistics != null) {
            final Map<String, GarbageCollectorStatistics> gcStats = GarbageCollectorStatistics.pollStatsSubtractInitial(startingGcStatistics);
            gcStats.forEach((name, statistics) -> builder.putGc(name, ((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics.Gc, BuilderType>)SparkProtos.PlatformStatistics.Gc.newBuilder().setTotal(statistics.getCollectionCount()).setAvgTime(statistics.getAverageCollectionTime()).setAvgFrequency((double)statistics.getAverageCollectionFrequency(uptime))).build()));
        }
        final TickStatistics tickStatistics = this.platform.getTickStatistics();
        if (tickStatistics != null) {
            builder.setTps(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics.Tps, BuilderType>)SparkProtos.PlatformStatistics.Tps.newBuilder().setLast1M(tickStatistics.tps1Min()).setLast5M(tickStatistics.tps5Min()).setLast15M(tickStatistics.tps15Min())).build());
            if (tickStatistics.isDurationSupported()) {
                builder.setMspt(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics.Mspt, BuilderType>)SparkProtos.PlatformStatistics.Mspt.newBuilder().setLast1M(rollingAvgProto(tickStatistics.duration1Min())).setLast5M(rollingAvgProto(tickStatistics.duration5Min()))).build());
            }
        }
        final PingStatistics pingStatistics = this.platform.getPingStatistics();
        if (pingStatistics != null && pingStatistics.getPingAverage().getSamples() != 0) {
            builder.setPing(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics.Ping, BuilderType>)SparkProtos.PlatformStatistics.Ping.newBuilder().setLast15M(rollingAvgProto(pingStatistics.getPingAverage()))).build());
        }
        final PlatformInfo.Type platformType = this.platform.getPlugin().getPlatformInfo().getType();
        if (platformType != PlatformInfo.Type.CLIENT) {
            final long playerCount = this.platform.getPlugin().getCommandSenders().count() - 1L;
            builder.setPlayerCount(playerCount);
        }
        if (includeWorld) {
            try {
                final WorldStatisticsProvider worldStatisticsProvider = new WorldStatisticsProvider(new AsyncWorldInfoProvider(this.platform, this.platform.getPlugin().createWorldInfoProvider()));
                final SparkProtos.WorldStatistics worldStatistics = worldStatisticsProvider.getWorldStatistics();
                if (worldStatistics != null) {
                    builder.setWorld(worldStatistics);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return ((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics, BuilderType>)builder).build();
    }
    
    public static SparkProtos.RollingAverageValues rollingAvgProto(final DoubleAverageInfo info) {
        return ((GeneratedMessageLite.Builder<SparkProtos.RollingAverageValues, BuilderType>)SparkProtos.RollingAverageValues.newBuilder().setMean(info.mean()).setMax(info.max()).setMin(info.min()).setMedian(info.median()).setPercentile95(info.percentile95th())).build();
    }
}
