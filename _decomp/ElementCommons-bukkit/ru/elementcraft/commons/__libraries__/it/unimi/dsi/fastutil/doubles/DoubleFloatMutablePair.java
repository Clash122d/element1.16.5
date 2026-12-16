// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class DoubleFloatMutablePair implements DoubleFloatPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected double left;
    protected float right;
    
    public DoubleFloatMutablePair(final double left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static DoubleFloatMutablePair of(final double left, final float right) {
        return new DoubleFloatMutablePair(left, right);
    }
    
    @Override
    public double leftDouble() {
        return this.left;
    }
    
    @Override
    public DoubleFloatMutablePair left(final double l) {
        this.left = l;
        return this;
    }
    
    @Override
    public float rightFloat() {
        return this.right;
    }
    
    @Override
    public DoubleFloatMutablePair right(final float r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof DoubleFloatPair) {
            return this.left == ((DoubleFloatPair)other).leftDouble() && this.right == ((DoubleFloatPair)other).rightFloat();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.double2int(this.left) * 19 + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftDouble() + "," + this.rightFloat() + ">";
    }
}
