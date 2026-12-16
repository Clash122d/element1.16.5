// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.repository;

import java.util.function.Function;
import java.util.ArrayList;
import java.util.Optional;
import java.util.List;
import java.util.Set;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;

public interface Repository<K, E extends RepositoryEntry<K>>
{
    @Nullable
    E getOrNull(final K p0);
    
    boolean put(final K p0, final E p1);
    
    boolean remove(final K p0);
    
    Collection<E> list();
    
    Set<K> keys();
    
    default List<E> copyOf() {
        return List.copyOf(this.list());
    }
    
    default boolean removeEntry(final E entry) {
        return this.remove(entry.getKey());
    }
    
    default boolean put(final E entry) {
        return this.put(entry.getKey(), entry);
    }
    
    default Optional<E> get(final K key) {
        return Optional.ofNullable(this.getOrNull(key));
    }
    
    default Collection<E> copy() {
        return new ArrayList<E>(this.list());
    }
    
    default E computeIfAbsent(final K key, final Function<? super K, ? extends E> mappingFunction) {
        E val = this.getOrNull(key);
        if (val == null) {
            val = (E)mappingFunction.apply(key);
            this.put(key, val);
        }
        return val;
    }
    
    default E getOrDefault(final K key, final E defaultValue) {
        final E val = this.getOrNull(key);
        return (val == null) ? defaultValue : val;
    }
}
