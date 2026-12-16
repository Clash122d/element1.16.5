// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceReferenceImmutablePair<K, V> implements ReferenceReferencePair<K, V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final K left;
    protected final V right;
    
    public ReferenceReferenceImmutablePair(final K left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K, V> ReferenceReferenceImmutablePair<K, V> of(final K left, final V right) {
        return new ReferenceReferenceImmutablePair<K, V>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other != null && other instanceof Pair && this.left == ((Pair)other).left() && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.right() + ">";
    }
}
