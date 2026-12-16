// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.async;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.common.sampler.node.MergeMode;
import me.lucko.spark.common.sampler.aggregator.DataAggregator;
import me.lucko.spark.proto.SparkSamplerProtos;
import me.lucko.spark.common.sampler.Sampler;
import me.lucko.spark.common.sampler.SamplerMode;
import me.lucko.spark.common.ws.ViewerSocket;
import java.util.function.IntPredicate;
import me.lucko.spark.common.tick.TickHook;
import java.util.concurrent.TimeUnit;
import me.lucko.spark.common.sampler.window.ProfilingWindowUtils;
import java.util.concurrent.Executors;
import me.lucko.spark.common.util.SparkThreadFactory;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import me.lucko.spark.common.sampler.SamplerSettings;
import me.lucko.spark.common.SparkPlatform;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import me.lucko.spark.common.sampler.AbstractSampler;

public class AsyncSampler extends AbstractSampler
{
    private final SampleCollector<?> sampleCollector;
    private final AsyncProfilerAccess profilerAccess;
    private final AsyncDataAggregator dataAggregator;
    private final Object[] currentJobMutex;
    private AsyncProfilerJob currentJob;
    private ScheduledExecutorService scheduler;
    private ScheduledFuture<?> socketStatisticsTask;
    
    public AsyncSampler(final SparkPlatform platform, final SamplerSettings settings, final SampleCollector<?> collector) {
        super(platform, settings);
        this.currentJobMutex = new Object[0];
        this.sampleCollector = collector;
        this.profilerAccess = AsyncProfilerAccess.getInstance(platform);
        this.dataAggregator = new AsyncDataAggregator(settings.threadGrouper());
        this.scheduler = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryBuilder().setNameFormat("spark-async-sampler-worker-thread").setUncaughtExceptionHandler(SparkThreadFactory.EXCEPTION_HANDLER).build());
    }
    
    @Override
    public void start() {
        super.start();
        final TickHook tickHook = this.platform.getTickHook();
        if (tickHook != null) {
            this.windowStatisticsCollector.startCountingTicks(tickHook);
        }
        final int window = ProfilingWindowUtils.windowNow();
        final AsyncProfilerJob job = this.profilerAccess.startNewProfilerJob();
        job.init(this.platform, this.sampleCollector, this.threadDumper, window, this.background);
        job.start();
        this.windowStatisticsCollector.recordWindowStartTime(window);
        this.currentJob = job;
        final boolean shouldNotRotate = this.sampleCollector instanceof SampleCollector.Allocation && ((SampleCollector.Allocation)this.sampleCollector).isLiveOnly();
        if (!shouldNotRotate) {
            this.scheduler.scheduleAtFixedRate(this::rotateProfilerJob, 60L, 60L, TimeUnit.SECONDS);
        }
        this.recordInitialGcStats();
        this.scheduleTimeout();
    }
    
    private void rotateProfilerJob() {
        try {
            synchronized (this.currentJobMutex) {
                final AsyncProfilerJob previousJob = this.currentJob;
                if (previousJob == null) {
                    return;
                }
                try {
                    previousJob.stop();
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
                final int window = previousJob.getWindow() + 1;
                final AsyncProfilerJob newJob = this.profilerAccess.startNewProfilerJob();
                newJob.init(this.platform, this.sampleCollector, this.threadDumper, window, this.background);
                newJob.start();
                this.windowStatisticsCollector.recordWindowStartTime(window);
                this.currentJob = newJob;
                try {
                    this.windowStatisticsCollector.measureNow(previousJob.getWindow());
                }
                catch (final Exception e2) {
                    e2.printStackTrace();
                }
                previousJob.aggregate(this.dataAggregator);
                final IntPredicate predicate = ProfilingWindowUtils.keepHistoryBefore(window);
                this.dataAggregator.pruneData(predicate);
                this.windowStatisticsCollector.pruneStatistics(predicate);
                this.scheduler.execute(() -> rec$.processWindowRotate());
            }
        }
        catch (final Throwable e3) {
            e3.printStackTrace();
        }
    }
    
    private void scheduleTimeout() {
        if (this.autoEndTime == -1L) {
            return;
        }
        final long delay = this.autoEndTime - System.currentTimeMillis();
        if (delay <= 0L) {
            return;
        }
        this.scheduler.schedule(() -> {
            this.stop(false);
            this.future.complete(this);
        }, delay, TimeUnit.MILLISECONDS);
    }
    
    @Override
    public void stop(final boolean cancelled) {
        super.stop(cancelled);
        synchronized (this.currentJobMutex) {
            this.currentJob.stop();
            if (!cancelled) {
                this.windowStatisticsCollector.measureNow(this.currentJob.getWindow());
                this.currentJob.aggregate(this.dataAggregator);
            }
            else {
                this.currentJob.deleteOutputFile();
            }
            this.currentJob = null;
        }
        if (this.socketStatisticsTask != null) {
            this.socketStatisticsTask.cancel(false);
        }
        if (this.scheduler != null) {
            this.scheduler.shutdown();
            this.scheduler = null;
        }
    }
    
    @Override
    public void attachSocket(final ViewerSocket socket) {
        super.attachSocket(socket);
        if (this.socketStatisticsTask == null) {
            this.socketStatisticsTask = this.scheduler.scheduleAtFixedRate(() -> rec$.sendStatisticsToSocket(), 10L, 10L, TimeUnit.SECONDS);
        }
    }
    
    @Override
    public SamplerMode getMode() {
        return this.sampleCollector.getMode();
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
}
