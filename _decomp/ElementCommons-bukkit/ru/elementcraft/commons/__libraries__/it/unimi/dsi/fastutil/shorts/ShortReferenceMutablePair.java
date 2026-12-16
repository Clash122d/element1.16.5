// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ShortReferenceMutablePair<V> implements ShortReferencePair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected short left;
    protected V right;
    
    public ShortReferenceMutablePair(final short left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> ShortReferenceMutablePair<V> of(final short left, final V right) {
        return new ShortReferenceMutablePair<V>(left, right);
    }
    
    @Override
    public short leftShort() {
        return this.left;
    }
    
    @Override
    public ShortReferenceMutablePair<V> left(final short l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public ShortReferenceMutablePair<V> right(final V r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ShortReferencePair) {
            return this.left == ((ShortReferencePair)other).leftShort() && this.right == ((ShortReferencePair)other).right();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.leftShort() + "," + this.right() + ">";
    }
}
