// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceShortMutablePair<K> implements ReferenceShortPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected K left;
    protected short right;
    
    public ReferenceShortMutablePair(final K left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ReferenceShortMutablePair<K> of(final K left, final short right) {
        return new ReferenceShortMutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public ReferenceShortMutablePair<K> left(final K l) {
        this.left = l;
        return this;
    }
    
    @Override
    public short rightShort() {
        return this.right;
    }
    
    @Override
    public ReferenceShortMutablePair<K> right(final short r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ReferenceShortPair) {
            return this.left == ((ReferenceShortPair)other).left() && this.right == ((ReferenceShortPair)other).rightShort();
        }
        return other instanceof Pair && this.left == ((Pair)other).left() && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightShort() + ">";
    }
}
