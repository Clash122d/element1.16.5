// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.Iterator;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.ref.Reference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ReferenceObjectCache implements ObjectCache
{
    private final ConcurrentHashMap<Class<?>, Map<Object, Reference<Object>>> classMaps;
    private final boolean useWeak;
    
    public ReferenceObjectCache(final boolean useWeak) {
        this.classMaps = new ConcurrentHashMap<Class<?>, Map<Object, Reference<Object>>>();
        this.useWeak = useWeak;
    }
    
    public static ReferenceObjectCache makeWeakCache() {
        return new ReferenceObjectCache(true);
    }
    
    public static ReferenceObjectCache makeSoftCache() {
        return new ReferenceObjectCache(false);
    }
    
    @Override
    public synchronized <T> void registerClass(final Class<T> clazz) {
        Map<Object, Reference<Object>> objectMap = this.classMaps.get(clazz);
        if (objectMap == null) {
            objectMap = new ConcurrentHashMap<Object, Reference<Object>>();
            this.classMaps.put(clazz, objectMap);
        }
    }
    
    @Override
    public <T, ID> T get(final Class<T> clazz, final ID id) {
        final Map<Object, Reference<Object>> objectMap = this.getMapForClass(clazz);
        if (objectMap == null) {
            return null;
        }
        final Reference<Object> ref = objectMap.get(id);
        if (ref == null) {
            return null;
        }
        final Object obj = ref.get();
        if (obj == null) {
            objectMap.remove(id);
            return null;
        }
        final T castObj = (T)obj;
        return castObj;
    }
    
    @Override
    public <T, ID> void put(final Class<T> clazz, final ID id, final T data) {
        final Map<Object, Reference<Object>> objectMap = this.getMapForClass(clazz);
        if (objectMap != null) {
            if (this.useWeak) {
                objectMap.put(id, new WeakReference<Object>(data));
            }
            else {
                objectMap.put(id, new SoftReference<Object>(data));
            }
        }
    }
    
    @Override
    public <T> void clear(final Class<T> clazz) {
        final Map<Object, Reference<Object>> objectMap = this.getMapForClass(clazz);
        if (objectMap != null) {
            objectMap.clear();
        }
    }
    
    @Override
    public void clearAll() {
        for (final Map<Object, Reference<Object>> objectMap : this.classMaps.values()) {
            objectMap.clear();
        }
    }
    
    @Override
    public <T, ID> void remove(final Class<T> clazz, final ID id) {
        final Map<Object, Reference<Object>> objectMap = this.getMapForClass(clazz);
        if (objectMap != null) {
            objectMap.remove(id);
        }
    }
    
    @Override
    public <T, ID> T updateId(final Class<T> clazz, final ID oldId, final ID newId) {
        final Map<Object, Reference<Object>> objectMap = this.getMapForClass(clazz);
        if (objectMap == null) {
            return null;
        }
        final Reference<Object> ref = objectMap.remove(oldId);
        if (ref == null) {
            return null;
        }
        objectMap.put(newId, ref);
        final T castObj = (T)ref.get();
        return castObj;
    }
    
    @Override
    public <T> int size(final Class<T> clazz) {
        final Map<Object, Reference<Object>> objectMap = this.getMapForClass(clazz);
        if (objectMap == null) {
            return 0;
        }
        return objectMap.size();
    }
    
    @Override
    public int sizeAll() {
        int size = 0;
        for (final Map<Object, Reference<Object>> objectMap : this.classMaps.values()) {
            size += objectMap.size();
        }
        return size;
    }
    
    public <T> void cleanNullReferences(final Class<T> clazz) {
        final Map<Object, Reference<Object>> objectMap = this.getMapForClass(clazz);
        if (objectMap != null) {
            this.cleanMap(objectMap);
        }
    }
    
    public <T> void cleanNullReferencesAll() {
        for (final Map<Object, Reference<Object>> objectMap : this.classMaps.values()) {
            this.cleanMap(objectMap);
        }
    }
    
    private void cleanMap(final Map<Object, Reference<Object>> objectMap) {
        final Iterator<Map.Entry<Object, Reference<Object>>> iterator = objectMap.entrySet().iterator();
        while (iterator.hasNext()) {
            if (((Reference)iterator.next().getValue()).get() == null) {
                iterator.remove();
            }
        }
    }
    
    private Map<Object, Reference<Object>> getMapForClass(final Class<?> clazz) {
        final Map<Object, Reference<Object>> objectMap = this.classMaps.get(clazz);
        if (objectMap == null) {
            return null;
        }
        return objectMap;
    }
}
