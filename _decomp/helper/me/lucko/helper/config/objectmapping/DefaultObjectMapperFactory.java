// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping;

import java.util.concurrent.ExecutionException;
import java.util.Objects;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.common.reflect.TypeToken;
import com.google.common.cache.LoadingCache;

public class DefaultObjectMapperFactory implements ObjectMapperFactory
{
    private static final ObjectMapperFactory INSTANCE;
    private final LoadingCache<TypeToken<?>, ObjectMapper<?>> mapperCache;
    
    public DefaultObjectMapperFactory() {
        this.mapperCache = (LoadingCache<TypeToken<?>, ObjectMapper<?>>)CacheBuilder.newBuilder().weakKeys().maximumSize(500L).build((CacheLoader)new CacheLoader<TypeToken<?>, ObjectMapper<?>>() {
            public ObjectMapper<?> load(final TypeToken<?> key) throws Exception {
                return new ObjectMapper<Object>(key);
            }
        });
    }
    
    public static ObjectMapperFactory getInstance() {
        return DefaultObjectMapperFactory.INSTANCE;
    }
    
    @Override
    public <T> ObjectMapper<T> getMapper(final Class<T> type) throws ObjectMappingException {
        return this.getMapper((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)type));
    }
    
    @Override
    public <T> ObjectMapper<T> getMapper(final TypeToken<T> type) throws ObjectMappingException {
        Objects.requireNonNull(type, "type");
        try {
            return (ObjectMapper)this.mapperCache.get((Object)type);
        }
        catch (final ExecutionException e) {
            if (e.getCause() instanceof ObjectMappingException) {
                throw (ObjectMappingException)e.getCause();
            }
            throw new ObjectMappingException(e);
        }
    }
    
    @Override
    public String toString() {
        return "DefaultObjectMapperFactory{}";
    }
    
    static {
        INSTANCE = new DefaultObjectMapperFactory();
    }
}
