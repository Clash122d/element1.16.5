// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.Collection;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.CanIgnoreReturnValue;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;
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
