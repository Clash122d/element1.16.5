// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Collection;
import java.util.ArrayList;

public class CacheTQ implements Cache
{
    static final String TYPE_NAME = "TQ";
    private final Cache lru;
    private final Cache fifo;
    private final SmallLRUCache<Integer, Object> recentlyUsed;
    private int lastUsed;
    private int maxMemory;
    
    CacheTQ(final CacheWriter cacheWriter, final int maxMemory) {
        this.recentlyUsed = SmallLRUCache.newInstance(1024);
        this.lastUsed = -1;
        this.maxMemory = maxMemory;
        this.lru = new CacheLRU(cacheWriter, (int)(maxMemory * 0.8), false);
        this.fifo = new CacheLRU(cacheWriter, (int)(maxMemory * 0.2), true);
        this.setMaxMemory(4 * maxMemory);
    }
    
    @Override
    public void clear() {
        this.lru.clear();
        this.fifo.clear();
        this.recentlyUsed.clear();
        this.lastUsed = -1;
    }
    
    @Override
    public CacheObject find(final int n) {
        CacheObject cacheObject = this.lru.find(n);
        if (cacheObject == null) {
            cacheObject = this.fifo.find(n);
        }
        return cacheObject;
    }
    
    @Override
    public CacheObject get(final int lastUsed) {
        final CacheObject find = this.lru.find(lastUsed);
        if (find != null) {
            return find;
        }
        final CacheObject find2 = this.fifo.find(lastUsed);
        if (find2 != null && !find2.isStream()) {
            if (this.recentlyUsed.get(lastUsed) != null) {
                if (this.lastUsed != lastUsed) {
                    this.fifo.remove(lastUsed);
                    this.lru.put(find2);
                }
            }
            else {
                this.recentlyUsed.put(lastUsed, this);
            }
            this.lastUsed = lastUsed;
        }
        return find2;
    }
    
    @Override
    public ArrayList<CacheObject> getAllChanged() {
        final ArrayList<CacheObject> allChanged = this.lru.getAllChanged();
        final ArrayList<CacheObject> allChanged2 = this.fifo.getAllChanged();
        final ArrayList list = new ArrayList(allChanged.size() + allChanged2.size());
        list.addAll((Collection)allChanged);
        list.addAll((Collection)allChanged2);
        return (ArrayList<CacheObject>)list;
    }
    
    @Override
    public int getMaxMemory() {
        return this.maxMemory;
    }
    
    @Override
    public int getMemory() {
        return this.lru.getMemory() + this.fifo.getMemory();
    }
    
    @Override
    public void put(final CacheObject cacheObject) {
        if (cacheObject.isStream()) {
            this.fifo.put(cacheObject);
        }
        else if (this.recentlyUsed.get(cacheObject.getPos()) != null) {
            this.lru.put(cacheObject);
        }
        else {
            this.fifo.put(cacheObject);
            this.lastUsed = cacheObject.getPos();
        }
    }
    
    @Override
    public boolean remove(final int i) {
        boolean b = this.lru.remove(i);
        if (!b) {
            b = this.fifo.remove(i);
        }
        this.recentlyUsed.remove(i);
        return b;
    }
    
    @Override
    public void setMaxMemory(final int maxMemory) {
        this.maxMemory = maxMemory;
        this.lru.setMaxMemory((int)(maxMemory * 0.8));
        this.fifo.setMaxMemory((int)(maxMemory * 0.2));
        this.recentlyUsed.setMaxSize(4 * maxMemory);
    }
    
    @Override
    public CacheObject update(final int n, final CacheObject cacheObject) {
        if (this.lru.find(n) != null) {
            return this.lru.update(n, cacheObject);
        }
        return this.fifo.update(n, cacheObject);
    }
}
