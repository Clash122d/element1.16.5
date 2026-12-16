// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import java.util.Collection;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@GwtCompatible(emulated = true)
abstract class ArrayListMultimapGwtSerializationDependencies<K, V> extends AbstractListMultimap<K, V>
{
    ArrayListMultimapGwtSerializationDependencies(final Map<K, Collection<V>> map) {
        super(map);
    }
}
