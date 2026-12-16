// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.io.Serializable;

public interface QueryStatistics extends Serializable
{
    long getExecutionCount();
    
    long getExecutionRowCount();
    
    long getExecutionAvgTime();
    
    long getExecutionMaxTime();
    
    long getExecutionMinTime();
    
    long getExecutionTotalTime();
    
    double getExecutionAvgTimeAsDouble();
    
    long getCacheHitCount();
    
    long getCacheMissCount();
    
    long getCachePutCount();
    
    default long getPlanCacheHitCount() {
        return 0L;
    }
    
    default long getPlanCacheMissCount() {
        return 0L;
    }
    
    default long getPlanCompilationTotalMicroseconds() {
        return 0L;
    }
}
