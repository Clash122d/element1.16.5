// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LruObjectCache implements ObjectCache
{
    private final int capacity;
    private final ConcurrentHashMap<Class<?>, Map<Object, Object>> classMaps;
    
    public LruObjectCache(final int capacity) {
        this.classMaps = new ConcurrentHashMap<Class<?>, Map<Object, Object>>();
        this.capacity = capacity;
    }
    
    @Override
    public synchronized <T> void registerClass(final Class<T> clazz) {
        Map<Object, Object> objectMap = this.classMaps.get(clazz);
        if (objectMap == null) {
            objectMap = Collections.synchronizedMap(new LimitedLinkedHashMap<Object, Object>(this.capacity));
            this.classMaps.put(clazz, objectMap);
        }
    }
    
    @Override
    public <T, ID> T get(final Class<T> clazz, final ID id) {
        final Map<Object, Object> objectMap = this.getMapForClass(clazz);
        if (objectMap == null) {
            return null;
        }
        final T castObj;
        final Object obj = castObj = (T)objectMap.get(id);
        return castObj;
    }
    
    @Override
    public <T, ID> void put(final Class<T> clazz, final ID id, final T data) {
        final Map<Object, Object> objectMap = this.getMapForClass(clazz);
        if (objectMap != null) {
            objectMap.put(id, data);
        }
    }
    
    @Override
    public <T> void clear(final Class<T> clazz) {
        final Map<Object, Object> objectMap = this.getMapForClass(clazz);
        if (objectMap != null) {
            objectMap.clear();
        }
    }
    
    @Override
    public void clearAll() {
        for (final Map<Object, Object> objectMap : this.classMaps.values()) {
            objectMap.clear();
        }
    }
    
    @Override
    public <T, ID> void remove(final Class<T> clazz, final ID id) {
        final Map<Object, Object> objectMap = this.getMapForClass(clazz);
        if (objectMap != null) {
            objectMap.remove(id);
        }
    }
    
    @Override
    public <T, ID> T updateId(final Class<T> clazz, final ID oldId, final ID newId) {
        final Map<Object, Object> objectMap = this.getMapForClass(clazz);
        if (objectMap == null) {
            return null;
        }
        final Object obj = objectMap.remove(oldId);
        if (obj == null) {
            return null;
        }
        objectMap.put(newId, obj);
        final T castObj = (T)obj;
        return castObj;
    }
    
    @Override
    public <T> int size(final Class<T> clazz) {
        final Map<Object, Object> objectMap = this.getMapForClass(clazz);
        if (objectMap == null) {
            return 0;
        }
        return objectMap.size();
    }
    
    @Override
    public int sizeAll() {
        int size = 0;
        for (final Map<Object, Object> objectMap : this.classMaps.values()) {
            size += objectMap.size();
        }
        return size;
    }
    
    private Map<Object, Object> getMapForClass(final Class<?> clazz) {
        final Map<Object, Object> objectMap = this.classMaps.get(clazz);
        if (objectMap == null) {
            return null;
        }
        return objectMap;
    }
    
    private static class LimitedLinkedHashMap<K, V> extends LinkedHashMap<K, V>
    {
        private static final long serialVersionUID = -4566528080395573236L;
        private final int capacity;
        
        public LimitedLinkedHashMap(final int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }
        
        @Override
        protected boolean removeEldestEntry(final Map.Entry<K, V> eldest) {
            return this.size() > this.capacity;
        }
    }
}
