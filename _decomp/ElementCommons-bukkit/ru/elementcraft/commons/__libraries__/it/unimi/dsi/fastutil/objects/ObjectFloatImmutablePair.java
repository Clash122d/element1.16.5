// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class ObjectFloatImmutablePair<K> implements ObjectFloatPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final K left;
    protected final float right;
    
    public ObjectFloatImmutablePair(final K left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ObjectFloatImmutablePair<K> of(final K left, final float right) {
        return new ObjectFloatImmutablePair<K>(left, right);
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
        if (other instanceof ObjectFloatPair) {
            return Objects.equals(this.left, ((ObjectFloatPair)other).left()) && this.right == ((ObjectFloatPair)other).rightFloat();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return ((this.left == null) ? 0 : this.left.hashCode()) * 19 + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightFloat() + ">";
    }
}
