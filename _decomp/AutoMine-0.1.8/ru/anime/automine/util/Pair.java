// 
// Decompiled by Procyon v0.6.0
// 

package ru.anime.automine.util;

public class Pair<K, V>
{
    private final K key;
    private final V value;
    
    public Pair(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
    
    public K getKey() {
        return this.key;
    }
    
    public V getValue() {
        return this.value;
    }
    
    public static <K, V> Pair<K, V> of(final K key, final V value) {
        return new Pair<K, V>(key, value);
    }
}
