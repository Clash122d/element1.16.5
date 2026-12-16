// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableMap;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheLoader;
import com.sekwah.advancedportals.shadowed.guava.cache.CacheBuilder;
import com.sekwah.advancedportals.shadowed.guava.cache.LoadingCache;

public abstract class FailableCache<K, V>
{
    private final LoadingCache<K, Object> delegate;
    
    public FailableCache() {
        this.delegate = CacheBuilder.newBuilder().build((CacheLoader<? super K, Object>)new CacheLoader<K, Object>() {
            @Override
            public Object load(final K key) {
                final Errors errors = new Errors();
                V result = null;
                try {
                    result = FailableCache.this.create(key, errors);
                }
                catch (final ErrorsException e) {
                    errors.merge(e.getErrors());
                }
                return errors.hasErrors() ? errors : result;
            }
        });
    }
    
    protected abstract V create(final K p0, final Errors p1) throws ErrorsException;
    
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
    
    Map<K, V> asMap() {
        return Maps.transformValues((Map<K, Object>)Maps.filterValues((Map<K, V1>)ImmutableMap.copyOf((Map<?, ?>)this.delegate.asMap()), resultOrError -> !(resultOrError instanceof Errors)), resultOrError -> {
            final V result = (V)resultOrError;
            return result;
        });
    }
}
