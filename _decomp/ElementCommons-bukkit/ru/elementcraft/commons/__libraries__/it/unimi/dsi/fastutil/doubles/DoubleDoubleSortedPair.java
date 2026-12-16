// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;

public interface DoubleDoubleSortedPair extends DoubleDoublePair, SortedPair<Double>, Serializable
{
    default DoubleDoubleSortedPair of(final double left, final double right) {
        return DoubleDoubleImmutableSortedPair.of(left, right);
    }
    
    default boolean contains(final double e) {
        return e == this.leftDouble() || e == this.rightDouble();
    }
    
    @Deprecated
    default boolean contains(final Object o) {
        return o != null && this.contains((double)o);
    }
}
