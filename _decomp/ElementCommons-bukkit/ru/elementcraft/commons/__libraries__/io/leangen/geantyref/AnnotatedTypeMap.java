// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.function.BiFunction;
import java.util.function.BiConsumer;
import java.util.Collection;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.AbstractMap;
import java.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.lang.reflect.AnnotatedType;

public class AnnotatedTypeMap<K extends AnnotatedType, V> implements Map<K, V>
{
    private final Map<K, V> inner;
    
    public AnnotatedTypeMap() {
        this((Map)new HashMap());
    }
    
    public AnnotatedTypeMap(final Map<K, V> inner) {
        Objects.requireNonNull(inner);
        if (!inner.isEmpty()) {
            throw new IllegalArgumentException("The provided map must be empty");
        }
        this.inner = inner;
    }
    
    @Override
    public int size() {
        return this.inner.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.inner.isEmpty();
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return key instanceof AnnotatedType && this.inner.containsKey(GenericTypeReflector.toCanonical(key));
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.inner.containsValue(value);
    }
    
    @Override
    public V get(final Object key) {
        return (key instanceof AnnotatedType) ? this.inner.get(GenericTypeReflector.toCanonical(key)) : null;
    }
    
    @Override
    public V put(final K key, final V value) {
        return this.inner.put(GenericTypeReflector.toCanonical(key), value);
    }
    
    @Override
    public V remove(final Object key) {
        return (key instanceof AnnotatedType) ? this.inner.remove(GenericTypeReflector.toCanonical(key)) : null;
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> m) {
        final Map<? extends K, ? extends V> canonical = m.entrySet().stream().map(e -> new AbstractMap.SimpleEntry(GenericTypeReflector.toCanonical((Object)e.getKey()), e.getValue())).collect(Collectors.toMap((Function<? super Object, ? extends K>)AbstractMap.SimpleEntry::getKey, (Function<? super Object, ? extends V>)AbstractMap.SimpleEntry::getValue));
        this.inner.putAll(canonical);
    }
    
    @Override
    public void clear() {
        this.inner.clear();
    }
    
    @Override
    public Set<K> keySet() {
        return this.inner.keySet();
    }
    
    @Override
    public Collection<V> values() {
        return this.inner.values();
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        return this.inner.entrySet();
    }
    
    @Override
    public boolean equals(final Object o) {
        return this.inner.equals(o);
    }
    
    @Override
    public int hashCode() {
        return this.inner.hashCode();
    }
    
    @Override
    public V getOrDefault(final Object key, final V defaultValue) {
        return (key instanceof AnnotatedType) ? this.inner.getOrDefault(GenericTypeReflector.toCanonical(key), defaultValue) : defaultValue;
    }
    
    @Override
    public void forEach(final BiConsumer<? super K, ? super V> action) {
        this.inner.forEach(action);
    }
    
    @Override
    public void replaceAll(final BiFunction<? super K, ? super V, ? extends V> function) {
        this.inner.replaceAll(function);
    }
    
    @Override
    public V putIfAbsent(final K key, final V value) {
        return this.inner.putIfAbsent(GenericTypeReflector.toCanonical(key), value);
    }
    
    @Override
    public boolean remove(final Object key, final Object value) {
        return key instanceof AnnotatedType && this.inner.remove(GenericTypeReflector.toCanonical(key), value);
    }
    
    @Override
    public boolean replace(final K key, final V oldValue, final V newValue) {
        return this.inner.replace(GenericTypeReflector.toCanonical(key), oldValue, newValue);
    }
    
    @Override
    public V replace(final K key, final V value) {
        return this.inner.replace(GenericTypeReflector.toCanonical(key), value);
    }
    
    @Override
    public V computeIfAbsent(final K key, final Function<? super K, ? extends V> mappingFunction) {
        return this.inner.computeIfAbsent(GenericTypeReflector.toCanonical(key), mappingFunction);
    }
    
    @Override
    public V computeIfPresent(final K key, final BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        return this.inner.computeIfPresent(GenericTypeReflector.toCanonical(key), remappingFunction);
    }
    
    @Override
    public V compute(final K key, final BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        return this.inner.compute(GenericTypeReflector.toCanonical(key), remappingFunction);
    }
    
    @Override
    public V merge(final K key, final V value, final BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        return this.inner.merge(GenericTypeReflector.toCanonical(key), value, remappingFunction);
    }
}
