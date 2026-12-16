// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.io.Serializable;

public interface CacheableDataStatistics extends Serializable
{
    public static final long NOT_CACHED_COUNT = Long.MIN_VALUE;
    
    String getCacheRegionName();
    
    long getCachePutCount();
    
    long getCacheHitCount();
    
    long getCacheMissCount();
}
