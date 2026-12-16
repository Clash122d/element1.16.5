// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class ByteObjectImmutablePair<V> implements ByteObjectPair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final byte left;
    protected final V right;
    
    public ByteObjectImmutablePair(final byte left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> ByteObjectImmutablePair<V> of(final byte left, final V right) {
        return new ByteObjectImmutablePair<V>(left, right);
    }
    
    @Override
    public byte leftByte() {
        return this.left;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ByteObjectPair) {
            return this.left == ((ByteObjectPair)other).leftByte() && Objects.equals(this.right, ((ByteObjectPair)other).right());
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + ((this.right == null) ? 0 : this.right.hashCode());
    }
    
    @Override
    public String toString() {
        return "<" + this.leftByte() + "," + this.right() + ">";
    }
}
