// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Objects;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.concurrent.ConcurrentMap;
import java.util.Map;

final class MapConfigValue<N extends ScopedConfigurationNode<N>, A extends AbstractConfigurationNode<N, A>> implements ConfigValue<N, A>
{
    private final A holder;
    volatile Map<Object, A> values;
    
    MapConfigValue(final A holder) {
        this.holder = holder;
        this.values = this.newMap();
    }
    
    private Map<Object, A> newMap() {
        final Map<Object, A> ret = this.holder.options().mapFactory().create();
        if (!(ret instanceof ConcurrentMap)) {
            return Collections.synchronizedMap(ret);
        }
        return ret;
    }
    
    @Override
    public Object get() {
        final Map<Object, Object> value = new LinkedHashMap<Object, Object>();
        for (final Map.Entry<Object, A> ent : this.values.entrySet()) {
            value.put(ent.getKey(), ent.getValue().raw());
        }
        return value;
    }
    
    public Map<Object, N> unwrapped() {
        final Map<Object, N> unwrapped = new LinkedHashMap<Object, N>();
        this.values.forEach((k, v) -> unwrapped.put(k, v.self()));
        return Collections.unmodifiableMap((Map<?, ? extends N>)unwrapped);
    }
    
    @Override
    public void set(final Object value) {
        if (value instanceof Map) {
            final Map<Object, A> newValue = this.newMap();
            for (final Map.Entry<?, ?> ent : ((Map)value).entrySet()) {
                if (ent.getValue() == null) {
                    continue;
                }
                final A child = ((AbstractConfigurationNode<N, A>)this.holder).createNode(ent.getKey());
                newValue.put(ent.getKey(), child);
                child.attached = true;
                child.raw((Object)ent.getValue());
            }
            synchronized (this) {
                final Map<Object, A> oldMap = this.values;
                this.values = newValue;
                this.detachChildren(oldMap);
            }
            return;
        }
        throw new IllegalArgumentException("Map configuration values can only be set to values of type Map");
    }
    
    @Override
    public A putChild(final Object key, final A value) {
        if (value == null) {
            return this.values.remove(key);
        }
        return this.values.put(key, value);
    }
    
    @Override
    public A putChildIfAbsent(final Object key, final A value) {
        if (value == null) {
            return this.values.remove(key);
        }
        return this.values.putIfAbsent(key, value);
    }
    
    @Override
    public A child(final Object key) {
        return this.values.get(key);
    }
    
    @Override
    public Iterable<A> iterateChildren() {
        return this.values.values();
    }
    
    @Override
    public MapConfigValue<N, A> copy(final A holder) {
        final MapConfigValue<N, A> copy = new MapConfigValue<N, A>(holder);
        for (final Map.Entry<Object, A> ent : this.values.entrySet()) {
            copy.values.put(ent.getKey(), ((AbstractConfigurationNode<N, A>)ent.getValue()).copy(holder));
        }
        return copy;
    }
    
    @Override
    public boolean isEmpty() {
        return this.values.isEmpty();
    }
    
    private void detachChildren(final Map<Object, ? extends AbstractConfigurationNode<?, ?>> map) {
        for (final AbstractConfigurationNode<?, ?> value : map.values()) {
            value.attached = false;
            if (Objects.equals(value.parent(), this.holder)) {
                value.clear();
            }
        }
    }
    
    @Override
    public void clear() {
        synchronized (this) {
            final Map<Object, A> oldMap = this.values;
            this.values = this.newMap();
            this.detachChildren(oldMap);
        }
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapConfigValue)) {
            return false;
        }
        final MapConfigValue<?, ?> that = (MapConfigValue<?, ?>)other;
        return Objects.equals(this.values, that.values);
    }
    
    @Override
    public int hashCode() {
        return this.values.hashCode();
    }
    
    @Override
    public String toString() {
        return "MapConfigValue{values=" + this.values + '}';
    }
}
