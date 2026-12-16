// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class DoubleReferenceImmutablePair<V> implements DoubleReferencePair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final double left;
    protected final V right;
    
    public DoubleReferenceImmutablePair(final double left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> DoubleReferenceImmutablePair<V> of(final double left, final V right) {
        return new DoubleReferenceImmutablePair<V>(left, right);
    }
    
    @Override
    public double leftDouble() {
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
        if (other instanceof DoubleReferencePair) {
            return this.left == ((DoubleReferencePair)other).leftDouble() && this.right == ((DoubleReferencePair)other).right();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return HashCommon.double2int(this.left) * 19 + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.leftDouble() + "," + this.right() + ">";
    }
}
