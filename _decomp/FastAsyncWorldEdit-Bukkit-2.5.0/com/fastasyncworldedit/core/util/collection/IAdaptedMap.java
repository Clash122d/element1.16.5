// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import com.google.common.base.Function;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.Iterator;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Map;

public interface IAdaptedMap<K, V, K2, V2> extends Map<K, V>
{
    Map<K2, V2> getParent();
    
    K2 adaptKey(final K key);
    
    V2 adaptValue(final V value);
    
    K adaptKey2(final K2 key);
    
    V adaptValue2(final V2 value);
    
    default int size() {
        return this.getParent().size();
    }
    
    default boolean isEmpty() {
        return this.getParent().isEmpty();
    }
    
    default boolean containsKey(final Object key) {
        return this.getParent().containsKey(this.adaptKey(key));
    }
    
    default boolean containsValue(final Object value) {
        return this.getParent().containsValue(this.adaptValue(value));
    }
    
    default V get(final Object key) {
        return this.adaptValue2(this.getParent().get(this.adaptKey(key)));
    }
    
    @Nullable
    default V put(final K key, final V value) {
        return this.adaptValue2(this.getParent().put(this.adaptKey(key), this.adaptValue(value)));
    }
    
    default V remove(final Object key) {
        return this.adaptValue2(this.getParent().remove(this.adaptKey(key)));
    }
    
    default void putAll(@Nonnull final Map<? extends K, ? extends V> m) {
        for (final Entry<? extends K, ? extends V> entry : m.entrySet()) {
            this.put(entry.getKey(), entry.getValue());
        }
    }
    
    default void clear() {
        this.getParent().clear();
    }
    
    @Nonnull
    default Set<K> keySet() {
        if (this.isEmpty()) {
            return Collections.emptySet();
        }
        return new AdaptedSetCollection<Object, K>(this.getParent().keySet(), (com.google.common.base.Function<?, K>)this::adaptKey2);
    }
    
    @Nonnull
    default Collection<V> values() {
        if (this.isEmpty()) {
            return (Collection<V>)Collections.emptySet();
        }
        return new AdaptedSetCollection<Object, V>(this.getParent().values(), (com.google.common.base.Function<?, V>)this::adaptValue2);
    }
    
    @Nonnull
    default Set<Entry<K, V>> entrySet() {
        if (this.isEmpty()) {
            return Collections.emptySet();
        }
        return new AdaptedSetCollection<Object, Entry<K, V>>(this.getParent().entrySet(), (com.google.common.base.Function<?, Entry<K, V>>)new Function<Entry<K2, V2>, Entry<K, V>>() {
            private final MutablePair<K, V> entry = new MutablePair<K, V>();
            
            public Entry<K, V> apply(@Nullable final Entry<K2, V2> input) {
                this.entry.setKey(IAdaptedMap.this.adaptKey2(input.getKey()));
                this.entry.setValue(IAdaptedMap.this.adaptValue2(input.getValue()));
                return this.entry;
            }
        });
    }
}
