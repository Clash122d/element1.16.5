// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class FloatObjectMutablePair<V> implements FloatObjectPair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected float left;
    protected V right;
    
    public FloatObjectMutablePair(final float left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> FloatObjectMutablePair<V> of(final float left, final V right) {
        return new FloatObjectMutablePair<V>(left, right);
    }
    
    @Override
    public float leftFloat() {
        return this.left;
    }
    
    @Override
    public FloatObjectMutablePair<V> left(final float l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public FloatObjectMutablePair<V> right(final V r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof FloatObjectPair) {
            return this.left == ((FloatObjectPair)other).leftFloat() && Objects.equals(this.right, ((FloatObjectPair)other).right());
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.float2int(this.left) * 19 + ((this.right == null) ? 0 : this.right.hashCode());
    }
    
    @Override
    public String toString() {
        return "<" + this.leftFloat() + "," + this.right() + ">";
    }
}
