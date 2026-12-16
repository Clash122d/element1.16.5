// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ByteReferenceMutablePair<V> implements ByteReferencePair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected byte left;
    protected V right;
    
    public ByteReferenceMutablePair(final byte left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> ByteReferenceMutablePair<V> of(final byte left, final V right) {
        return new ByteReferenceMutablePair<V>(left, right);
    }
    
    @Override
    public byte leftByte() {
        return this.left;
    }
    
    @Override
    public ByteReferenceMutablePair<V> left(final byte l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public ByteReferenceMutablePair<V> right(final V r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ByteReferencePair) {
            return this.left == ((ByteReferencePair)other).leftByte() && this.right == ((ByteReferencePair)other).right();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.leftByte() + "," + this.right() + ">";
    }
}
