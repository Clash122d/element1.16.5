// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class IntReferenceImmutablePair<V> implements IntReferencePair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final int left;
    protected final V right;
    
    public IntReferenceImmutablePair(final int left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> IntReferenceImmutablePair<V> of(final int left, final V right) {
        return new IntReferenceImmutablePair<V>(left, right);
    }
    
    @Override
    public int leftInt() {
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
