// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event;

import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryListenerException;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryExpiredListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryRemovedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryUpdatedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryCreatedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEvent;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEventFilter;

final class EventTypeFilter<K, V> implements CacheEntryEventFilter<K, V>
{
    private final CacheEntryEventFilter<? super K, ? super V> filter;
    private final CacheEntryListener<? super K, ? super V> listener;
    
    public EventTypeFilter(final CacheEntryListener<? super K, ? super V> listener, final CacheEntryEventFilter<? super K, ? super V> filter) {
        this.listener = Objects.requireNonNull(listener);
        this.filter = Objects.requireNonNull(filter);
    }
    
    @Override
    public boolean evaluate(final CacheEntryEvent<? extends K, ? extends V> event) {
        return this.isCompatible(event) && this.filter.evaluate(event);
    }
    
    private boolean isCompatible(final CacheEntryEvent<? extends K, ? extends V> event) {
        switch (event.getEventType()) {
            case CREATED: {
                return this.listener instanceof CacheEntryCreatedListener;
            }
            case UPDATED: {
                return this.listener instanceof CacheEntryUpdatedListener;
            }
            case REMOVED: {
                return this.listener instanceof CacheEntryRemovedListener;
            }
            case EXPIRED: {
                return this.listener instanceof CacheEntryExpiredListener;
            }
            default: {
                throw new CacheEntryListenerException("Unknown event type: " + event.getEventType());
            }
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EventTypeFilter)) {
            return false;
        }
        final EventTypeFilter<?, ?> other = (EventTypeFilter<?, ?>)o;
        return Objects.equals(this.listener, other.listener) && Objects.equals(this.filter, other.filter);
    }
    
    @Override
    public int hashCode() {
        return this.filter.hashCode();
    }
}
