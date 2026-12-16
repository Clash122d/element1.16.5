// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen;

import java.util.Map;
import java.util.TreeMap;

final class MultiMap<K extends Comparable<K>, V> extends TreeMap<K, V>
{
    private static final long serialVersionUID = 236563410947519673L;
    private final V many;
    
    public MultiMap(final V many) {
        this.many = many;
    }
    
    @Override
    public V put(final K key, final V value) {
        final V old = super.put(key, value);
        if (old != null && !old.equals(value)) {
            super.put(key, this.many);
        }
        return old;
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }
}
