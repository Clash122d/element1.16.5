// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.window;

import java.util.concurrent.atomic.LongAdder;
import java.util.HashMap;
import java.util.stream.IntStream;
import me.lucko.spark.common.sampler.node.ThreadNode;
import java.util.List;
import java.util.Map;
import java.util.function.LongToDoubleFunction;

public class ProtoTimeEncoder
{
    private final LongToDoubleFunction valueTransformer;
    private final int[] keys;
    private final Map<Integer, Integer> keysToIndex;
    
    public ProtoTimeEncoder(final LongToDoubleFunction valueTransformer, final List<ThreadNode> sourceData) {
        this.valueTransformer = valueTransformer;
        int i = 0;
        this.keys = sourceData.stream().map(n -> n.getTimeWindows().stream().mapToInt(i -> i)).reduce(IntStream.empty(), IntStream::concat).distinct().sorted().toArray();
        this.keysToIndex = new HashMap<Integer, Integer>(this.keys.length);
        for (i = 0; i < this.keys.length; ++i) {
            this.keysToIndex.put(this.keys[i], i);
        }
    }
    
    public int[] getKeys() {
        return this.keys;
    }
    
    public double[] encode(final Map<Integer, LongAdder> times) {
        final double[] array = new double[this.keys.length];
        times.forEach((key, value) -> {
            final Integer idx = this.keysToIndex.get(key);
            if (idx == null) {
                new RuntimeException("No index for key " + key + " in " + this.keysToIndex.keySet());
                throw;
            }
            else {
                array[idx] = this.valueTransformer.applyAsDouble(value.longValue());
                return;
            }
        });
        return array;
    }
}
