// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.java;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import java.util.Iterator;
import java.util.ArrayList;
import me.lucko.spark.common.sampler.node.ThreadNode;
import java.util.List;
import java.util.concurrent.Executor;
import java.lang.management.ThreadInfo;
import me.lucko.spark.proto.SparkSamplerProtos;
import java.util.concurrent.TimeUnit;
import me.lucko.spark.common.sampler.ThreadGrouper;
import java.util.concurrent.ExecutorService;
import me.lucko.spark.common.sampler.window.WindowStatisticsCollector;
import me.lucko.spark.common.tick.TickHook;

public class TickedDataAggregator extends JavaDataAggregator
{
    private final TickHook tickHook;
    private final long tickLengthThreshold;
    private final int expectedSize;
    private WindowStatisticsCollector.ExplicitTickCounter tickCounter;
    private int currentTick;
    private TickList currentData;
    private final Object mutex;
    
    public TickedDataAggregator(final ExecutorService workerPool, final ThreadGrouper threadGrouper, final int interval, final boolean ignoreSleeping, final boolean ignoreNative, final TickHook tickHook, final int tickLengthThreshold) {
        super(workerPool, threadGrouper, interval, ignoreSleeping, ignoreNative);
        this.currentTick = -1;
        this.currentData = null;
        this.mutex = new Object();
        this.tickHook = tickHook;
        this.tickLengthThreshold = TimeUnit.MILLISECONDS.toMicros(tickLengthThreshold);
        final double intervalMilliseconds = interval / 1000.0;
        this.expectedSize = (int)(50.0 / intervalMilliseconds + 10.0);
    }
    
    public void setTickCounter(final WindowStatisticsCollector.ExplicitTickCounter tickCounter) {
        this.tickCounter = tickCounter;
    }
    
    @Override
    public SparkSamplerProtos.SamplerMetadata.DataAggregator getMetadata() {
        synchronized (this.mutex) {
            this.pushCurrentTick(Runnable::run);
            this.currentData = null;
        }
        return ((GeneratedMessageLite.Builder<SparkSamplerProtos.SamplerMetadata.DataAggregator, BuilderType>)SparkSamplerProtos.SamplerMetadata.DataAggregator.newBuilder().setType(SparkSamplerProtos.SamplerMetadata.DataAggregator.Type.TICKED).setThreadGrouper(this.threadGrouper.asProto()).setTickLengthThreshold(this.tickLengthThreshold).setNumberOfIncludedTicks(this.tickCounter.getTotalCountedTicks())).build();
    }
    
    @Override
    public void insertData(final ThreadInfo threadInfo, final int window) {
        synchronized (this.mutex) {
            final int tick = this.tickHook.getCurrentTick();
            if (this.currentTick != tick || this.currentData == null) {
                this.pushCurrentTick(this.workerPool);
                this.currentTick = tick;
                this.currentData = new TickList(this.expectedSize, window);
            }
            this.currentData.addData(threadInfo);
        }
    }
    
    private void pushCurrentTick(final Executor executor) {
        final TickList currentData = this.currentData;
        if (currentData == null) {
            return;
        }
        final int tickLengthMicros = currentData.getList().size() * this.interval;
        if (tickLengthMicros < this.tickLengthThreshold) {
            return;
        }
        executor.execute(currentData);
        this.tickCounter.increment();
    }
    
    @Override
    public List<ThreadNode> exportData() {
        synchronized (this.mutex) {
            this.pushCurrentTick(Runnable::run);
        }
        return super.exportData();
    }
    
    private final class TickList implements Runnable
    {
        private final List<ThreadInfo> list;
        private final int window;
        
        TickList(final int expectedSize, final int window) {
            this.list = new ArrayList<ThreadInfo>(expectedSize);
            this.window = window;
        }
        
        @Override
        public void run() {
            for (final ThreadInfo data : this.list) {
                TickedDataAggregator.this.writeData(data, this.window);
            }
        }
        
        public List<ThreadInfo> getList() {
            return this.list;
        }
        
        public void addData(final ThreadInfo data) {
            this.list.add(data);
        }
    }
}
