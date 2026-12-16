// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;

public interface IntIntSortedPair extends IntIntPair, SortedPair<Integer>, Serializable
{
    default IntIntSortedPair of(final int left, final int right) {
        return IntIntImmutableSortedPair.of(left, right);
    }
    
    default boolean contains(final int e) {
        return e == this.leftInt() || e == this.rightInt();
    }
    
    @Deprecated
    default boolean contains(final Object o) {
        return o != null && this.contains((int)o);
    }
}
