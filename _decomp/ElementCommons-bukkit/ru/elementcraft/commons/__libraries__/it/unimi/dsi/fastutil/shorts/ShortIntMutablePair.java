// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ShortIntMutablePair implements ShortIntPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected short left;
    protected int right;
    
    public ShortIntMutablePair(final short left, final int right) {
        this.left = left;
        this.right = right;
    }
    
    public static ShortIntMutablePair of(final short left, final int right) {
        return new ShortIntMutablePair(left, right);
    }
    
    @Override
    public short leftShort() {
        return this.left;
    }
    
    @Override
    public ShortIntMutablePair left(final short l) {
        this.left = l;
        return this;
    }
    
    @Override
    public int rightInt() {
        return this.right;
    }
    
    @Override
    public ShortIntMutablePair right(final int r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ShortIntPair) {
            return this.left == ((ShortIntPair)other).leftShort() && this.right == ((ShortIntPair)other).rightInt();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftShort() + "," + this.rightInt() + ">";
    }
}
