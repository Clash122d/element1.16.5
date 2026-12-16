// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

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
