// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class BooleanIntMutablePair implements BooleanIntPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected boolean left;
    protected int right;
    
    public BooleanIntMutablePair(final boolean left, final int right) {
        this.left = left;
        this.right = right;
    }
    
    public static BooleanIntMutablePair of(final boolean left, final int right) {
        return new BooleanIntMutablePair(left, right);
    }
    
    @Override
    public boolean leftBoolean() {
        return this.left;
    }
    
    @Override
    public BooleanIntMutablePair left(final boolean l) {
        this.left = l;
        return this;
    }
    
    @Override
    public int rightInt() {
        return this.right;
    }
    
    @Override
    public BooleanIntMutablePair right(final int r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof BooleanIntPair) {
            return this.left == ((BooleanIntPair)other).leftBoolean() && this.right == ((BooleanIntPair)other).rightInt();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return (this.left ? 1231 : 1237) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftBoolean() + "," + this.rightInt() + ">";
    }
}
