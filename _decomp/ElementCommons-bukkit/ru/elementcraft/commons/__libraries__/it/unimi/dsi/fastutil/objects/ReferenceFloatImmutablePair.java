// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceFloatImmutablePair<K> implements ReferenceFloatPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final K left;
    protected final float right;
    
    public ReferenceFloatImmutablePair(final K left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ReferenceFloatImmutablePair<K> of(final K left, final float right) {
        return new ReferenceFloatImmutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public float rightFloat() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ReferenceFloatPair) {
            return this.left == ((ReferenceFloatPair)other).left() && this.right == ((ReferenceFloatPair)other).rightFloat();
        }
        return other instanceof Pair && this.left == ((Pair)other).left() && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightFloat() + ">";
    }
}
