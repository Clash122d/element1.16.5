// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util;

import java.util.AbstractMap;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class UnmodifiableCollections
{
    private UnmodifiableCollections() {
    }
    
    public static <E> List<E> copyOf(final List<E> original) {
        switch (original.size()) {
            case 0: {
                return Collections.emptyList();
            }
            case 1: {
                return Collections.singletonList(original.get(0));
            }
            default: {
                return Collections.unmodifiableList((List<? extends E>)new ArrayList<E>((Collection<? extends E>)original));
            }
        }
    }
    
    public static <E> Set<E> copyOf(final Set<E> original) {
        switch (original.size()) {
            case 0: {
                return Collections.emptySet();
            }
            case 1: {
                return Collections.singleton(original.iterator().next());
            }
            default: {
                return Collections.unmodifiableSet((Set<? extends E>)new LinkedHashSet<E>((Collection<? extends E>)original));
            }
        }
    }
    
    public static <K, V> Map<K, V> copyOf(final Map<K, V> original) {
        switch (original.size()) {
            case 0: {
                return Collections.emptyMap();
            }
            case 1: {
                final Map.Entry<K, V> entry = original.entrySet().iterator().next();
                return Collections.singletonMap(entry.getKey(), entry.getValue());
            }
            default: {
                if (original instanceof LinkedHashMap) {
                    return Collections.unmodifiableMap((Map<? extends K, ? extends V>)new LinkedHashMap<K, V>((Map<? extends K, ? extends V>)original));
                }
                return Collections.unmodifiableMap((Map<? extends K, ? extends V>)new HashMap<K, V>((Map<? extends K, ? extends V>)original));
            }
        }
    }
    
    @SafeVarargs
    public static <E> List<E> toList(final E... original) {
        switch (original.length) {
            case 0: {
                return Collections.emptyList();
            }
            case 1: {
                return Collections.singletonList(original[0]);
            }
            default: {
                return Collections.unmodifiableList((List<? extends E>)new ArrayList<E>((Collection<? extends E>)Arrays.asList(original)));
            }
        }
    }
    
    @SafeVarargs
    public static <E> Set<E> toSet(final E... original) {
        switch (original.length) {
            case 0: {
                return Collections.emptySet();
            }
            case 1: {
                return Collections.singleton(original[0]);
            }
            default: {
                return Collections.unmodifiableSet((Set<? extends E>)new LinkedHashSet<E>((Collection<? extends E>)Arrays.asList(original)));
            }
        }
    }
    
    public static <K, V> Map<K, V> buildMap(final Consumer<Map<K, V>> handler) {
        final Map<K, V> builder = new LinkedHashMap<K, V>();
        Objects.requireNonNull(handler, "handler").accept(builder);
        return Collections.unmodifiableMap((Map<? extends K, ? extends V>)builder);
    }
    
    public static <K, V> Map.Entry<K, V> immutableMapEntry(final K key, final V value) {
        return new AbstractMap.SimpleImmutableEntry<K, V>(key, value);
    }
}
