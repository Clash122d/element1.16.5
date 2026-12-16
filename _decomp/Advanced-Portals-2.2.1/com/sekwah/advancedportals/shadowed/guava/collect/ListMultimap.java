// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.Collection;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.List;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface ListMultimap<K, V> extends Multimap<K, V>
{
    List<V> get(@ParametricNullness final K key);
    
    @CanIgnoreReturnValue
    List<V> removeAll(@CheckForNull final Object key);
    
    @CanIgnoreReturnValue
    List<V> replaceValues(@ParametricNullness final K key, final Iterable<? extends V> values);
    
    Map<K, Collection<V>> asMap();
    
    boolean equals(@CheckForNull final Object obj);
}
