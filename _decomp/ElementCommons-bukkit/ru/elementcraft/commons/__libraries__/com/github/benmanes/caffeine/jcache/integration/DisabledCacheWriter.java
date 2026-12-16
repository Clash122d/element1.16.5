// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.integration;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheWriter;

public enum DisabledCacheWriter implements CacheWriter<Object, Object>
{
    INSTANCE;
    
    public static <K, V> CacheWriter<K, V> get() {
        return (CacheWriter<K, V>)DisabledCacheWriter.INSTANCE;
    }
    
    @Override
    public void write(final Cache.Entry<?, ?> entry) {
    }
    
    @Override
    public void writeAll(final Collection<Cache.Entry<?, ?>> entries) {
    }
    
    @Override
    public void delete(final Object key) {
    }
    
    @Override
    public void deleteAll(final Collection<?> keys) {
    }
}
