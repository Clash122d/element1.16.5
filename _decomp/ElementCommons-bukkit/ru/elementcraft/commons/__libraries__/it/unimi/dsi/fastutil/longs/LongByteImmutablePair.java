// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongByteImmutablePair implements LongBytePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final long left;
    protected final byte right;
    
    public LongByteImmutablePair(final long left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongByteImmutablePair of(final long left, final byte right) {
        return new LongByteImmutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public byte rightByte() {
        return this.right;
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
