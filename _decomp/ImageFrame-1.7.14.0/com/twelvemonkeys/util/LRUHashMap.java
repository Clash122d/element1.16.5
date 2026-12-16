// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;

public class LRUHashMap<K, V> extends LinkedHashMap<K, V> implements ExpiringMap<K, V>
{
    private int maxSize;
    private float trimFactor;
    
    public LRUHashMap() {
        super(16, 0.75f, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
    }
    
    public LRUHashMap(final int maxSize) {
        super(16, 0.75f, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
        this.setMaxSize(maxSize);
    }
    
    public LRUHashMap(final Map<? extends K, ? extends V> m) {
        super(16, 0.75f, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
        this.putAll(m);
    }
    
    public LRUHashMap(final Map<? extends K, ? extends V> m, final int maxSize) {
        super(16, 0.75f, true);
        this.maxSize = 1000;
        this.trimFactor = 0.01f;
        this.setMaxSize(maxSize);
        this.putAll(m);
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
    protected boolean removeEldestEntry(final Map.Entry<K, V> entry) {
        if (this.size() >= this.maxSize) {
            this.removeLRU();
        }
        return false;
    }
    
    @Override
    public void processRemoved(final Map.Entry<K, V> entry) {
    }
    
    public void removeLRU() {
        int n = (int)Math.max(this.size() * this.trimFactor, 1.0f);
        final Iterator<Map.Entry<K, V>> iterator = this.entrySet().iterator();
        while (n-- > 0 && iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }
    }
}
