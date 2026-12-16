// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections;

import java.util.Iterator;
import java.util.Map;

public final class MapBackedClassValue<V> implements ReadOnlyMap<Class, V>
{
    private volatile Map<Class<?>, V> map;
    private final ClassValue<V> classValue;
    
    public MapBackedClassValue(final Map<Class<?>, V> map) {
        this.classValue = new ClassValue<V>() {
            @Override
            protected V computeValue(final Class<?> type) {
                final Map<Class<?>, V> m = MapBackedClassValue.this.map;
                if (m == null) {
                    throw new IllegalStateException("This MapBackedClassValue has been disposed");
                }
                return MapBackedClassValue.this.map.get(type);
            }
        };
        this.map = Map.copyOf((Map<? extends Class<?>, ? extends V>)map);
    }
    
    @Override
    public V get(final Class key) {
        return this.classValue.get(key);
    }
    
    @Override
    public void dispose() {
        final Map<Class<?>, V> existing = this.map;
        this.map = null;
        if (existing != null) {
            for (final Map.Entry<Class<?>, V> entry : existing.entrySet()) {
                this.classValue.remove(entry.getKey());
            }
        }
    }
}
