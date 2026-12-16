// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;
import java.io.Serializable;

public class FloatFloatImmutableSortedPair extends FloatFloatImmutablePair implements FloatFloatSortedPair, Serializable
{
    private static final long serialVersionUID = 0L;
    
    private FloatFloatImmutableSortedPair(final float left, final float right) {
        super(left, right);
    }
    
    public static FloatFloatImmutableSortedPair of(final float left, final float right) {
        if (left <= right) {
            return new FloatFloatImmutableSortedPair(left, right);
        }
        return new FloatFloatImmutableSortedPair(right, left);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof FloatFloatSortedPair) {
            return this.left == ((FloatFloatSortedPair)other).leftFloat() && this.right == ((FloatFloatSortedPair)other).rightFloat();
        }
        return other instanceof SortedPair && Objects.equals(this.left, ((SortedPair)other).left()) && Objects.equals(this.right, ((SortedPair)other).right());
    }
    
    @Override
    public String toString() {
        return "{" + this.leftFloat() + "," + this.rightFloat() + "}";
    }
}
