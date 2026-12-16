// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

import java.util.Set;
import java.util.Collections;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntFunction;
import java.util.HashMap;
import java.util.EnumMap;
import java.util.function.Function;
import java.util.Map;

public final class Index<K, V>
{
    private final Map<K, V> keyToValue;
    private final Map<V, K> valueToKey;
    
    private Index(final Map<K, V> keyToValue, final Map<V, K> valueToKey) {
        this.keyToValue = keyToValue;
        this.valueToKey = valueToKey;
    }
    
    public static <K, V extends Enum<V>> Index<K, V> create(final Class<V> type, final Function<? super V, ? extends K> keyFunction) {
        return create(type, keyFunction, (V[])type.getEnumConstants());
    }
    
    @SafeVarargs
    public static <K, V extends Enum<V>> Index<K, V> create(final Class<V> type, final Function<? super V, ? extends K> keyFunction, final V... values) {
        return create(values, length -> new EnumMap(type), keyFunction);
    }
    
    @SafeVarargs
    public static <K, V> Index<K, V> create(final Function<? super V, ? extends K> keyFunction, final V... values) {
        return create(values, (IntFunction<Map<V, K>>)HashMap::new, keyFunction);
    }
    
    public static <K, V> Index<K, V> create(final Function<? super V, ? extends K> keyFunction, final List<V> constants) {
        return create(constants, (IntFunction<Map<V, K>>)HashMap::new, keyFunction);
    }
    
    private static <K, V> Index<K, V> create(final V[] values, final IntFunction<Map<V, K>> valueToKeyFactory, final Function<? super V, ? extends K> keyFunction) {
        return create((List<V>)Arrays.asList((V[])values), valueToKeyFactory, keyFunction);
    }
    
    private static <K, V> Index<K, V> create(final List<V> values, final IntFunction<Map<V, K>> valueToKeyFactory, final Function<? super V, ? extends K> keyFunction) {
        final int length = values.size();
        final Map<K, V> keyToValue = new HashMap<K, V>(length);
        final Map<V, K> valueToKey = valueToKeyFactory.apply(length);
        for (int i = 0; i < length; ++i) {
            final V value = values.get(i);
            final K key = (K)keyFunction.apply(value);
            if (keyToValue.putIfAbsent(key, value) != null) {
                throw new IllegalStateException(String.format("Key %s already mapped to value %s", key, keyToValue.get(key)));
            }
            if (valueToKey.putIfAbsent(value, key) != null) {
                throw new IllegalStateException(String.format("Value %s already mapped to key %s", value, valueToKey.get(value)));
            }
        }
        return new Index<K, V>(Collections.unmodifiableMap((Map<? extends K, ? extends V>)keyToValue), Collections.unmodifiableMap((Map<? extends V, ? extends K>)valueToKey));
    }
    
    public Set<K> keys() {
        return Collections.unmodifiableSet((Set<? extends K>)this.keyToValue.keySet());
    }
    
    public K key(final V value) {
        return this.valueToKey.get(value);
    }
    
    public Set<V> values() {
        return Collections.unmodifiableSet((Set<? extends V>)this.valueToKey.keySet());
    }
    
    public V value(final K key) {
        return this.keyToValue.get(key);
    }
}
