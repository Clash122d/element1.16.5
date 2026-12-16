// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import ru.elementcraft.commons.__libraries__.javax.cache.processor.MutableEntry;

public class JMutableEntry<K, V> implements MutableEntry<K, V>
{
    private final JCache<K, V> jCache;
    private final K key;
    private boolean isReadThrough;
    private Action action;
    private V value;
    private boolean isValueRead;
    
    public JMutableEntry(final JCache<K, V> jCache, final K key, final V value, final boolean isReadThrough) {
        this.action = Action.SKIPPED;
        this.jCache = jCache;
        this.key = key;
        this.value = value;
        this.isReadThrough = isReadThrough;
    }
    
    @Override
    public K getKey() {
        return this.key;
    }
    
    public V value() {
        return this.value;
    }
    
    @Override
    public V getValue() {
        if (this.action != Action.SKIPPED) {
            return this.value;
        }
        if (!this.isValueRead) {
            this.value = this.jCache.getValueLocked(this.key);
            this.isValueRead = true;
        }
        if (this.value != null) {
            this.action = Action.READ;
        }
        else if (this.isReadThrough) {
            this.value = this.jCache.loadValue(this.key);
            if (this.value != null) {
                this.action = Action.LOADED;
            }
            this.isReadThrough = false;
        }
        return this.value;
    }
    
    @Override
    public <T> T unwrap(final Class<T> clazz) {
        return (T)this;
    }
    
    @Override
    public boolean exists() {
        return this.getValue() != null;
    }
    
    @Override
    public void remove() {
        if (this.action == Action.CREATED) {
            this.action = Action.SKIPPED;
        }
        else {
            this.action = Action.DELETED;
        }
        this.value = null;
    }
    
    @Override
    public void setValue(final V value) {
        if (value == null) {
            throw new NullPointerException();
        }
        if (this.action != Action.CREATED) {
            if (this.jCache.containsKey(this.key)) {
                this.action = Action.UPDATED;
            }
            else {
                this.action = Action.CREATED;
            }
        }
        this.value = value;
    }
    
    public Action getAction() {
        return this.action;
    }
    
    public enum Action
    {
        CREATED, 
        READ, 
        UPDATED, 
        DELETED, 
        LOADED, 
        SKIPPED;
    }
}
