// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.io.Serializable;

public interface CollectionStatistics extends CacheableDataStatistics, Serializable
{
    long getLoadCount();
    
    long getFetchCount();
    
    long getRecreateCount();
    
    long getRemoveCount();
    
    long getUpdateCount();
}
