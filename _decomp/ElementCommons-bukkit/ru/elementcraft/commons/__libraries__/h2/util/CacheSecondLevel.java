// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.ArrayList;
import java.util.Map;

class CacheSecondLevel implements Cache
{
    private final Cache baseCache;
    private final Map<Integer, CacheObject> map;
    
    CacheSecondLevel(final Cache baseCache, final Map<Integer, CacheObject> map) {
        this.baseCache = baseCache;
        this.map = map;
    }
    
    @Override
    public void clear() {
        this.map.clear();
        this.baseCache.clear();
    }
    
    @Override
    public CacheObject find(final int i) {
        CacheObject find = this.baseCache.find(i);
        if (find == null) {
            find = this.map.get(i);
        }
        return find;
    }
    
    @Override
    public CacheObject get(final int i) {
        CacheObject value = this.baseCache.get(i);
        if (value == null) {
            value = this.map.get(i);
        }
        return value;
    }
    
    @Override
    public ArrayList<CacheObject> getAllChanged() {
        return this.baseCache.getAllChanged();
    }
    
    @Override
    public int getMaxMemory() {
        return this.baseCache.getMaxMemory();
    }
    
    @Override
    public int getMemory() {
        return this.baseCache.getMemory();
    }
    
    @Override
    public void put(final CacheObject cacheObject) {
        this.baseCache.put(cacheObject);
        this.map.put(cacheObject.getPos(), cacheObject);
    }
    
    @Override
    public boolean remove(final int i) {
        return this.baseCache.remove(i) | this.map.remove(i) != null;
    }
    
    @Override
    public void setMaxMemory(final int maxMemory) {
        this.baseCache.setMaxMemory(maxMemory);
    }
    
    @Override
    public CacheObject update(final int i, final CacheObject cacheObject) {
        final CacheObject update = this.baseCache.update(i, cacheObject);
        this.map.put(i, cacheObject);
        return update;
    }
}
