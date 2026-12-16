// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.util;

import java.util.Map;
import java.util.LinkedHashMap;

public class LruCache<K, V> extends LinkedHashMap<K, V>
{
    private int capacity;
    
    public LruCache(final int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }
    
    public int getCapacity() {
        return this.capacity;
    }
    
    public void setCapacity(final int capacity) {
        this.capacity = capacity;
    }
    
    @Override
    protected boolean removeEldestEntry(final Map.Entry<K, V> eldest) {
        return this.size() > this.capacity;
    }
}
