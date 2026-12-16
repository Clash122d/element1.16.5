// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.timing;

import java.util.concurrent.ConcurrentHashMap;
import com.comphenix.protocol.PacketType;
import java.util.Map;

public class PluginTimingTracker implements TimingTracker
{
    private final Map<PacketType, StatisticsStream> statistics;
    private volatile boolean hasReceivedData;
    
    public PluginTimingTracker() {
        this.statistics = new ConcurrentHashMap<PacketType, StatisticsStream>();
        this.hasReceivedData = false;
    }
    
    @Override
    public void track(final PacketType packetType, final Runnable runnable) {
        final long startTime = System.nanoTime();
        runnable.run();
        final long endTime = System.nanoTime();
        this.statistics.computeIfAbsent(packetType, key -> new StatisticsStream()).observe((double)(endTime - startTime));
        this.hasReceivedData = true;
    }
    
    public boolean hasReceivedData() {
        return this.hasReceivedData;
    }
    
    public Map<PacketType, StatisticsStream> getStatistics() {
        return this.statistics;
    }
}
