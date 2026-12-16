// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.api;

import me.lucko.spark.common.monitor.memory.GarbageCollectorStatistics;
import me.lucko.spark.api.gc.GarbageCollector;

public class GarbageCollectorInfo implements GarbageCollector
{
    private final String name;
    private final long totalCollections;
    private final long totalTime;
    private final double averageTime;
    private final long averageFrequency;
    
    public GarbageCollectorInfo(final String name, final GarbageCollectorStatistics stats, final long serverUptime) {
        this.name = name;
        this.totalCollections = stats.getCollectionCount();
        this.totalTime = stats.getCollectionTime();
        this.averageTime = stats.getAverageCollectionTime();
        this.averageFrequency = stats.getAverageCollectionFrequency(serverUptime);
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public long totalCollections() {
        return this.totalCollections;
    }
    
    @Override
    public long totalTime() {
        return this.totalTime;
    }
    
    @Override
    public double avgTime() {
        return this.averageTime;
    }
    
    @Override
    public long avgFrequency() {
        return this.averageFrequency;
    }
}
