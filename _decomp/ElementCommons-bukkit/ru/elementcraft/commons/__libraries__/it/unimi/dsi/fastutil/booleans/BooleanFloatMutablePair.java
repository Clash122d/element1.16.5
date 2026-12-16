// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class BooleanFloatMutablePair implements BooleanFloatPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected boolean left;
    protected float right;
    
    public BooleanFloatMutablePair(final boolean left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static BooleanFloatMutablePair of(final boolean left, final float right) {
        return new BooleanFloatMutablePair(left, right);
    }
    
    @Override
    public boolean leftBoolean() {
        return this.left;
    }
    
    @Override
    public BooleanFloatMutablePair left(final boolean l) {
        this.left = l;
        return this;
    }
    
    @Override
    public float rightFloat() {
        return this.right;
    }
    
    @Override
    public BooleanFloatMutablePair right(final float r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof BooleanFloatPair) {
            return this.left == ((BooleanFloatPair)other).leftBoolean() && this.right == ((BooleanFloatPair)other).rightFloat();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return (this.left ? 1231 : 1237) * 19 + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftBoolean() + "," + this.rightFloat() + ">";
    }
}
