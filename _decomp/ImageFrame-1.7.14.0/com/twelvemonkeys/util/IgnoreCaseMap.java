// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.Collection;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
import java.io.Serializable;

public class IgnoreCaseMap<V> extends AbstractDecoratedMap<String, V> implements Serializable, Cloneable
{
    public IgnoreCaseMap() {
    }
    
    public IgnoreCaseMap(final Map<String, ? extends V> map) {
        super(map);
    }
    
    public IgnoreCaseMap(final Map map, final Map<String, ? extends V> map2) {
        super(map, map2);
    }
    
    @Override
    public V put(final String s, final V v) {
        final String s2 = (String)toUpper(s);
        return this.unwrap((Map.Entry<String, V>)this.entries.put((K)s2, (Map.Entry<K, V>)new BasicEntry<Object, Object>(s2, v)));
    }
    
    private V unwrap(final Map.Entry<String, V> entry) {
        return (entry != null) ? entry.getValue() : null;
    }
    
    @Override
    public V get(final Object o) {
        return this.unwrap((Map.Entry<String, V>)this.entries.get(toUpper(o)));
    }
    
    @Override
    public V remove(final Object o) {
        return this.unwrap((Map.Entry<String, V>)this.entries.remove(toUpper(o)));
    }
    
    @Override
    public boolean containsKey(final Object o) {
        return this.entries.containsKey(toUpper(o));
    }
    
    protected static Object toUpper(final Object o) {
        if (o instanceof String) {
            return ((String)o).toUpperCase();
        }
        return o;
    }
    
    @Override
    protected Iterator<Map.Entry<String, V>> newEntryIterator() {
        return (Iterator<Map.Entry<String, V>>)this.entries.entrySet().iterator();
    }
    
    @Override
    protected Iterator<String> newKeyIterator() {
        return (Iterator<String>)this.entries.keySet().iterator();
    }
    
    @Override
    protected Iterator<V> newValueIterator() {
        return (Iterator<V>)this.entries.values().iterator();
    }
}
