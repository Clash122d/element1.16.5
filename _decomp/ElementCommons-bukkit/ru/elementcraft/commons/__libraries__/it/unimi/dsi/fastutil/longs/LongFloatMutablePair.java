// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongFloatMutablePair implements LongFloatPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected long left;
    protected float right;
    
    public LongFloatMutablePair(final long left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongFloatMutablePair of(final long left, final float right) {
        return new LongFloatMutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public LongFloatMutablePair left(final long l) {
        this.left = l;
        return this;
    }
    
    @Override
    public float rightFloat() {
        return this.right;
    }
    
    @Override
    public LongFloatMutablePair right(final float r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof LongFloatPair) {
            return this.left == ((LongFloatPair)other).leftLong() && this.right == ((LongFloatPair)other).rightFloat();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.rightFloat() + ">";
    }
}
