// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.MutableCacheEntryListenerConfiguration;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEventFilter;
import ru.elementcraft.commons.__libraries__.javax.cache.configuration.CacheEntryListenerConfiguration;

public final class Registration<K, V>
{
    private final CacheEntryListenerConfiguration<K, V> configuration;
    private final EventTypeAwareListener<K, V> listener;
    private final CacheEntryEventFilter<K, V> filter;
    
    public Registration(final CacheEntryListenerConfiguration<K, V> configuration, final CacheEntryEventFilter<K, V> filter, final EventTypeAwareListener<K, V> listener) {
        this.configuration = new MutableCacheEntryListenerConfiguration<K, V>(configuration);
        this.listener = Objects.requireNonNull(listener);
        this.filter = Objects.requireNonNull(filter);
    }
    
    public CacheEntryListenerConfiguration<K, V> getConfiguration() {
        return this.configuration;
    }
    
    public EventTypeAwareListener<K, V> getCacheEntryListener() {
        return this.listener;
    }
    
    public CacheEntryEventFilter<K, V> getCacheEntryFilter() {
        return this.filter;
    }
    
    public boolean isSynchronous() {
        return this.configuration.isSynchronous();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Registration)) {
            return false;
        }
        final Registration<?, ?> other = (Registration<?, ?>)o;
        return this.configuration.equals(other.configuration);
    }
    
    @Override
    public int hashCode() {
        return this.configuration.hashCode();
    }
}
