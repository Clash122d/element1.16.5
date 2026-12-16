// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectObjectImmutableSortedPair;

public interface SortedPair<K extends Comparable<K>> extends Pair<K, K>
{
    default <K extends Comparable<K>> SortedPair<K> of(final K l, final K r) {
        return ObjectObjectImmutableSortedPair.of(l, r);
    }
    
    default boolean contains(final Object o) {
        return Objects.equals(o, this.left()) || Objects.equals(o, this.right());
    }
}
