// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.event;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.event.EventType;
import ru.elementcraft.commons.__libraries__.javax.cache.Cache;
import ru.elementcraft.commons.__libraries__.javax.cache.event.CacheEntryEvent;

final class JCacheEntryEvent<K, V> extends CacheEntryEvent<K, V> implements Iterable<CacheEntryEvent<? extends K, ? extends V>>
{
    private static final long serialVersionUID = 1L;
    private final K key;
    private final boolean hasOldValue;
    private final V oldValue;
    private final V newValue;
    
    JCacheEntryEvent(final Cache<K, V> source, final EventType eventType, final K key, final boolean hasOldValue, final V oldValue, final V newValue) {
        super(source, eventType);
        this.key = Objects.requireNonNull(key);
        this.hasOldValue = hasOldValue;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }
    
    @Override
    public K getKey() {
        return this.key;
    }
    
    @Override
    public V getValue() {
        return this.newValue;
    }
    
    @Override
    public V getOldValue() {
        return this.oldValue;
    }
    
    @Override
    public boolean isOldValueAvailable() {
        return this.hasOldValue;
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        if (!clazz.isInstance(this)) {
            throw new IllegalArgumentException("Class " + clazz + " is unknown to this implementation");
        }
        final T castedEntry = (T)this;
        return castedEntry;
    }
    
    @Override
    public Iterator<CacheEntryEvent<? extends K, ? extends V>> iterator() {
        return new Iterator<CacheEntryEvent<? extends K, ? extends V>>() {
            boolean hasNext = true;
            
            @Override
            public boolean hasNext() {
                return this.hasNext;
            }
            
            @Override
            public CacheEntryEvent<K, V> next() {
                if (!this.hasNext()) {
                    throw new NoSuchElementException();
                }
                this.hasNext = false;
                return JCacheEntryEvent.this;
            }
        };
    }
}
