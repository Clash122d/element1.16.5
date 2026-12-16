// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;

public interface LongLongSortedPair extends LongLongPair, SortedPair<Long>, Serializable
{
    default LongLongSortedPair of(final long left, final long right) {
        return LongLongImmutableSortedPair.of(left, right);
    }
    
    default boolean contains(final long e) {
        return e == this.leftLong() || e == this.rightLong();
    }
    
    @Deprecated
    default boolean contains(final Object o) {
        return o != null && this.contains((long)o);
    }
}
