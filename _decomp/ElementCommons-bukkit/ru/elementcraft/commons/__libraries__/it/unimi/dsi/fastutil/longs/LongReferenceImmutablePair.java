// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongReferenceImmutablePair<V> implements LongReferencePair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final long left;
    protected final V right;
    
    public LongReferenceImmutablePair(final long left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> LongReferenceImmutablePair<V> of(final long left, final V right) {
        return new LongReferenceImmutablePair<V>(left, right);
    }
    
    @Override
    public long leftLong() {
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
        if (other instanceof LongReferencePair) {
            return this.left == ((LongReferencePair)other).leftLong() && this.right == ((LongReferencePair)other).right();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.right() + ">";
    }
}
