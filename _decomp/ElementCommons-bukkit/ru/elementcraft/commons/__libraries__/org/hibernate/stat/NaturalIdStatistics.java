// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.io.Serializable;

public interface NaturalIdStatistics extends CacheableDataStatistics, Serializable
{
    long getExecutionCount();
    
    long getExecutionAvgTime();
    
    long getExecutionMaxTime();
    
    long getExecutionMinTime();
}
