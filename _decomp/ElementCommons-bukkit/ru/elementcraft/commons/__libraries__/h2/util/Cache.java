// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.ArrayList;

public interface Cache
{
    ArrayList<CacheObject> getAllChanged();
    
    void clear();
    
    CacheObject get(final int p0);
    
    void put(final CacheObject p0);
    
    CacheObject update(final int p0, final CacheObject p1);
    
    boolean remove(final int p0);
    
    CacheObject find(final int p0);
    
    void setMaxMemory(final int p0);
    
    int getMaxMemory();
    
    int getMemory();
}
