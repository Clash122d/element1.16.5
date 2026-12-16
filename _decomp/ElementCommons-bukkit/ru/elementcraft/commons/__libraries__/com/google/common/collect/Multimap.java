// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.function.BiConsumer;
import java.util.Map;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CompatibleWith;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;

@DoNotMock("Use ImmutableMultimap, HashMultimap, or another implementation")
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface Multimap<K, V>
{
    int size();
    
    boolean isEmpty();
    
    boolean containsKey(@CheckForNull @CompatibleWith("K") final Object key);
    
    boolean containsValue(@CheckForNull @CompatibleWith("V") final Object value);
    
    boolean containsEntry(@CheckForNull @CompatibleWith("K") final Object key, @CheckForNull @CompatibleWith("V") final Object value);
    
    @CanIgnoreReturnValue
    boolean put(@ParametricNullness final K key, @ParametricNullness final V value);
    
    @CanIgnoreReturnValue
    boolean remove(@CheckForNull @CompatibleWith("K") final Object key, @CheckForNull @CompatibleWith("V") final Object value);
    
    @CanIgnoreReturnValue
    boolean putAll(@ParametricNullness final K key, final Iterable<? extends V> values);
    
    @CanIgnoreReturnValue
    boolean putAll(final Multimap<? extends K, ? extends V> multimap);
    
    @CanIgnoreReturnValue
    Collection<V> replaceValues(@ParametricNullness final K key, final Iterable<? extends V> values);
    
    @CanIgnoreReturnValue
    Collection<V> removeAll(@CheckForNull @CompatibleWith("K") final Object key);
    
    void clear();
    
    Collection<V> get(@ParametricNullness final K key);
    
    Set<K> keySet();
    
    Multiset<K> keys();
    
    Collection<V> values();
    
    Collection<Map.Entry<K, V>> entries();
    
    default void forEach(final BiConsumer<? super K, ? super V> action) {
        Preconditions.checkNotNull(action);
        this.entries().forEach(entry -> action.accept(entry.getKey(), entry.getValue()));
    }
    
    Map<K, Collection<V>> asMap();
    
    boolean equals(@CheckForNull final Object obj);
    
    int hashCode();
}
