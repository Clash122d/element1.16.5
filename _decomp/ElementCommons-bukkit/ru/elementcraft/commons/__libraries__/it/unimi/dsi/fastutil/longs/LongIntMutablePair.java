// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongIntMutablePair implements LongIntPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected long left;
    protected int right;
    
    public LongIntMutablePair(final long left, final int right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongIntMutablePair of(final long left, final int right) {
        return new LongIntMutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public LongIntMutablePair left(final long l) {
        this.left = l;
        return this;
    }
    
    @Override
    public int rightInt() {
        return this.right;
    }
    
    @Override
    public LongIntMutablePair right(final int r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof LongIntPair) {
            return this.left == ((LongIntPair)other).leftLong() && this.right == ((LongIntPair)other).rightInt();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.rightInt() + ">";
    }
}
