// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.io.Serializable;

public interface CacheRegionStatistics extends Serializable
{
    public static final long NO_EXTENDED_STAT_SUPPORT_RETURN = Long.MIN_VALUE;
    
    String getRegionName();
    
    long getPutCount();
    
    long getHitCount();
    
    long getMissCount();
    
    long getElementCountInMemory();
    
    long getElementCountOnDisk();
    
    long getSizeInMemory();
}
