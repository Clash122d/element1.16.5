// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ShortByteMutablePair implements ShortBytePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected short left;
    protected byte right;
    
    public ShortByteMutablePair(final short left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static ShortByteMutablePair of(final short left, final byte right) {
        return new ShortByteMutablePair(left, right);
    }
    
    @Override
    public short leftShort() {
        return this.left;
    }
    
    @Override
    public ShortByteMutablePair left(final short l) {
        this.left = l;
        return this;
    }
    
    @Override
    public byte rightByte() {
        return this.right;
    }
    
    @Override
    public ShortByteMutablePair right(final byte r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ShortBytePair) {
            return this.left == ((ShortBytePair)other).leftShort() && this.right == ((ShortBytePair)other).rightByte();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftShort() + "," + this.rightByte() + ">";
    }
}
