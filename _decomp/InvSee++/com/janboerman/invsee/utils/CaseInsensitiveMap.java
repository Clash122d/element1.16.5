// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.Locale;
import java.util.LinkedHashMap;

public class CaseInsensitiveMap<V> extends LinkedHashMap<String, V>
{
    @Override
    public V put(final String key, final V value) {
        if (key != null) {
            return super.put(key.toLowerCase(Locale.ROOT), value);
        }
        return super.put(null, value);
    }
    
    @Override
    public V remove(final Object key) {
        if (key instanceof String || key == null) {
            return this.remove((String)key);
        }
        throw new IllegalArgumentException("Called CaseInsensitiveMap#remove(Object) with a key that is not a String. Instead got: " + key);
    }
    
    public V remove(final String key) {
        if (key != null) {
            return super.remove(key.toLowerCase(Locale.ROOT));
        }
        return super.remove(null);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        if (key instanceof String || key == null) {
            return this.remove((String)key, value);
        }
        throw new IllegalArgumentException("Called CaseInsensitiveMap#remove(Object,Object) with a key that is not a String. Instead got: " + key);
    }
    
    public boolean remove(final String key, final Object value) {
        if (key != null) {
            return super.remove(key.toLowerCase(Locale.ROOT), value);
        }
        return super.remove(null, value);
    }
    
    @Override
    public V get(final Object key) {
        if (key instanceof String || key == null) {
            return this.get((String)key);
        }
        throw new IllegalArgumentException("Called CaseInsensitiveMap#get(Object) with a key that is not a String. Instead got: " + key);
    }
    
    public V get(final String key) {
        if (key != null) {
            return super.get(key.toLowerCase(Locale.ROOT));
        }
        return super.get(null);
    }
}
