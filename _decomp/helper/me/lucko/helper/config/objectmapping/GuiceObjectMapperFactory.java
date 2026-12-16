// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping;

import java.util.concurrent.ExecutionException;
import java.util.Objects;
import javax.inject.Inject;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.inject.Injector;
import com.google.common.reflect.TypeToken;
import com.google.common.cache.LoadingCache;
import javax.inject.Singleton;

@Singleton
public final class GuiceObjectMapperFactory implements ObjectMapperFactory
{
    private final LoadingCache<TypeToken<?>, ObjectMapper<?>> cache;
    private final Injector injector;
    
    @Inject
    protected GuiceObjectMapperFactory(final Injector baseInjector) {
        this.cache = (LoadingCache<TypeToken<?>, ObjectMapper<?>>)CacheBuilder.newBuilder().weakKeys().maximumSize(512L).build((CacheLoader)new CacheLoader<TypeToken<?>, ObjectMapper<?>>() {
            public ObjectMapper<?> load(final TypeToken<?> key) throws Exception {
                return new GuiceObjectMapper<Object>(GuiceObjectMapperFactory.this.injector, key);
            }
        });
        this.injector = baseInjector;
    }
    
    @Override
    public <T> ObjectMapper<T> getMapper(final Class<T> type) throws ObjectMappingException {
        return this.getMapper((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)type));
    }
    
    @Override
    public <T> ObjectMapper<T> getMapper(final TypeToken<T> type) throws ObjectMappingException {
        Objects.requireNonNull(type, "type");
        try {
            return (ObjectMapper)this.cache.get((Object)type);
        }
        catch (final ExecutionException e) {
            if (e.getCause() instanceof ObjectMappingException) {
                throw (ObjectMappingException)e.getCause();
            }
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public String toString() {
        return "GuiceObjectMapperFactory{}";
    }
}
