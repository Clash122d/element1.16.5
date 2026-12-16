// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.benchmark;

import java.util.function.Function;
import java.util.stream.LongStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.List;

public class BenchmarkResult
{
    public static HashMap<String, StageResult> calculate(final List<BenchmarkIteration> iterations) {
        final LinkedHashMap<String, StageResult> resultMap = new LinkedHashMap<String, StageResult>();
        for (final BenchmarkIteration iteration : iterations) {
            for (final BenchmarkStage stage : iteration.stages) {
                if (!resultMap.containsKey(stage.name)) {
                    resultMap.put(stage.name, new StageResult());
                }
                if (stage.getElapsedTime() > 0L) {
                    resultMap.get(stage.name).add(stage.getElapsedTime());
                }
            }
        }
        return resultMap;
    }
    
    static class StageResult
    {
        List<Long> elapsed;
        
        StageResult() {
            this.elapsed = new ArrayList<Long>();
        }
        
        public long getMax() {
            return this.elapsed.stream().flatMapToLong((Function<? super Object, ? extends LongStream>)LongStream::of).max().orElse(-1L);
        }
        
        public long getMin() {
            return this.elapsed.stream().flatMapToLong((Function<? super Object, ? extends LongStream>)LongStream::of).min().orElse(-1L);
        }
        
        public double getAvg() {
            return this.elapsed.stream().flatMapToLong((Function<? super Object, ? extends LongStream>)LongStream::of).average().orElse(-1.0);
        }
        
        public int getStarts() {
            return this.elapsed.size();
        }
        
        public void add(final long elapsedTime) {
            this.elapsed.add(elapsedTime);
        }
    }
}
