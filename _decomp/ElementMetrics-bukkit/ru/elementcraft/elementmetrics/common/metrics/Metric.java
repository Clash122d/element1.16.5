// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics;

public interface Metric
{
    String getName();
    
    Object calculateValue(final long start, final long end, final int day);
}
