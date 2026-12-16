// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.api.statistic;

import org.jetbrains.annotations.NotNull;
import java.time.Duration;

public interface StatisticWindow
{
    Duration length();
    
    public enum CpuUsage implements StatisticWindow
    {
        SECONDS_10(Duration.ofSeconds(10L)), 
        MINUTES_1(Duration.ofMinutes(1L)), 
        MINUTES_15(Duration.ofMinutes(15L));
        
        private final Duration value;
        
        private CpuUsage(final Duration value) {
            this.value = value;
        }
        
        @NotNull
        @Override
        public Duration length() {
            return this.value;
        }
    }
    
    public enum TicksPerSecond implements StatisticWindow
    {
        SECONDS_5(Duration.ofSeconds(5L)), 
        SECONDS_10(Duration.ofSeconds(10L)), 
        MINUTES_1(Duration.ofMinutes(1L)), 
        MINUTES_5(Duration.ofMinutes(5L)), 
        MINUTES_15(Duration.ofMinutes(15L));
        
        private final Duration value;
        
        private TicksPerSecond(final Duration value) {
            this.value = value;
        }
        
        @NotNull
        @Override
        public Duration length() {
            return this.value;
        }
    }
    
    public enum MillisPerTick implements StatisticWindow
    {
        SECONDS_10(Duration.ofSeconds(10L)), 
        MINUTES_1(Duration.ofMinutes(1L)), 
        MINUTES_5(Duration.ofMinutes(5L));
        
        private final Duration value;
        
        private MillisPerTick(final Duration value) {
            this.value = value;
        }
        
        @NotNull
        @Override
        public Duration length() {
            return this.value;
        }
    }
}
