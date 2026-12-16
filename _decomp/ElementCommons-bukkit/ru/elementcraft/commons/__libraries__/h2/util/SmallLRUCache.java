// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Map;
import java.util.LinkedHashMap;

public class SmallLRUCache<K, V> extends LinkedHashMap<K, V>
{
    private static final long serialVersionUID = 1L;
    private int size;
    
    private SmallLRUCache(final int n) {
        super(n, 0.75f, true);
        this.size = n;
    }
    
    public static <K, V> SmallLRUCache<K, V> newInstance(final int n) {
        return new SmallLRUCache<K, V>(n);
    }
    
    public void setMaxSize(final int size) {
        this.size = size;
    }
    
    @Override
    protected boolean removeEldestEntry(final Map.Entry<K, V> entry) {
        return this.size() > this.size;
    }
}
