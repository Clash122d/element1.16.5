// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.java;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import java.lang.management.ThreadInfo;
import me.lucko.spark.proto.SparkSamplerProtos;
import me.lucko.spark.common.sampler.ThreadGrouper;
import java.util.concurrent.ExecutorService;

public class SimpleDataAggregator extends JavaDataAggregator
{
    public SimpleDataAggregator(final ExecutorService workerPool, final ThreadGrouper threadGrouper, final int interval, final boolean ignoreSleeping, final boolean ignoreNative) {
        super(workerPool, threadGrouper, interval, ignoreSleeping, ignoreNative);
    }
    
    @Override
    public SparkSamplerProtos.SamplerMetadata.DataAggregator getMetadata() {
        return ((GeneratedMessageLite.Builder<SparkSamplerProtos.SamplerMetadata.DataAggregator, BuilderType>)SparkSamplerProtos.SamplerMetadata.DataAggregator.newBuilder().setType(SparkSamplerProtos.SamplerMetadata.DataAggregator.Type.SIMPLE).setThreadGrouper(this.threadGrouper.asProto())).build();
    }
    
    @Override
    public void insertData(final ThreadInfo threadInfo, final int window) {
        this.writeData(threadInfo, window);
    }
}
