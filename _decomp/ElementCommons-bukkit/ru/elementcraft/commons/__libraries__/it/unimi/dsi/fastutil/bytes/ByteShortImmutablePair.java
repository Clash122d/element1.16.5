// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ByteShortImmutablePair implements ByteShortPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final byte left;
    protected final short right;
    
    public ByteShortImmutablePair(final byte left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static ByteShortImmutablePair of(final byte left, final short right) {
        return new ByteShortImmutablePair(left, right);
    }
    
    @Override
    public byte leftByte() {
        return this.left;
    }
    
    @Override
    public short rightShort() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ByteShortPair) {
            return this.left == ((ByteShortPair)other).leftByte() && this.right == ((ByteShortPair)other).rightShort();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftByte() + "," + this.rightShort() + ">";
    }
}
