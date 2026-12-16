// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.stat;

import java.util.Set;

public interface SessionStatistics
{
    int getEntityCount();
    
    int getCollectionCount();
    
    Set<?> getEntityKeys();
    
    Set<?> getCollectionKeys();
}
