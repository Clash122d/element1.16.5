// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.async;

import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.common.sampler.node.ThreadNode;
import me.lucko.spark.proto.SparkSamplerProtos;
import me.lucko.spark.common.sampler.ThreadGrouper;
import me.lucko.spark.common.sampler.node.StackTraceNode;
import me.lucko.spark.common.sampler.aggregator.AbstractDataAggregator;

public class AsyncDataAggregator extends AbstractDataAggregator
{
    private static final StackTraceNode.Describer<AsyncStackTraceElement> STACK_TRACE_DESCRIBER;
    
    protected AsyncDataAggregator(final ThreadGrouper threadGrouper) {
        super(threadGrouper);
    }
    
    @Override
    public SparkSamplerProtos.SamplerMetadata.DataAggregator getMetadata() {
        return ((GeneratedMessageLite.Builder<SparkSamplerProtos.SamplerMetadata.DataAggregator, BuilderType>)SparkSamplerProtos.SamplerMetadata.DataAggregator.newBuilder().setType(SparkSamplerProtos.SamplerMetadata.DataAggregator.Type.SIMPLE).setThreadGrouper(this.threadGrouper.asProto())).build();
    }
    
    public void insertData(final ProfileSegment element, final int window) {
        try {
            final ThreadNode node = this.getNode(this.threadGrouper.getGroup(element.getNativeThreadId(), element.getThreadName()));
            node.log(AsyncDataAggregator.STACK_TRACE_DESCRIBER, element.getStackTrace(), element.getValue(), window);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        STACK_TRACE_DESCRIBER = ((element, parent) -> new StackTraceNode.Description(element.getClassName(), element.getMethodName(), element.getMethodDescription()));
    }
}
