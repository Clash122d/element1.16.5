// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.function.BiFunction;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.DoNotMock;

@DoNotMock("Use ImmutableRangeMap or TreeRangeMap")
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public interface RangeMap<K extends Comparable, V>
{
    @CheckForNull
    V get(final K key);
    
    @CheckForNull
    Map.Entry<Range<K>, V> getEntry(final K key);
    
    Range<K> span();
    
    void put(final Range<K> range, final V value);
    
    void putCoalescing(final Range<K> range, final V value);
    
    void putAll(final RangeMap<K, ? extends V> rangeMap);
    
    void clear();
    
    void remove(final Range<K> range);
    
    void merge(final Range<K> range, @CheckForNull final V value, final BiFunction<? super V, ? super V, ? extends V> remappingFunction);
    
    Map<Range<K>, V> asMapOfRanges();
    
    Map<Range<K>, V> asDescendingMapOfRanges();
    
    RangeMap<K, V> subRangeMap(final Range<K> range);
    
    boolean equals(@CheckForNull final Object o);
    
    int hashCode();
    
    String toString();
}
