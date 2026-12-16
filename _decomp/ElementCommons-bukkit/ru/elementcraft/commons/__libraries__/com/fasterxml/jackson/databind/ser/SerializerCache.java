// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.LRUMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.impl.ReadOnlyClassToSerializerMap;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.TypeKey;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.LookupCache;

public final class SerializerCache
{
    public static final int DEFAULT_MAX_CACHE_SIZE = 4000;
    @Deprecated
    public static final int DEFAULT_MAX_CACHED = 4000;
    private final LookupCache<TypeKey, JsonSerializer<Object>> _sharedMap;
    private final AtomicReference<ReadOnlyClassToSerializerMap> _readOnlyMap;
    
    public SerializerCache() {
        this(4000);
    }
    
    public SerializerCache(final int maxCached) {
        this._readOnlyMap = new AtomicReference<ReadOnlyClassToSerializerMap>();
        final int initial = Math.min(64, maxCached >> 2);
        this._sharedMap = new LRUMap<TypeKey, JsonSerializer<Object>>(initial, maxCached);
    }
    
    public SerializerCache(final LookupCache<TypeKey, JsonSerializer<Object>> cache) {
        this._readOnlyMap = new AtomicReference<ReadOnlyClassToSerializerMap>();
        this._sharedMap = cache;
    }
    
    public ReadOnlyClassToSerializerMap getReadOnlyLookupMap() {
        final ReadOnlyClassToSerializerMap m = this._readOnlyMap.get();
        if (m != null) {
            return m;
        }
        return this._makeReadOnlyLookupMap();
    }
    
    private final synchronized ReadOnlyClassToSerializerMap _makeReadOnlyLookupMap() {
        ReadOnlyClassToSerializerMap m = this._readOnlyMap.get();
        if (m == null) {
            m = ReadOnlyClassToSerializerMap.from(this._sharedMap);
            this._readOnlyMap.set(m);
        }
        return m;
    }
    
    public synchronized int size() {
        return this._sharedMap.size();
    }
    
    public JsonSerializer<Object> untypedValueSerializer(final Class<?> type) {
        synchronized (this) {
            return this._sharedMap.get(new TypeKey(type, false));
        }
    }
    
    public JsonSerializer<Object> untypedValueSerializer(final JavaType type) {
        synchronized (this) {
            return this._sharedMap.get(new TypeKey(type, false));
        }
    }
    
    public JsonSerializer<Object> typedValueSerializer(final JavaType type) {
        synchronized (this) {
            return this._sharedMap.get(new TypeKey(type, true));
        }
    }
    
    public JsonSerializer<Object> typedValueSerializer(final Class<?> cls) {
        synchronized (this) {
            return this._sharedMap.get(new TypeKey(cls, true));
        }
    }
    
    public void addTypedSerializer(final JavaType type, final JsonSerializer<Object> ser) {
        synchronized (this) {
            if (this._sharedMap.put(new TypeKey(type, true), ser) == null) {
                this._readOnlyMap.set(null);
            }
        }
    }
    
    public void addTypedSerializer(final Class<?> cls, final JsonSerializer<Object> ser) {
        synchronized (this) {
            if (this._sharedMap.put(new TypeKey(cls, true), ser) == null) {
                this._readOnlyMap.set(null);
            }
        }
    }
    
    public void addAndResolveNonTypedSerializer(final Class<?> type, final JsonSerializer<Object> ser, final SerializerProvider provider) throws JsonMappingException {
        synchronized (this) {
            if (this._sharedMap.put(new TypeKey(type, false), ser) == null) {
                this._readOnlyMap.set(null);
            }
            if (ser instanceof ResolvableSerializer) {
                ((ResolvableSerializer)ser).resolve(provider);
            }
        }
    }
    
    public void addAndResolveNonTypedSerializer(final JavaType type, final JsonSerializer<Object> ser, final SerializerProvider provider) throws JsonMappingException {
        synchronized (this) {
            if (this._sharedMap.put(new TypeKey(type, false), ser) == null) {
                this._readOnlyMap.set(null);
            }
            if (ser instanceof ResolvableSerializer) {
                ((ResolvableSerializer)ser).resolve(provider);
            }
        }
    }
    
    public void addAndResolveNonTypedSerializer(final Class<?> rawType, final JavaType fullType, final JsonSerializer<Object> ser, final SerializerProvider provider) throws JsonMappingException {
        synchronized (this) {
            final Object ob1 = this._sharedMap.put(new TypeKey(rawType, false), ser);
            final Object ob2 = this._sharedMap.put(new TypeKey(fullType, false), ser);
            if (ob1 == null || ob2 == null) {
                this._readOnlyMap.set(null);
            }
            if (ser instanceof ResolvableSerializer) {
                ((ResolvableSerializer)ser).resolve(provider);
            }
        }
    }
    
    public synchronized void flush() {
        this._sharedMap.clear();
        this._readOnlyMap.set(null);
    }
}
