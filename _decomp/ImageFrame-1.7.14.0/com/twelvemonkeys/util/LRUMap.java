// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.Map;

public class LRUMap<K, V> extends LinkedMap<K, V> implements ExpiringMap<K, V>
{
    private int maxSize;
    private float trimFactor;
    
    public LRUMap() {
        super(null, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
    }
    
    public LRUMap(final int maxSize) {
        super(null, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
        this.setMaxSize(maxSize);
    }
    
    public LRUMap(final Map<? extends K, ? extends V> map) {
        super(map, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
    }
    
    public LRUMap(final Map<? extends K, ? extends V> map, final int maxSize) {
        super(map, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
        this.setMaxSize(maxSize);
    }
    
    public LRUMap(final Map<K, Map.Entry<K, V>> map, final Map<? extends K, ? extends V> map2, final int maxSize) {
        super(map, map2, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
        this.setMaxSize(maxSize);
    }
    
    public int getMaxSize() {
        return this.maxSize;
    }
    
    public void setMaxSize(final int maxSize) {
        if (maxSize < 0) {
            throw new IllegalArgumentException("max size must be positive");
        }
        this.maxSize = maxSize;
        while (this.size() > this.maxSize) {
            this.removeLRU();
        }
    }
    
    public float getTrimFactor() {
        return this.trimFactor;
    }
    
    public void setTrimFactor(final float trimFactor) {
        if (trimFactor < 0.0f || trimFactor >= 1.0f) {
            throw new IllegalArgumentException("trim factor must be between 0 and 1");
        }
        this.trimFactor = trimFactor;
    }
    
    @Override
    protected boolean removeEldestEntry(final Map.Entry entry) {
        if (this.size() >= this.maxSize) {
            this.removeLRU();
        }
        return false;
    }
    
    @Override
    protected Map.Entry<K, V> removeEntry(final Map.Entry<K, V> entry) {
        final Map.Entry<K, V> removeEntry = super.removeEntry(entry);
        this.processRemoved(entry);
        return removeEntry;
    }
    
    @Override
    public void processRemoved(final Map.Entry<K, V> entry) {
    }
    
    public void removeLRU() {
        int n = (int)Math.max(this.size() * this.trimFactor, 1.0f);
        while (n-- > 0) {
            this.removeEntry(this.head.next);
        }
    }
}
