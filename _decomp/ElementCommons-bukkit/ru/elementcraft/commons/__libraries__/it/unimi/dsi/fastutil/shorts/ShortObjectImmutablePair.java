// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class ShortObjectImmutablePair<V> implements ShortObjectPair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final short left;
    protected final V right;
    
    public ShortObjectImmutablePair(final short left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> ShortObjectImmutablePair<V> of(final short left, final V right) {
        return new ShortObjectImmutablePair<V>(left, right);
    }
    
    @Override
    public short leftShort() {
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
        if (other instanceof ShortObjectPair) {
            return this.left == ((ShortObjectPair)other).leftShort() && Objects.equals(this.right, ((ShortObjectPair)other).right());
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + ((this.right == null) ? 0 : this.right.hashCode());
    }
    
    @Override
    public String toString() {
        return "<" + this.leftShort() + "," + this.right() + ">";
    }
}
