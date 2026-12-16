// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.Collections;
import java.util.Map;
import java.util.Collection;
import java.io.Serializable;

public class MapWriterTask implements Serializable
{
    private Collection<?> keys;
    private Map<?, ?> map;
    
    public MapWriterTask() {
        this.keys = Collections.emptyList();
        this.map = Collections.emptyMap();
    }
    
    public MapWriterTask(final Object key) {
        this.keys = Collections.emptyList();
        this.map = Collections.emptyMap();
        this.keys = Collections.singletonList(key);
    }
    
    public MapWriterTask(final Object key, final Object value) {
        this.keys = Collections.emptyList();
        this.map = Collections.emptyMap();
        this.map = Collections.singletonMap(key, value);
    }
    
    public MapWriterTask(final Map<?, ?> map) {
        this.keys = Collections.emptyList();
        this.map = Collections.emptyMap();
        this.map = map;
    }
    
    public MapWriterTask(final Collection<?> keys) {
        this.keys = Collections.emptyList();
        this.map = Collections.emptyMap();
        this.keys = keys;
    }
    
    public <V> Collection<V> getKeys() {
        return (Collection<V>)this.keys;
    }
    
    public <K, V> Map<K, V> getMap() {
        return (Map<K, V>)this.map;
    }
    
    public static class Remove extends MapWriterTask
    {
        public Remove() {
        }
        
        public Remove(final Collection<?> keys) {
            super(keys);
        }
        
        public Remove(final Object key) {
            super(key);
        }
    }
    
    public static class Add extends MapWriterTask
    {
        public Add() {
        }
        
        public Add(final Map<?, ?> map) {
            super(map);
        }
        
        public Add(final Object key, final Object value) {
            super(key, value);
        }
    }
}
