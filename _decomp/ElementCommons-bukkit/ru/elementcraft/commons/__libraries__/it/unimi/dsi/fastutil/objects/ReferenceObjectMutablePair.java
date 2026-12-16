// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceObjectMutablePair<K, V> implements ReferenceObjectPair<K, V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected K left;
    protected V right;
    
    public ReferenceObjectMutablePair(final K left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K, V> ReferenceObjectMutablePair<K, V> of(final K left, final V right) {
        return new ReferenceObjectMutablePair<K, V>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public ReferenceObjectMutablePair<K, V> left(final K l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public ReferenceObjectMutablePair<K, V> right(final V r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other != null && other instanceof Pair && this.left == ((Pair)other).left() && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + ((this.right == null) ? 0 : this.right.hashCode());
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.right() + ">";
    }
}
