// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.collection;

import java.util.Objects;
import javax.annotation.Nonnull;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Set;
import java.util.function.Function;
import java.util.Map;

public class AdaptedMap<K, V, K2, V2> implements IAdaptedMap<K, V, K2, V2>
{
    private final Map<K2, V2> parent;
    private final Function<V2, V> value2;
    private final Function<K2, K> key2;
    private final Function<V, V2> value;
    private final Function<K, K2> key;
    private static final Function SAME;
    private static final Function IMMUTABLE;
    
    public static <K, K2, V> AdaptedMap<K, V, K2, V> keys(final Map<K2, V> parent, final Function<K, K2> key, final Function<K2, K> key2) {
        return new AdaptedMap<K, V, K2, V>(parent, key, key2, AdaptedMap.SAME, AdaptedMap.SAME);
    }
    
    public static <K, V, V2> AdaptedMap<K, V, K, V2> values(final Map<K, V2> parent, final Function<V, V2> value, final Function<V2, V> value2) {
        return new AdaptedMap<K, V, K, V2>(parent, AdaptedMap.SAME, AdaptedMap.SAME, value, value2);
    }
    
    public static <K, K2, V, V2> AdaptedMap<K, V, K2, V2> immutable(final Map<K2, V2> parent, final Function<K2, K> key, final Function<V2, V> value) {
        return new AdaptedMap<K, V, K2, V2>(parent, AdaptedMap.IMMUTABLE, key, AdaptedMap.IMMUTABLE, value);
    }
    
    public AdaptedMap(final Map<K2, V2> parent, final Function<K, K2> key, final Function<K2, K> key2, final Function<V, V2> value, final Function<V2, V> value2) {
        this.parent = parent;
        this.key = key;
        this.value = value;
        this.key2 = key2;
        this.value2 = value2;
    }
    
    @Override
    public Map<K2, V2> getParent() {
        return this.parent;
    }
    
    @Override
    public K2 adaptKey(final K key) {
        return this.key.apply(key);
    }
    
    @Override
    public V2 adaptValue(final V value) {
        return this.value.apply(value);
    }
    
    @Override
    public K adaptKey2(final K2 key) {
        return this.key2.apply(key);
    }
    
    @Override
    public V adaptValue2(final V2 value) {
        return this.value2.apply(value);
    }
    
    @Nonnull
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.isEmpty()) {
            return Collections.emptySet();
        }
        return new AdaptedSetCollection<Object, Map.Entry<K, V>>(this.getParent().entrySet(), (com.google.common.base.Function<?, Map.Entry<K, V>>)new com.google.common.base.Function<Map.Entry<K2, V2>, Map.Entry<K, V>>() {
            private final AdaptedPair entry = new AdaptedPair();
            
            public Map.Entry<K, V> apply(@Nullable final Map.Entry<K2, V2> input) {
                this.entry.input = input;
                return this.entry;
            }
        });
    }
    
    static {
        SAME = (o -> o);
        IMMUTABLE = (o -> {
            throw new UnsupportedOperationException("Immutable");
        });
    }
    
    public class AdaptedPair implements Map.Entry<K, V>
    {
        private Map.Entry<K2, V2> input;
        
        @Override
        public K getKey() {
            return AdaptedMap.this.adaptKey2(this.input.getKey());
        }
        
        @Override
        public V getValue() {
            return AdaptedMap.this.adaptValue2(this.input.getValue());
        }
        
        @Override
        public V setValue(final V value) {
            return AdaptedMap.this.adaptValue2(this.input.setValue(AdaptedMap.this.adaptValue(value)));
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof Map.Entry && Objects.equals(((Map.Entry)o).getKey(), this.getKey()) && Objects.equals(((Map.Entry)o).getValue(), this.getValue());
        }
        
        @Override
        public int hashCode() {
            return 1337;
        }
    }
}
