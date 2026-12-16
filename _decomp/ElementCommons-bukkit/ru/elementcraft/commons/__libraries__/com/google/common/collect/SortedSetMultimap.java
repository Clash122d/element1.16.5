// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import java.util.Set;
import java.util.Comparator;
import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.SortedSet;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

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
