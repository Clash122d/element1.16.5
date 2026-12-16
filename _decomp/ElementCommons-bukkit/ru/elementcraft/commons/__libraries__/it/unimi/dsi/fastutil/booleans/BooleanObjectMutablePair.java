// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class BooleanObjectMutablePair<V> implements BooleanObjectPair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected boolean left;
    protected V right;
    
    public BooleanObjectMutablePair(final boolean left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> BooleanObjectMutablePair<V> of(final boolean left, final V right) {
        return new BooleanObjectMutablePair<V>(left, right);
    }
    
    @Override
    public boolean leftBoolean() {
        return this.left;
    }
    
    @Override
    public BooleanObjectMutablePair<V> left(final boolean l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public BooleanObjectMutablePair<V> right(final V r) {
        this.right = r;
        return this;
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
