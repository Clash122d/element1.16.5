// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util;

import java.util.Map;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;

public class LRUTypeCache extends ResolvedTypeCache
{
    private static final long serialVersionUID = 1L;
    protected final int _maxEntries;
    protected final transient CacheMap _map;
    
    public LRUTypeCache(final int maxEntries) {
        this._map = new CacheMap(maxEntries);
        this._maxEntries = maxEntries;
    }
    
    Object readResolve() {
        return new LRUTypeCache(this._maxEntries);
    }
    
    @Override
    public synchronized ResolvedType find(final ResolvedTypeKey key) {
        if (key == null) {
            throw new IllegalArgumentException("Null key not allowed");
        }
        return ((LinkedHashMap<K, ResolvedType>)this._map).get(key);
    }
    
    @Override
    public synchronized int size() {
        return this._map.size();
    }
    
    @Override
    public synchronized void put(final ResolvedTypeKey key, final ResolvedType type) {
        if (key == null) {
            throw new IllegalArgumentException("Null key not allowed");
        }
        this._map.put(key, type);
    }
    
    private static final class CacheMap extends LinkedHashMap<ResolvedTypeKey, ResolvedType>
    {
        protected final int _maxEntries;
        
        public CacheMap(final int maxEntries) {
            this._maxEntries = maxEntries;
        }
        
        @Override
        protected boolean removeEldestEntry(final Map.Entry<ResolvedTypeKey, ResolvedType> eldest) {
            return this.size() > this._maxEntries;
        }
    }
}
