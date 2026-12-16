// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;

public interface FloatFloatSortedPair extends FloatFloatPair, SortedPair<Float>, Serializable
{
    default FloatFloatSortedPair of(final float left, final float right) {
        return FloatFloatImmutableSortedPair.of(left, right);
    }
    
    default boolean contains(final float e) {
        return e == this.leftFloat() || e == this.rightFloat();
    }
    
    @Deprecated
    default boolean contains(final Object o) {
        return o != null && this.contains((float)o);
    }
}
