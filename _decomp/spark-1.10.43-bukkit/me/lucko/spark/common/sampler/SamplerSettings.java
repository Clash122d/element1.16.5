// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler;

public class SamplerSettings
{
    private final int interval;
    private final ThreadDumper threadDumper;
    private final ThreadGrouper threadGrouper;
    private final long autoEndTime;
    private final boolean runningInBackground;
    
    public SamplerSettings(final int interval, final ThreadDumper threadDumper, final ThreadGrouper threadGrouper, final long autoEndTime, final boolean runningInBackground) {
        this.interval = interval;
        this.threadDumper = threadDumper;
        this.threadGrouper = threadGrouper;
        this.autoEndTime = autoEndTime;
        this.runningInBackground = runningInBackground;
    }
    
    public int interval() {
        return this.interval;
    }
    
    public ThreadDumper threadDumper() {
        return this.threadDumper;
    }
    
    public ThreadGrouper threadGrouper() {
        return this.threadGrouper;
    }
    
    public long autoEndTime() {
        return this.autoEndTime;
    }
    
    public boolean runningInBackground() {
        return this.runningInBackground;
    }
}
