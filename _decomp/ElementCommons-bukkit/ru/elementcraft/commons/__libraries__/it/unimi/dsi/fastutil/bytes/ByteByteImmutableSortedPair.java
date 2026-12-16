// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SortedPair;
import java.io.Serializable;

public class ByteByteImmutableSortedPair extends ByteByteImmutablePair implements ByteByteSortedPair, Serializable
{
    private static final long serialVersionUID = 0L;
    
    private ByteByteImmutableSortedPair(final byte left, final byte right) {
        super(left, right);
    }
    
    public static ByteByteImmutableSortedPair of(final byte left, final byte right) {
        if (left <= right) {
            return new ByteByteImmutableSortedPair(left, right);
        }
        return new ByteByteImmutableSortedPair(right, left);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ByteByteSortedPair) {
            return this.left == ((ByteByteSortedPair)other).leftByte() && this.right == ((ByteByteSortedPair)other).rightByte();
        }
        return other instanceof SortedPair && Objects.equals(this.left, ((SortedPair)other).left()) && Objects.equals(this.right, ((SortedPair)other).right());
    }
    
    @Override
    public String toString() {
        return "{" + this.leftByte() + "," + this.rightByte() + "}";
    }
}
