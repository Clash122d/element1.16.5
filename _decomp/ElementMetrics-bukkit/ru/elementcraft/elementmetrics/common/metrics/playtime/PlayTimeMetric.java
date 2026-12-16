// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.playtime;

public interface PlayTimeMetric
{
    String getName();
    
    Object calculateValue(final long start, final long end, final String serverName, final int day);
}
