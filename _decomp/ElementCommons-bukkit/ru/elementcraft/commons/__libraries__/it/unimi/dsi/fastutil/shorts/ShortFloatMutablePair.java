// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ShortFloatMutablePair implements ShortFloatPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected short left;
    protected float right;
    
    public ShortFloatMutablePair(final short left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static ShortFloatMutablePair of(final short left, final float right) {
        return new ShortFloatMutablePair(left, right);
    }
    
    @Override
    public short leftShort() {
        return this.left;
    }
    
    @Override
    public ShortFloatMutablePair left(final short l) {
        this.left = l;
        return this;
    }
    
    @Override
    public float rightFloat() {
        return this.right;
    }
    
    @Override
    public ShortFloatMutablePair right(final float r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ShortFloatPair) {
            return this.left == ((ShortFloatPair)other).leftShort() && this.right == ((ShortFloatPair)other).rightFloat();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftShort() + "," + this.rightFloat() + ">";
    }
}
