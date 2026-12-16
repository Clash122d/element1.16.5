// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.jcache.processor;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.javax.cache.integration.CacheLoader;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.javax.cache.processor.MutableEntry;

public final class EntryProcessorEntry<K, V> implements MutableEntry<K, V>
{
    private final boolean hasEntry;
    private final K key;
    private Action action;
    private V value;
    private Optional<CacheLoader<K, V>> cacheLoader;
    
    public EntryProcessorEntry(final K key, final V value, final Optional<CacheLoader<K, V>> cacheLoader) {
        this.hasEntry = (value != null);
        this.cacheLoader = cacheLoader;
        this.action = Action.NONE;
        this.value = value;
        this.key = key;
    }
    
    @Override
    public boolean exists() {
        return this.getValue() != null;
    }
    
    @Override
    public K getKey() {
        return this.key;
    }
    
    @Override
    public V getValue() {
        if (this.action != Action.NONE) {
            return this.value;
        }
        if (this.value != null) {
            this.action = Action.READ;
        }
        else if (this.cacheLoader.isPresent()) {
            this.value = this.cacheLoader.orElseThrow().load(this.key);
            this.cacheLoader = Optional.empty();
            if (this.value != null) {
                this.action = Action.LOADED;
            }
        }
        return this.value;
    }
    
    @Override
    public void remove() {
        this.action = ((this.action == Action.CREATED) ? Action.NONE : Action.DELETED);
        if (this.value != null) {
            this.value = null;
        }
    }
    
    @Override
    public void setValue(final V value) {
        Objects.requireNonNull(value);
        if (this.action != Action.CREATED) {
            this.action = ((this.hasEntry && this.exists()) ? Action.UPDATED : Action.CREATED);
        }
        this.value = value;
    }
    
    public Action getAction() {
        return this.action;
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
    public String toString() {
        return this.key + "=" + this.getValue();
    }
}
