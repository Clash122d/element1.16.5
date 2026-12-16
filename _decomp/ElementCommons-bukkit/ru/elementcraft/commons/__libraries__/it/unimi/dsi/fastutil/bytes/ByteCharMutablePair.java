// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ByteCharMutablePair implements ByteCharPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected byte left;
    protected char right;
    
    public ByteCharMutablePair(final byte left, final char right) {
        this.left = left;
        this.right = right;
    }
    
    public static ByteCharMutablePair of(final byte left, final char right) {
        return new ByteCharMutablePair(left, right);
    }
    
    @Override
    public byte leftByte() {
        return this.left;
    }
    
    @Override
    public ByteCharMutablePair left(final byte l) {
        this.left = l;
        return this;
    }
    
    @Override
    public char rightChar() {
        return this.right;
    }
    
    @Override
    public ByteCharMutablePair right(final char r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ByteCharPair) {
            return this.left == ((ByteCharPair)other).leftByte() && this.right == ((ByteCharPair)other).rightChar();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftByte() + "," + this.rightChar() + ">";
    }
}
