// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics;

public class EmptyMetric implements Metric
{
    @Override
    public String getName() {
        return "";
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        return "";
    }
}
