// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.Set;
import java.util.Collections;
import java.util.Collection;
import java.io.Serializable;
import java.util.Map;

public final class NullMap<K, V> implements Map<K, V>, Serializable
{
    @Override
    public final int size() {
        return 0;
    }
    
    @Override
    public final void clear() {
    }
    
    @Override
    public final boolean isEmpty() {
        return true;
    }
    
    @Override
    public final boolean containsKey(final Object o) {
        return false;
    }
    
    @Override
    public final boolean containsValue(final Object o) {
        return false;
    }
    
    @Override
    public final Collection<V> values() {
        return (Collection<V>)Collections.emptyList();
    }
    
    @Override
    public final void putAll(final Map map) {
    }
    
    @Override
    public final Set<Entry<K, V>> entrySet() {
        return Collections.emptySet();
    }
    
    @Override
    public final Set<K> keySet() {
        return Collections.emptySet();
    }
    
    @Override
    public final V get(final Object o) {
        return null;
    }
    
    @Override
    public final V remove(final Object o) {
        return null;
    }
    
    @Override
    public final V put(final Object o, final Object o2) {
        return null;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof Map && ((Map)o).isEmpty();
    }
    
    @Override
    public int hashCode() {
        return 0;
    }
}
