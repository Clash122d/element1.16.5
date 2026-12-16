// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import java.util.function.BiFunction;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;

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
