// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class BooleanDoubleMutablePair implements BooleanDoublePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected boolean left;
    protected double right;
    
    public BooleanDoubleMutablePair(final boolean left, final double right) {
        this.left = left;
        this.right = right;
    }
    
    public static BooleanDoubleMutablePair of(final boolean left, final double right) {
        return new BooleanDoubleMutablePair(left, right);
    }
    
    @Override
    public boolean leftBoolean() {
        return this.left;
    }
    
    @Override
    public BooleanDoubleMutablePair left(final boolean l) {
        this.left = l;
        return this;
    }
    
    @Override
    public double rightDouble() {
        return this.right;
    }
    
    @Override
    public BooleanDoubleMutablePair right(final double r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof BooleanDoublePair) {
            return this.left == ((BooleanDoublePair)other).leftBoolean() && this.right == ((BooleanDoublePair)other).rightDouble();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return (this.left ? 1231 : 1237) * 19 + HashCommon.double2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftBoolean() + "," + this.rightDouble() + ">";
    }
}
