// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceDoubleImmutablePair<K> implements ReferenceDoublePair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final K left;
    protected final double right;
    
    public ReferenceDoubleImmutablePair(final K left, final double right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ReferenceDoubleImmutablePair<K> of(final K left, final double right) {
        return new ReferenceDoubleImmutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public double rightDouble() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ReferenceDoublePair) {
            return this.left == ((ReferenceDoublePair)other).left() && this.right == ((ReferenceDoublePair)other).rightDouble();
        }
        return other instanceof Pair && this.left == ((Pair)other).left() && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + HashCommon.double2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightDouble() + ">";
    }
}
