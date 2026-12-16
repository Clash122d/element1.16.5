// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import com.google.common.collect.ImmutableSortedMap;
import java.util.function.Supplier;
import java.util.function.Function;
import com.google.common.collect.ImmutableSortedSet;
import java.util.Comparator;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableList;
import java.util.stream.Collector;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class ImmutableCollectors
{
    private static final Collector<Object, ImmutableList.Builder<Object>, ImmutableList<Object>> LIST;
    private static final Collector<Object, ImmutableSet.Builder<Object>, ImmutableSet<Object>> SET;
    private static final Collector<Map.Entry<Object, Object>, ImmutableMap.Builder<Object, Object>, ImmutableMap<Object, Object>> MAP;
    private static final Collector<Map.Entry<Object, Object>, ImmutableBiMap.Builder<Object, Object>, ImmutableBiMap<Object, Object>> BIMAP;
    
    public static <T> Collector<T, ImmutableList.Builder<T>, ImmutableList<T>> toList() {
        return (Collector<T, ImmutableList.Builder<T>, ImmutableList<T>>)ImmutableCollectors.LIST;
    }
    
    public static <T> Collector<T, ImmutableSet.Builder<T>, ImmutableSet<T>> toSet() {
        return (Collector<T, ImmutableSet.Builder<T>, ImmutableSet<T>>)ImmutableCollectors.SET;
    }
    
    public static <K, V> Collector<Map.Entry<? extends K, ? extends V>, ImmutableMap.Builder<K, V>, ImmutableMap<K, V>> toMap() {
        return (Collector<Map.Entry<? extends K, ? extends V>, ImmutableMap.Builder<K, V>, ImmutableMap<K, V>>)ImmutableCollectors.MAP;
    }
    
    public static <K, V> Collector<Map.Entry<? extends K, ? extends V>, ImmutableBiMap.Builder<K, V>, ImmutableBiMap<K, V>> toBiMap() {
        return (Collector<Map.Entry<? extends K, ? extends V>, ImmutableBiMap.Builder<K, V>, ImmutableBiMap<K, V>>)ImmutableCollectors.BIMAP;
    }
    
    public static <E> Collector<E, ?, ImmutableSortedSet<E>> toSortedSet(final Comparator<? super E> comparator) {
        return Collector.of(() -> new ImmutableSortedSet.Builder(comparator), ImmutableSortedSet.Builder::add, (l, r) -> l.addAll((Iterable)r.build()), ImmutableSortedSet.Builder::build, new Collector.Characteristics[0]);
    }
    
    public static <T, K, V> Collector<T, ImmutableMap.Builder<K, V>, ImmutableMap<K, V>> toMap(final Function<? super T, ? extends K> keyMapper, final Function<? super T, ? extends V> valueMapper) {
        return Collector.of(ImmutableMap.Builder::new, (r, t) -> r.put(keyMapper.apply(t), valueMapper.apply(t)), (l, r) -> l.putAll((Map)r.build()), ImmutableMap.Builder::build, new Collector.Characteristics[0]);
    }
    
    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> toBiMap(final Function<? super T, ? extends K> keyMapper, final Function<? super T, ? extends V> valueMapper) {
        return Collector.of((Supplier<?>)ImmutableBiMap.Builder::new, (builder, input) -> builder.put(keyMapper.apply(input), valueMapper.apply(input)), (l, r) -> l.putAll((Map)r.build()), ImmutableBiMap.Builder::build, new Collector.Characteristics[0]);
    }
    
    public static <T, K, V> Collector<T, ?, ImmutableSortedMap<K, V>> toSortedMap(final Comparator<? super K> comparator, final Function<? super T, ? extends K> keyMapper, final Function<? super T, ? extends V> valueMapper) {
        return Collector.of(() -> new ImmutableSortedMap.Builder(comparator), (builder, input) -> builder.put(keyMapper.apply(input), valueMapper.apply(input)), (l, r) -> l.putAll((Map)r.build()), ImmutableSortedMap.Builder::build, new Collector.Characteristics[] { Collector.Characteristics.UNORDERED });
    }
    
    private ImmutableCollectors() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        LIST = Collector.of(ImmutableList.Builder::new, ImmutableList.Builder::add, (l, r) -> l.addAll((Iterable)r.build()), ImmutableList.Builder::build, new Collector.Characteristics[0]);
        SET = Collector.of(ImmutableSet.Builder::new, ImmutableSet.Builder::add, (l, r) -> l.addAll((Iterable)r.build()), ImmutableSet.Builder::build, new Collector.Characteristics[0]);
        MAP = Collector.of(ImmutableMap.Builder::new, (r, t) -> r.put(t.getKey(), t.getValue()), (l, r) -> l.putAll((Map)r.build()), ImmutableMap.Builder::build, new Collector.Characteristics[0]);
        BIMAP = Collector.of(ImmutableBiMap.Builder::new, (r, t) -> r.put(t.getKey(), t.getValue()), (l, r) -> l.putAll((Map)r.build()), ImmutableBiMap.Builder::build, new Collector.Characteristics[0]);
    }
}
