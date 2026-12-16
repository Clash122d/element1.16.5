// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.Collection;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface SetMultimap<K, V> extends Multimap<K, V>
{
    Set<V> get(@ParametricNullness final K key);
    
    @CanIgnoreReturnValue
    Set<V> removeAll(@CheckForNull final Object key);
    
    @CanIgnoreReturnValue
    Set<V> replaceValues(@ParametricNullness final K key, final Iterable<? extends V> values);
    
    Set<Map.Entry<K, V>> entries();
    
    Map<K, Collection<V>> asMap();
    
    boolean equals(@CheckForNull final Object obj);
}
