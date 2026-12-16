// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEvent;
import ru.elementcraft.commons.__libraries__.javax.cache.event.EventType;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryListener;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryExpiredListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryRemovedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryUpdatedListener;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryCreatedListener;

final class EventTypeAwareListener<K, V> implements CacheEntryCreatedListener<K, V>, CacheEntryUpdatedListener<K, V>, CacheEntryRemovedListener<K, V>, CacheEntryExpiredListener<K, V>, Closeable
{
    static final System.Logger logger;
    final CacheEntryListener<? super K, ? super V> listener;
    
    public EventTypeAwareListener(final CacheEntryListener<? super K, ? super V> listener) {
        this.listener = Objects.requireNonNull(listener);
    }
    
    public boolean isCompatible(final EventType eventType) {
        switch (eventType) {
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
                throw new IllegalStateException("Unknown event type: " + eventType);
            }
        }
    }
    
    public void dispatch(final JCacheEntryEvent<K, V> event) {
        try {
            if (event.getSource().isClosed()) {
                return;
            }
            switch (event.getEventType()) {
                case CREATED: {
                    this.onCreated(event);
                    return;
                }
                case UPDATED: {
                    this.onUpdated(event);
                    return;
                }
                case REMOVED: {
                    this.onRemoved(event);
                    return;
                }
                case EXPIRED: {
                    this.onExpired(event);
                    return;
                }
                default: {
                    EventTypeAwareListener.logger.log(System.Logger.Level.WARNING, "Unknown event type: {}", event.getEventType(), new IllegalStateException());
                    break;
                }
            }
        }
        catch (final RuntimeException e) {
            EventTypeAwareListener.logger.log(System.Logger.Level.WARNING, "", e);
        }
        catch (final Throwable t) {
            EventTypeAwareListener.logger.log(System.Logger.Level.ERROR, "", t);
        }
    }
    
    @Override
    public void onCreated(final Iterable<CacheEntryEvent<? extends K, ? extends V>> events) {
        if (this.listener instanceof CacheEntryCreatedListener) {
            ((CacheEntryCreatedListener)this.listener).onCreated(events);
        }
    }
    
    @Override
    public void onUpdated(final Iterable<CacheEntryEvent<? extends K, ? extends V>> events) {
        if (this.listener instanceof CacheEntryUpdatedListener) {
            ((CacheEntryUpdatedListener)this.listener).onUpdated(events);
        }
    }
    
    @Override
    public void onRemoved(final Iterable<CacheEntryEvent<? extends K, ? extends V>> events) {
        if (this.listener instanceof CacheEntryRemovedListener) {
            ((CacheEntryRemovedListener)this.listener).onRemoved(events);
        }
    }
    
    @Override
    public void onExpired(final Iterable<CacheEntryEvent<? extends K, ? extends V>> events) {
        if (this.listener instanceof CacheEntryExpiredListener) {
            ((CacheEntryExpiredListener)this.listener).onExpired(events);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (this.listener instanceof Closeable) {
            ((Closeable)this.listener).close();
        }
    }
    
    static {
        logger = System.getLogger(EventTypeAwareListener.class.getName());
    }
}
