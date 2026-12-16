// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ObjectReferenceMutablePair<K, V> implements ObjectReferencePair<K, V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected K left;
    protected V right;
    
    public ObjectReferenceMutablePair(final K left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K, V> ObjectReferenceMutablePair<K, V> of(final K left, final V right) {
        return new ObjectReferenceMutablePair<K, V>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public ObjectReferenceMutablePair<K, V> left(final K l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public ObjectReferenceMutablePair<K, V> right(final V r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other != null && other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return ((this.left == null) ? 0 : this.left.hashCode()) * 19 + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.right() + ">";
    }
}
