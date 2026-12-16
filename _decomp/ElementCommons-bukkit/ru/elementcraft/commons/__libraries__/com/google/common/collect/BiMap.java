// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
import java.util.Map;

@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface BiMap<K, V> extends Map<K, V>
{
    @CheckForNull
    @CanIgnoreReturnValue
    V put(@ParametricNullness final K key, @ParametricNullness final V value);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V forcePut(@ParametricNullness final K key, @ParametricNullness final V value);
    
    void putAll(final Map<? extends K, ? extends V> map);
    
    Set<V> values();
    
    BiMap<V, K> inverse();
}
