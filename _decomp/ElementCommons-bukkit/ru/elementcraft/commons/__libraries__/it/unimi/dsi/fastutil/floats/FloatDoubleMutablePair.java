// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class FloatDoubleMutablePair implements FloatDoublePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected float left;
    protected double right;
    
    public FloatDoubleMutablePair(final float left, final double right) {
        this.left = left;
        this.right = right;
    }
    
    public static FloatDoubleMutablePair of(final float left, final double right) {
        return new FloatDoubleMutablePair(left, right);
    }
    
    @Override
    public float leftFloat() {
        return this.left;
    }
    
    @Override
    public FloatDoubleMutablePair left(final float l) {
        this.left = l;
        return this;
    }
    
    @Override
    public double rightDouble() {
        return this.right;
    }
    
    @Override
    public FloatDoubleMutablePair right(final double r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof FloatDoublePair) {
            return this.left == ((FloatDoublePair)other).leftFloat() && this.right == ((FloatDoublePair)other).rightDouble();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.float2int(this.left) * 19 + HashCommon.double2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftFloat() + "," + this.rightDouble() + ">";
    }
}
