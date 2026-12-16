// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import java.util.function.BiPredicate;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;
import java.util.function.Supplier;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import java.util.Map;

public interface CaseInsensitiveMap<V> extends Map<CaseInsensitiveString, V>
{
    default V put(@NotNull final String key, final V value) {
        return this.put(new CaseInsensitiveString(key), value);
    }
    
    default V remove(@NotNull final String key) {
        return this.remove(new CaseInsensitiveString(key));
    }
    
    default V get(@NotNull final String key) {
        return this.get(new CaseInsensitiveString(key));
    }
    
    default V getOrDefault(@NotNull final String key, final V defaultValue) {
        return this.getOrDefault(new CaseInsensitiveString(key), defaultValue);
    }
    
    default boolean containsKey(@NotNull final String key) {
        return this.containsKey(new CaseInsensitiveString(key));
    }
    
    default boolean remove(@NotNull final String key, final V value) {
        return this.remove(new CaseInsensitiveString(key), value);
    }
    
    default void putAllString(@NotNull final Map<? extends String, ? extends V> map) {
        final Map<CaseInsensitiveString, V> caseInsensitiveStringMap = new LinkedHashMap<CaseInsensitiveString, V>();
        for (final Entry<? extends String, ? extends V> entry : map.entrySet()) {
            caseInsensitiveStringMap.put(new CaseInsensitiveString((String)entry.getKey()), (V)entry.getValue());
        }
        this.putAll((Map<? extends CaseInsensitiveString, ? extends V>)caseInsensitiveStringMap);
    }
    
    default V putIfAbsent(@NotNull final String key, final V value) {
        return this.putIfAbsent(new CaseInsensitiveString(key), value);
    }
    
    default V computeIfAbsent(@NotNull final String key, final Supplier<V> valueSupplier) {
        return this.computeIfAbsent(new CaseInsensitiveString(key), k -> valueSupplier.get());
    }
    
    default V compute(@NotNull final String key, final UnaryOperator<V> remappingFunction) {
        return this.compute(new CaseInsensitiveString(key), (k, v) -> remappingFunction.apply(v));
    }
    
    default V computeIfPresent(@NotNull final String key, final UnaryOperator<V> remappingFunction) {
        return this.computeIfPresent(new CaseInsensitiveString(key), (k, v) -> remappingFunction.apply(v));
    }
    
    default V merge(@NotNull final String key, final V value, final BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        return this.merge(new CaseInsensitiveString(key), value, remappingFunction);
    }
    
    default boolean removeIf(@NotNull final String key, @NotNull final Predicate<V> filter) {
        final AtomicBoolean removed = new AtomicBoolean(false);
        this.computeIfPresent(new CaseInsensitiveString(key), (k, value) -> {
            if (filter.test(value)) {
                removed.set(true);
                return null;
            }
            else {
                return value;
            }
        });
        return removed.get();
    }
    
    default boolean removeAllIf(@NotNull final BiPredicate<CaseInsensitiveString, V> filter) {
        return this.entrySet().removeIf(entry -> filter.test(entry.getKey(), entry.getValue()));
    }
}
