// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.monitor.tick;

import me.lucko.spark.lib.adventure.text.Component;

public interface ReportPredicate
{
    boolean shouldReport(final double p0, final double p1, final double p2);
    
    Component monitoringStartMessage();
    
    public static final class PercentageChangeGt implements ReportPredicate
    {
        private final double threshold;
        
        public PercentageChangeGt(final double threshold) {
            this.threshold = threshold;
        }
        
        @Override
        public boolean shouldReport(final double duration, final double increaseFromAvg, final double percentageChange) {
            return increaseFromAvg > 0.0 && percentageChange > this.threshold;
        }
        
        @Override
        public Component monitoringStartMessage() {
            return Component.text("Starting now, any ticks with >" + this.threshold + "% increase in duration compared to the average will be reported.");
        }
    }
    
    public static final class DurationGt implements ReportPredicate
    {
        private final double threshold;
        
        public DurationGt(final double threshold) {
            this.threshold = threshold;
        }
        
        @Override
        public boolean shouldReport(final double duration, final double increaseFromAvg, final double percentageChange) {
            return increaseFromAvg > 0.0 && duration > this.threshold;
        }
        
        @Override
        public Component monitoringStartMessage() {
            return Component.text("Starting now, any ticks with duration >" + this.threshold + " will be reported.");
        }
    }
}
