// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class DoubleShortMutablePair implements DoubleShortPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected double left;
    protected short right;
    
    public DoubleShortMutablePair(final double left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static DoubleShortMutablePair of(final double left, final short right) {
        return new DoubleShortMutablePair(left, right);
    }
    
    @Override
    public double leftDouble() {
        return this.left;
    }
    
    @Override
    public DoubleShortMutablePair left(final double l) {
        this.left = l;
        return this;
    }
    
    @Override
    public short rightShort() {
        return this.right;
    }
    
    @Override
    public DoubleShortMutablePair right(final short r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof DoubleShortPair) {
            return this.left == ((DoubleShortPair)other).leftDouble() && this.right == ((DoubleShortPair)other).rightShort();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.double2int(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftDouble() + "," + this.rightShort() + ">";
    }
}
