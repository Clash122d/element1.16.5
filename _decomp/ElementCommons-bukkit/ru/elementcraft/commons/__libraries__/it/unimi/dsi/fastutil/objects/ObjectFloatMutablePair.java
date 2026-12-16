// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class ObjectFloatMutablePair<K> implements ObjectFloatPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected K left;
    protected float right;
    
    public ObjectFloatMutablePair(final K left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ObjectFloatMutablePair<K> of(final K left, final float right) {
        return new ObjectFloatMutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public ObjectFloatMutablePair<K> left(final K l) {
        this.left = l;
        return this;
    }
    
    @Override
    public float rightFloat() {
        return this.right;
    }
    
    @Override
    public ObjectFloatMutablePair<K> right(final float r) {
        this.right = r;
        return this;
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
