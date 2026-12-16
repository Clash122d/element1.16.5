// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class IntReferenceMutablePair<V> implements IntReferencePair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected int left;
    protected V right;
    
    public IntReferenceMutablePair(final int left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> IntReferenceMutablePair<V> of(final int left, final V right) {
        return new IntReferenceMutablePair<V>(left, right);
    }
    
    @Override
    public int leftInt() {
        return this.left;
    }
    
    @Override
    public IntReferenceMutablePair<V> left(final int l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public IntReferenceMutablePair<V> right(final V r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof IntReferencePair) {
            return this.left == ((IntReferencePair)other).leftInt() && this.right == ((IntReferencePair)other).right();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.leftInt() + "," + this.right() + ">";
    }
}
