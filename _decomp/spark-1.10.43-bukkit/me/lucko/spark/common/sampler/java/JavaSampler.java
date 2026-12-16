// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.java;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import java.util.function.IntPredicate;
import me.lucko.spark.common.sampler.SamplerMode;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.common.sampler.node.MergeMode;
import me.lucko.spark.common.sampler.aggregator.DataAggregator;
import me.lucko.spark.proto.SparkSamplerProtos;
import me.lucko.spark.common.sampler.Sampler;
import me.lucko.spark.common.ws.ViewerSocket;
import java.lang.management.ThreadInfo;
import me.lucko.spark.common.sampler.window.WindowStatisticsCollector;
import java.util.concurrent.TimeUnit;
import me.lucko.spark.common.sampler.window.ProfilingWindowUtils;
import me.lucko.spark.common.tick.TickHook;
import java.util.concurrent.ExecutorService;
import java.lang.management.ManagementFactory;
import java.util.concurrent.Executors;
import me.lucko.spark.common.util.SparkThreadFactory;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import me.lucko.spark.common.sampler.SamplerSettings;
import me.lucko.spark.common.SparkPlatform;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import me.lucko.spark.common.sampler.AbstractSampler;

public class JavaSampler extends AbstractSampler implements Runnable
{
    private static final AtomicInteger THREAD_ID;
    private final ScheduledExecutorService workerPool;
    private ScheduledFuture<?> task;
    private ScheduledFuture<?> socketStatisticsTask;
    private final ThreadMXBean threadBean;
    private final JavaDataAggregator dataAggregator;
    private final AtomicInteger lastWindow;
    
    public JavaSampler(final SparkPlatform platform, final SamplerSettings settings, final boolean ignoreSleeping, final boolean ignoreNative) {
        super(platform, settings);
        this.workerPool = Executors.newScheduledThreadPool(6, new ThreadFactoryBuilder().setNameFormat("spark-java-sampler-" + JavaSampler.THREAD_ID.getAndIncrement() + "-%d").setUncaughtExceptionHandler(SparkThreadFactory.EXCEPTION_HANDLER).build());
        this.threadBean = ManagementFactory.getThreadMXBean();
        this.lastWindow = new AtomicInteger();
        this.dataAggregator = new SimpleDataAggregator(this.workerPool, settings.threadGrouper(), settings.interval(), ignoreSleeping, ignoreNative);
    }
    
    public JavaSampler(final SparkPlatform platform, final SamplerSettings settings, final boolean ignoreSleeping, final boolean ignoreNative, final TickHook tickHook, final int tickLengthThreshold) {
        super(platform, settings);
        this.workerPool = Executors.newScheduledThreadPool(6, new ThreadFactoryBuilder().setNameFormat("spark-java-sampler-" + JavaSampler.THREAD_ID.getAndIncrement() + "-%d").setUncaughtExceptionHandler(SparkThreadFactory.EXCEPTION_HANDLER).build());
        this.threadBean = ManagementFactory.getThreadMXBean();
        this.lastWindow = new AtomicInteger();
        this.dataAggregator = new TickedDataAggregator(this.workerPool, settings.threadGrouper(), settings.interval(), ignoreSleeping, ignoreNative, tickHook, tickLengthThreshold);
    }
    
    @Override
    public void start() {
        super.start();
        final TickHook tickHook = this.platform.getTickHook();
        if (tickHook != null) {
            if (this.dataAggregator instanceof TickedDataAggregator) {
                final WindowStatisticsCollector.ExplicitTickCounter counter = this.windowStatisticsCollector.startCountingTicksExplicit(tickHook);
                ((TickedDataAggregator)this.dataAggregator).setTickCounter(counter);
            }
            else {
                this.windowStatisticsCollector.startCountingTicks(tickHook);
            }
        }
        this.windowStatisticsCollector.recordWindowStartTime(ProfilingWindowUtils.unixMillisToWindow(this.startTime));
        this.task = this.workerPool.scheduleAtFixedRate(this, 0L, this.interval, TimeUnit.MICROSECONDS);
    }
    
    @Override
    public void stop(final boolean cancelled) {
        super.stop(cancelled);
        this.task.cancel(false);
        if (this.socketStatisticsTask != null) {
            this.socketStatisticsTask.cancel(false);
        }
        if (!cancelled) {
            this.windowStatisticsCollector.measureNow(this.lastWindow.get());
        }
        this.workerPool.shutdown();
    }
    
    @Override
    public void run() {
        try {
            final long time = System.currentTimeMillis();
            if (this.autoEndTime != -1L && this.autoEndTime <= time) {
                this.stop(false);
                this.future.complete(this);
                return;
            }
            final int window = ProfilingWindowUtils.unixMillisToWindow(time);
            final ThreadInfo[] threadDumps = this.threadDumper.dumpThreads(this.threadBean);
            this.workerPool.execute(new InsertDataTask(threadDumps, window));
        }
        catch (final Throwable t) {
            this.stop(false);
            this.future.completeExceptionally(t);
        }
    }
    
    @Override
    public void attachSocket(final ViewerSocket socket) {
        super.attachSocket(socket);
        if (this.socketStatisticsTask == null) {
            this.socketStatisticsTask = this.workerPool.scheduleAtFixedRate(() -> rec$.sendStatisticsToSocket(), 10L, 10L, TimeUnit.SECONDS);
        }
    }
    
    @Override
    public SparkSamplerProtos.SamplerData toProto(final SparkPlatform platform, final Sampler.ExportProps exportProps) {
        final SparkSamplerProtos.SamplerData.Builder proto = SparkSamplerProtos.SamplerData.newBuilder();
        if (exportProps.channelInfo() != null) {
            proto.setChannelInfo(exportProps.channelInfo());
        }
        this.writeMetadataToProto(proto, platform, exportProps.creator(), exportProps.comment(), this.dataAggregator);
        this.writeDataToProto(proto, this.dataAggregator, exportProps.mergeMode().get(), exportProps.classSourceLookup().get());
        return ((GeneratedMessageLite.Builder<SparkSamplerProtos.SamplerData, BuilderType>)proto).build();
    }
    
    @Override
    public SamplerMode getMode() {
        return SamplerMode.EXECUTION;
    }
    
    static {
        THREAD_ID = new AtomicInteger(0);
    }
    
    private final class InsertDataTask implements Runnable
    {
        private final ThreadInfo[] threadDumps;
        private final int window;
        
        InsertDataTask(final ThreadInfo[] threadDumps, final int window) {
            this.threadDumps = threadDumps;
            this.window = window;
        }
        
        @Override
        public void run() {
            for (final ThreadInfo threadInfo : this.threadDumps) {
                if (threadInfo.getThreadName() != null) {
                    if (threadInfo.getStackTrace() != null) {
                        JavaSampler.this.dataAggregator.insertData(threadInfo, this.window);
                    }
                }
            }
            final int previousWindow = JavaSampler.this.lastWindow.getAndUpdate(previous -> Math.max(this.window, previous));
            if (previousWindow != 0 && previousWindow != this.window) {
                JavaSampler.this.windowStatisticsCollector.recordWindowStartTime(this.window);
                JavaSampler.this.windowStatisticsCollector.measureNow(previousWindow);
                final IntPredicate predicate = ProfilingWindowUtils.keepHistoryBefore(this.window);
                JavaSampler.this.dataAggregator.pruneData(predicate);
                JavaSampler.this.windowStatisticsCollector.pruneStatistics(predicate);
                JavaSampler.this.workerPool.execute(() -> {
                    final Object this$0 = JavaSampler.this;
                    rec$.processWindowRotate();
                });
            }
        }
    }
}
