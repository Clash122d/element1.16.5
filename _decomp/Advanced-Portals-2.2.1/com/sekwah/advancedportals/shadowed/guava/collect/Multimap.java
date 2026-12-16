// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.function.BiConsumer;
import java.util.Map;
import java.util.Set;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CompatibleWith;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.DoNotMock;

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
