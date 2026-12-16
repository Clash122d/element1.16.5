// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler;

import me.lucko.spark.common.sampler.java.JavaSampler;
import me.lucko.spark.common.sampler.async.AsyncSampler;
import me.lucko.spark.common.sampler.async.SampleCollector;
import me.lucko.spark.common.sampler.async.AsyncProfilerAccess;
import me.lucko.spark.common.SparkPlatform;
import java.util.concurrent.TimeUnit;
import me.lucko.spark.common.tick.TickHook;

public class SamplerBuilder
{
    private SamplerMode mode;
    private double samplingInterval;
    private boolean ignoreSleeping;
    private boolean ignoreNative;
    private boolean useAsyncProfiler;
    private boolean allocLiveOnly;
    private long autoEndTime;
    private boolean background;
    private ThreadDumper threadDumper;
    private ThreadGrouper threadGrouper;
    private int ticksOver;
    private TickHook tickHook;
    
    public SamplerBuilder() {
        this.mode = SamplerMode.EXECUTION;
        this.samplingInterval = -1.0;
        this.ignoreSleeping = false;
        this.ignoreNative = false;
        this.useAsyncProfiler = true;
        this.allocLiveOnly = false;
        this.autoEndTime = -1L;
        this.background = false;
        this.threadDumper = ThreadDumper.ALL;
        this.threadGrouper = ThreadGrouper.BY_NAME;
        this.ticksOver = -1;
        this.tickHook = null;
    }
    
    public SamplerBuilder mode(final SamplerMode mode) {
        this.mode = mode;
        return this;
    }
    
    public SamplerBuilder samplingInterval(final double samplingInterval) {
        this.samplingInterval = samplingInterval;
        return this;
    }
    
    public SamplerBuilder completeAfter(final long timeout, final TimeUnit unit) {
        if (timeout <= 0L) {
            throw new IllegalArgumentException("timeout > 0");
        }
        this.autoEndTime = System.currentTimeMillis() + unit.toMillis(timeout);
        return this;
    }
    
    public SamplerBuilder background(final boolean background) {
        this.background = background;
        return this;
    }
    
    public SamplerBuilder threadDumper(final ThreadDumper threadDumper) {
        this.threadDumper = threadDumper;
        return this;
    }
    
    public SamplerBuilder threadGrouper(final ThreadGrouper threadGrouper) {
        this.threadGrouper = threadGrouper;
        return this;
    }
    
    public SamplerBuilder ticksOver(final int ticksOver, final TickHook tickHook) {
        this.ticksOver = ticksOver;
        this.tickHook = tickHook;
        return this;
    }
    
    public SamplerBuilder ignoreSleeping(final boolean ignoreSleeping) {
        this.ignoreSleeping = ignoreSleeping;
        return this;
    }
    
    public SamplerBuilder ignoreNative(final boolean ignoreNative) {
        this.ignoreNative = ignoreNative;
        return this;
    }
    
    public SamplerBuilder forceJavaSampler(final boolean forceJavaSampler) {
        this.useAsyncProfiler = !forceJavaSampler;
        return this;
    }
    
    public SamplerBuilder allocLiveOnly(final boolean allocLiveOnly) {
        this.allocLiveOnly = allocLiveOnly;
        return this;
    }
    
    public Sampler start(final SparkPlatform platform) throws UnsupportedOperationException {
        if (this.samplingInterval <= 0.0) {
            throw new IllegalArgumentException("samplingInterval = " + this.samplingInterval);
        }
        final boolean onlyTicksOverMode = this.ticksOver != -1 && this.tickHook != null;
        final boolean canUseAsyncProfiler = this.useAsyncProfiler && !onlyTicksOverMode && !this.ignoreSleeping && !this.ignoreNative && AsyncProfilerAccess.getInstance(platform).checkSupported(platform);
        if (this.mode == SamplerMode.ALLOCATION && (!canUseAsyncProfiler || !AsyncProfilerAccess.getInstance(platform).checkAllocationProfilingSupported(platform))) {
            throw new UnsupportedOperationException("Allocation profiling is not supported on your system. Check the console for more info.");
        }
        final int interval = (int)((this.mode == SamplerMode.EXECUTION) ? (this.samplingInterval * 1000.0) : this.samplingInterval);
        final SamplerSettings settings = new SamplerSettings(interval, this.threadDumper, this.threadGrouper, this.autoEndTime, this.background);
        Sampler sampler;
        if (this.mode == SamplerMode.ALLOCATION) {
            sampler = new AsyncSampler(platform, settings, new SampleCollector.Allocation(interval, this.allocLiveOnly));
        }
        else if (canUseAsyncProfiler) {
            sampler = new AsyncSampler(platform, settings, new SampleCollector.Execution(interval));
        }
        else if (onlyTicksOverMode) {
            sampler = new JavaSampler(platform, settings, this.ignoreSleeping, this.ignoreNative, this.tickHook, this.ticksOver);
        }
        else {
            sampler = new JavaSampler(platform, settings, this.ignoreSleeping, this.ignoreNative);
        }
        sampler.start();
        return sampler;
    }
}
