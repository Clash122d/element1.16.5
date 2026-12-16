// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongLongMutablePair implements LongLongPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected long left;
    protected long right;
    
    public LongLongMutablePair(final long left, final long right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongLongMutablePair of(final long left, final long right) {
        return new LongLongMutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public LongLongMutablePair left(final long l) {
        this.left = l;
        return this;
    }
    
    @Override
    public long rightLong() {
        return this.right;
    }
    
    @Override
    public LongLongMutablePair right(final long r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof LongLongPair) {
            return this.left == ((LongLongPair)other).leftLong() && this.right == ((LongLongPair)other).rightLong();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + HashCommon.long2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.rightLong() + ">";
    }
}
