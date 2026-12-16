// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.map.event;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RMapCache;

public class EntryEvent<K, V>
{
    private RMapCache<K, V> source;
    private Type type;
    private K key;
    private V value;
    private V oldValue;
    
    public EntryEvent() {
    }
    
    public EntryEvent(final RMapCache<K, V> source, final Type type, final K key, final V value, final V oldValue) {
        this.source = source;
        this.type = type;
        this.key = key;
        this.value = value;
        this.oldValue = oldValue;
    }
    
    public RMapCache<K, V> getSource() {
        return this.source;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public K getKey() {
        return this.key;
    }
    
    public V getOldValue() {
        return this.oldValue;
    }
    
    public V getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return "EntryEvent{type=" + this.type + ", key=" + this.key + ", value=" + this.value + ", oldValue=" + this.oldValue + '}';
    }
    
    public enum Type
    {
        CREATED, 
        UPDATED, 
        REMOVED, 
        EXPIRED;
    }
}
