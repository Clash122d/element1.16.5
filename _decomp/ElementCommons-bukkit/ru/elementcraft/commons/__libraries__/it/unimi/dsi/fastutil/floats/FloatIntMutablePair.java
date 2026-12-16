// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class FloatIntMutablePair implements FloatIntPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected float left;
    protected int right;
    
    public FloatIntMutablePair(final float left, final int right) {
        this.left = left;
        this.right = right;
    }
    
    public static FloatIntMutablePair of(final float left, final int right) {
        return new FloatIntMutablePair(left, right);
    }
    
    @Override
    public float leftFloat() {
        return this.left;
    }
    
    @Override
    public FloatIntMutablePair left(final float l) {
        this.left = l;
        return this;
    }
    
    @Override
    public int rightInt() {
        return this.right;
    }
    
    @Override
    public FloatIntMutablePair right(final int r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof FloatIntPair) {
            return this.left == ((FloatIntPair)other).leftFloat() && this.right == ((FloatIntPair)other).rightInt();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.float2int(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftFloat() + "," + this.rightInt() + ">";
    }
}
