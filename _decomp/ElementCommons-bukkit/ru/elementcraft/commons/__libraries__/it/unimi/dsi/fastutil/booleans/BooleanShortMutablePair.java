// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class BooleanShortMutablePair implements BooleanShortPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected boolean left;
    protected short right;
    
    public BooleanShortMutablePair(final boolean left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static BooleanShortMutablePair of(final boolean left, final short right) {
        return new BooleanShortMutablePair(left, right);
    }
    
    @Override
    public boolean leftBoolean() {
        return this.left;
    }
    
    @Override
    public BooleanShortMutablePair left(final boolean l) {
        this.left = l;
        return this;
    }
    
    @Override
    public short rightShort() {
        return this.right;
    }
    
    @Override
    public BooleanShortMutablePair right(final short r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof BooleanShortPair) {
            return this.left == ((BooleanShortPair)other).leftBoolean() && this.right == ((BooleanShortPair)other).rightShort();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return (this.left ? 1231 : 1237) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftBoolean() + "," + this.rightShort() + ">";
    }
}
