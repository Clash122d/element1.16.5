// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.io.Serializable;

public interface EntityStatistics extends CacheableDataStatistics, Serializable
{
    long getDeleteCount();
    
    long getInsertCount();
    
    long getUpdateCount();
    
    long getLoadCount();
    
    long getFetchCount();
    
    long getOptimisticFailureCount();
}
