// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import org.bukkit.entity.Entity;
import java.util.List;
import java.util.Set;
import java.util.Map;

public interface IDataWatcher extends Iterable<WrappedWatchableObject>
{
    Map<Integer, WrappedWatchableObject> asMap();
    
    Set<Integer> getIndexes();
    
    List<WrappedWatchableObject> getWatchableObjects();
    
    int size();
    
    WrappedWatchableObject getWatchableObject(final int p0);
    
    WrappedWatchableObject remove(final int p0);
    
    boolean hasIndex(final int p0);
    
    void clear();
    
    Object getObject(final int p0);
    
    Object getObject(final WrappedDataWatcher.WrappedDataWatcherObject p0);
    
    void setObject(final WrappedDataWatcher.WrappedDataWatcherObject p0, final WrappedWatchableObject p1, final boolean p2);
    
    void setObject(final WrappedDataWatcher.WrappedDataWatcherObject p0, final Object p1, final boolean p2);
    
    IDataWatcher deepClone();
    
    Object getHandle();
    
    @Deprecated
    Entity getEntity();
    
    @Deprecated
    void setEntity(final Entity p0);
}
