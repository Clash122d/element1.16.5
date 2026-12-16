// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongShortImmutablePair implements LongShortPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final long left;
    protected final short right;
    
    public LongShortImmutablePair(final long left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongShortImmutablePair of(final long left, final short right) {
        return new LongShortImmutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public short rightShort() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof LongShortPair) {
            return this.left == ((LongShortPair)other).leftLong() && this.right == ((LongShortPair)other).rightShort();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.rightShort() + ">";
    }
}
