// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceCharImmutablePair<K> implements ReferenceCharPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final K left;
    protected final char right;
    
    public ReferenceCharImmutablePair(final K left, final char right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ReferenceCharImmutablePair<K> of(final K left, final char right) {
        return new ReferenceCharImmutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public char rightChar() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ReferenceCharPair) {
            return this.left == ((ReferenceCharPair)other).left() && this.right == ((ReferenceCharPair)other).rightChar();
        }
        return other instanceof Pair && this.left == ((Pair)other).left() && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightChar() + ">";
    }
}
