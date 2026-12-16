// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ByteByteImmutablePair implements ByteBytePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final byte left;
    protected final byte right;
    
    public ByteByteImmutablePair(final byte left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static ByteByteImmutablePair of(final byte left, final byte right) {
        return new ByteByteImmutablePair(left, right);
    }
    
    @Override
    public byte leftByte() {
        return this.left;
    }
    
    @Override
    public byte rightByte() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ByteBytePair) {
            return this.left == ((ByteBytePair)other).leftByte() && this.right == ((ByteBytePair)other).rightByte();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftByte() + "," + this.rightByte() + ">";
    }
}
