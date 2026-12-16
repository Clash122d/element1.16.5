// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public class Entry<K, V>
{
    private K key;
    private V value;
    
    public Entry() {
    }
    
    public Entry(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    public V getValue() {
        return this.value;
    }
    
    public K getKey() {
        return this.key;
    }
}
