// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;
import java.io.Serializable;

public class DoubleDoubleImmutableSortedPair extends DoubleDoubleImmutablePair implements DoubleDoubleSortedPair, Serializable
{
    private static final long serialVersionUID = 0L;
    
    private DoubleDoubleImmutableSortedPair(final double left, final double right) {
        super(left, right);
    }
    
    public static DoubleDoubleImmutableSortedPair of(final double left, final double right) {
        if (left <= right) {
            return new DoubleDoubleImmutableSortedPair(left, right);
        }
        return new DoubleDoubleImmutableSortedPair(right, left);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof DoubleDoubleSortedPair) {
            return this.left == ((DoubleDoubleSortedPair)other).leftDouble() && this.right == ((DoubleDoubleSortedPair)other).rightDouble();
        }
        return other instanceof SortedPair && Objects.equals(this.left, ((SortedPair)other).left()) && Objects.equals(this.right, ((SortedPair)other).right());
    }
    
    @Override
    public String toString() {
        return "{" + this.leftDouble() + "," + this.rightDouble() + "}";
    }
}
