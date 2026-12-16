// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ByteIntMutablePair implements ByteIntPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected byte left;
    protected int right;
    
    public ByteIntMutablePair(final byte left, final int right) {
        this.left = left;
        this.right = right;
    }
    
    public static ByteIntMutablePair of(final byte left, final int right) {
        return new ByteIntMutablePair(left, right);
    }
    
    @Override
    public byte leftByte() {
        return this.left;
    }
    
    @Override
    public ByteIntMutablePair left(final byte l) {
        this.left = l;
        return this;
    }
    
    @Override
    public int rightInt() {
        return this.right;
    }
    
    @Override
    public ByteIntMutablePair right(final int r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ByteIntPair) {
            return this.left == ((ByteIntPair)other).leftByte() && this.right == ((ByteIntPair)other).rightInt();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftByte() + "," + this.rightInt() + ">";
    }
}
