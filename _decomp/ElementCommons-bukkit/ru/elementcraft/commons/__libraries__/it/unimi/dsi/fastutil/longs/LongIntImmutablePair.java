// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongIntImmutablePair implements LongIntPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final long left;
    protected final int right;
    
    public LongIntImmutablePair(final long left, final int right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongIntImmutablePair of(final long left, final int right) {
        return new LongIntImmutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public int rightInt() {
        return this.right;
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
