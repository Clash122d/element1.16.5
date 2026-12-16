// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class LongBooleanMutablePair implements LongBooleanPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected long left;
    protected boolean right;
    
    public LongBooleanMutablePair(final long left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static LongBooleanMutablePair of(final long left, final boolean right) {
        return new LongBooleanMutablePair(left, right);
    }
    
    @Override
    public long leftLong() {
        return this.left;
    }
    
    @Override
    public LongBooleanMutablePair left(final long l) {
        this.left = l;
        return this;
    }
    
    @Override
    public boolean rightBoolean() {
        return this.right;
    }
    
    @Override
    public LongBooleanMutablePair right(final boolean r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof LongBooleanPair) {
            return this.left == ((LongBooleanPair)other).leftLong() && this.right == ((LongBooleanPair)other).rightBoolean();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return HashCommon.long2int(this.left) * 19 + (this.right ? 1231 : 1237);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftLong() + "," + this.rightBoolean() + ">";
    }
}
