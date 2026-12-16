// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongDoubleMutablePair implements LongDoublePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected long left;
    protected double right;
    
    public LongDoubleMutablePair(final long left, final double right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongDoubleMutablePair of(final long left, final double right) {
        return new LongDoubleMutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public LongDoubleMutablePair left(final long l) {
        this.left = l;
        return this;
    }
    
    @Override
    public double rightDouble() {
        return this.right;
    }
    
    @Override
    public LongDoubleMutablePair right(final double r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof LongDoublePair) {
            return this.left == ((LongDoublePair)other).leftLong() && this.right == ((LongDoublePair)other).rightDouble();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + HashCommon.double2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.rightDouble() + ">";
    }
}
