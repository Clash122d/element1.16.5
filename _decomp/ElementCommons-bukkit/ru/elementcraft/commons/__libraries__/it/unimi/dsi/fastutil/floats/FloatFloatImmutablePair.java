// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class FloatFloatImmutablePair implements FloatFloatPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final float left;
    protected final float right;
    
    public FloatFloatImmutablePair(final float left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static FloatFloatImmutablePair of(final float left, final float right) {
        return new FloatFloatImmutablePair(left, right);
    }
    
    @Override
    public float leftFloat() {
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
        if (other instanceof FloatFloatPair) {
            return this.left == ((FloatFloatPair)other).leftFloat() && this.right == ((FloatFloatPair)other).rightFloat();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.float2int(this.left) * 19 + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftFloat() + "," + this.rightFloat() + ">";
    }
}
