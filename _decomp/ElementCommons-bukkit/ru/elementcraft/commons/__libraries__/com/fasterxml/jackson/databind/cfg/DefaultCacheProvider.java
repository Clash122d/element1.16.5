// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.LRUMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.TypeKey;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.LookupCache;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;

public class DefaultCacheProvider implements CacheProvider
{
    private static final long serialVersionUID = 1L;
    private static final DefaultCacheProvider DEFAULT;
    protected final int _maxDeserializerCacheSize;
    protected final int _maxSerializerCacheSize;
    protected final int _maxTypeFactoryCacheSize;
    
    protected DefaultCacheProvider(final int maxDeserializerCacheSize, final int maxSerializerCacheSize, final int maxTypeFactoryCacheSize) {
        this._maxDeserializerCacheSize = maxDeserializerCacheSize;
        this._maxSerializerCacheSize = maxSerializerCacheSize;
        this._maxTypeFactoryCacheSize = maxTypeFactoryCacheSize;
    }
    
    public static CacheProvider defaultInstance() {
        return DefaultCacheProvider.DEFAULT;
    }
    
    @Override
    public LookupCache<JavaType, JsonDeserializer<Object>> forDeserializerCache(final DeserializationConfig config) {
        return this._buildCache(this._maxDeserializerCacheSize);
    }
    
    @Override
    public LookupCache<TypeKey, JsonSerializer<Object>> forSerializerCache(final SerializationConfig config) {
        return this._buildCache(this._maxSerializerCacheSize);
    }
    
    @Override
    public LookupCache<Object, JavaType> forTypeFactory() {
        return this._buildCache(this._maxTypeFactoryCacheSize);
    }
    
    protected <K, V> LookupCache<K, V> _buildCache(final int maxSize) {
        final int initialSize = Math.min(64, maxSize >> 2);
        return new LRUMap<K, V>(initialSize, maxSize);
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    static {
        DEFAULT = new DefaultCacheProvider(2000, 4000, 200);
    }
    
    public static class Builder
    {
        private int _maxDeserializerCacheSize;
        private int _maxSerializerCacheSize;
        private int _maxTypeFactoryCacheSize;
        
        Builder() {
        }
        
        public Builder maxDeserializerCacheSize(final int maxDeserializerCacheSize) {
            if (maxDeserializerCacheSize < 0) {
                throw new IllegalArgumentException("Cannot set maxDeserializerCacheSize to a negative value");
            }
            this._maxDeserializerCacheSize = maxDeserializerCacheSize;
            return this;
        }
        
        public Builder maxSerializerCacheSize(final int maxSerializerCacheSize) {
            if (maxSerializerCacheSize < 0) {
                throw new IllegalArgumentException("Cannot set maxSerializerCacheSize to a negative value");
            }
            this._maxSerializerCacheSize = maxSerializerCacheSize;
            return this;
        }
        
        public Builder maxTypeFactoryCacheSize(final int maxTypeFactoryCacheSize) {
            if (maxTypeFactoryCacheSize < 0) {
                throw new IllegalArgumentException("Cannot set maxTypeFactoryCacheSize to a negative value");
            }
            this._maxTypeFactoryCacheSize = maxTypeFactoryCacheSize;
            return this;
        }
        
        public DefaultCacheProvider build() {
            return new DefaultCacheProvider(this._maxDeserializerCacheSize, this._maxSerializerCacheSize, this._maxTypeFactoryCacheSize);
        }
    }
}
