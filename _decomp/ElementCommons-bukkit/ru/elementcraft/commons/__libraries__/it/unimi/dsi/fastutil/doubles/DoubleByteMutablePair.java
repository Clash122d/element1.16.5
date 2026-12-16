// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class DoubleByteMutablePair implements DoubleBytePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected double left;
    protected byte right;
    
    public DoubleByteMutablePair(final double left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static DoubleByteMutablePair of(final double left, final byte right) {
        return new DoubleByteMutablePair(left, right);
    }
    
    @Override
    public double leftDouble() {
        return this.left;
    }
    
    @Override
    public DoubleByteMutablePair left(final double l) {
        this.left = l;
        return this;
    }
    
    @Override
    public byte rightByte() {
        return this.right;
    }
    
    @Override
    public DoubleByteMutablePair right(final byte r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof DoubleBytePair) {
            return this.left == ((DoubleBytePair)other).leftDouble() && this.right == ((DoubleBytePair)other).rightByte();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.double2int(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftDouble() + "," + this.rightByte() + ">";
    }
}
