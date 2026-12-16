// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util;

import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentTypeCache extends ResolvedTypeCache
{
    private static final long serialVersionUID = 1L;
    protected final int _maxEntries;
    protected final transient ConcurrentHashMap<ResolvedTypeKey, ResolvedType> _map;
    
    public ConcurrentTypeCache(final int maxEntries) {
        this._map = new ConcurrentHashMap<ResolvedTypeKey, ResolvedType>(maxEntries, 0.8f, 4);
        this._maxEntries = maxEntries;
    }
    
    Object readResolve() {
        return new ConcurrentTypeCache(this._maxEntries);
    }
    
    @Override
    public ResolvedType find(final ResolvedTypeKey key) {
        if (key == null) {
            throw new IllegalArgumentException("Null key not allowed");
        }
        return this._map.get(key);
    }
    
    @Override
    public int size() {
        return this._map.size();
    }
    
    @Override
    public void put(final ResolvedTypeKey key, final ResolvedType type) {
        if (key == null) {
            throw new IllegalArgumentException("Null key not allowed");
        }
        if (this._map.size() >= this._maxEntries) {
            synchronized (this) {
                if (this._map.size() >= this._maxEntries) {
                    this._map.clear();
                }
            }
        }
        this._map.put(key, type);
    }
}
