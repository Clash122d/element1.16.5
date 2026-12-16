// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class BooleanObjectImmutablePair<V> implements BooleanObjectPair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final boolean left;
    protected final V right;
    
    public BooleanObjectImmutablePair(final boolean left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> BooleanObjectImmutablePair<V> of(final boolean left, final V right) {
        return new BooleanObjectImmutablePair<V>(left, right);
    }
    
    @Override
    public boolean leftBoolean() {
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
        if (other instanceof BooleanObjectPair) {
            return this.left == ((BooleanObjectPair)other).leftBoolean() && Objects.equals(this.right, ((BooleanObjectPair)other).right());
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return (this.left ? 1231 : 1237) * 19 + ((this.right == null) ? 0 : this.right.hashCode());
    }
    
    @Override
    public String toString() {
        return "<" + this.leftBoolean() + "," + this.right() + ">";
    }
}
