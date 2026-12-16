// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.benchmark;

import java.util.HashMap;

public class Benchmark
{
    static HashMap<String, BenchmarkChannel> benchmarks;
    static int iterationCount;
    static boolean enabled;
    
    public static void stopAt(final int iterationCount) {
        Benchmark.iterationCount = iterationCount;
    }
    
    public static void enable() {
        Benchmark.enabled = true;
    }
    
    public static void disable() {
        Benchmark.enabled = false;
    }
    
    public static BenchmarkChannel getChannel(final String name) {
        if (!Benchmark.benchmarks.containsKey(name)) {
            Benchmark.benchmarks.put(name, new BenchmarkChannel());
        }
        return Benchmark.benchmarks.get(name);
    }
    
    public static void stage(final String channel, final String stage) {
        if (!Benchmark.enabled) {
            return;
        }
        final long time = System.nanoTime();
        getChannel(channel).newStage(stage, time);
    }
    
    public static void newIteration(final String channel) {
        if (!Benchmark.enabled) {
            return;
        }
        final long time = System.nanoTime();
        stop(channel, time);
        if (Benchmark.iterationCount < getChannel(channel).iterations.size()) {
            print(channel);
            return;
        }
        getChannel(channel).newIteration(time);
    }
    
    public static void print(final String channel) {
        if (!Benchmark.enabled) {
            return;
        }
        getChannel(channel).print(channel);
        removeChannel(channel);
    }
    
    protected static void stop(final String channel, final long time) {
        if (!Benchmark.enabled) {
            return;
        }
        getChannel(channel).stopLastStage(time);
    }
    
    private static void removeChannel(final String channel) {
        if (!Benchmark.enabled) {
            return;
        }
        Benchmark.benchmarks.remove(channel);
    }
    
    static {
        Benchmark.benchmarks = new HashMap<String, BenchmarkChannel>();
        Benchmark.iterationCount = 200;
        Benchmark.enabled = true;
    }
}
