// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheLoader;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.LoadingCache;
import java.util.Set;

public abstract class FailableCache<K, V>
{
    private final Set<K> loadingSet;
    private final LoadingCache<K, Object> delegate;
    
    public FailableCache() {
        this.loadingSet = (Set<K>)ConcurrentHashMap.newKeySet();
        this.delegate = CacheBuilder.newBuilder().build((CacheLoader<? super K, Object>)new CacheLoader<K, Object>() {
            @Override
            public Object load(final K key) {
                FailableCache.this.loadingSet.add(key);
                final Errors errors = new Errors();
                V result = null;
                try {
                    result = FailableCache.this.create(key, errors);
                }
                catch (final ErrorsException e) {
                    errors.merge(e.getErrors());
                }
                finally {
                    FailableCache.this.loadingSet.remove(key);
                }
                return errors.hasErrors() ? errors : result;
            }
        });
    }
    
    protected abstract V create(final K key, final Errors errors) throws ErrorsException;
    
    public V get(final K key, final Errors errors) throws ErrorsException {
        final Object resultOrError = this.delegate.getUnchecked(key);
        if (resultOrError instanceof Errors) {
            errors.merge((Errors)resultOrError);
            throw errors.toException();
        }
        final V result = (V)resultOrError;
        return result;
    }
    
    boolean remove(final K key) {
        return this.delegate.asMap().remove(key) != null;
    }
    
    boolean isLoading(final K key) {
        return this.loadingSet.contains(key);
    }
    
    Map<K, V> asMap() {
        return Maps.transformValues((Map<K, Object>)Maps.filterValues((Map<K, V1>)ImmutableMap.copyOf((Map<?, ?>)this.delegate.asMap()), resultOrError -> !(resultOrError instanceof Errors)), resultOrError -> {
            final V result = (V)resultOrError;
            return result;
        });
    }
}
