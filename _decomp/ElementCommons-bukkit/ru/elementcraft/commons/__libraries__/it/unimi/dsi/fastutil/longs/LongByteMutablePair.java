// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongByteMutablePair implements LongBytePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected long left;
    protected byte right;
    
    public LongByteMutablePair(final long left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongByteMutablePair of(final long left, final byte right) {
        return new LongByteMutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public LongByteMutablePair left(final long l) {
        this.left = l;
        return this;
    }
    
    @Override
    public byte rightByte() {
        return this.right;
    }
    
    @Override
    public LongByteMutablePair right(final byte r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof LongBytePair) {
            return this.left == ((LongBytePair)other).leftLong() && this.right == ((LongBytePair)other).rightByte();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.rightByte() + ">";
    }
}
