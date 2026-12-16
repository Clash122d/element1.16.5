// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.Set;
import java.util.Comparator;
import java.util.Collection;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.SortedSet;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface SortedSetMultimap<K, V> extends SetMultimap<K, V>
{
    SortedSet<V> get(@ParametricNullness final K key);
    
    @CanIgnoreReturnValue
    SortedSet<V> removeAll(@CheckForNull final Object key);
    
    @CanIgnoreReturnValue
    SortedSet<V> replaceValues(@ParametricNullness final K key, final Iterable<? extends V> values);
    
    Map<K, Collection<V>> asMap();
    
    @CheckForNull
    Comparator<? super V> valueComparator();
}
