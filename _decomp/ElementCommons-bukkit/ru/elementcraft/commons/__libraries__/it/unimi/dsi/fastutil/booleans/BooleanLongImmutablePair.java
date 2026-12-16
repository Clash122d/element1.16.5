// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class BooleanLongImmutablePair implements BooleanLongPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final boolean left;
    protected final long right;
    
    public BooleanLongImmutablePair(final boolean left, final long right) {
        this.left = left;
        this.right = right;
    }
    
    public static BooleanLongImmutablePair of(final boolean left, final long right) {
        return new BooleanLongImmutablePair(left, right);
    }
    
    @Override
    public boolean leftBoolean() {
        return this.left;
    }
    
    @Override
    public long rightLong() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof BooleanLongPair) {
            return this.left == ((BooleanLongPair)other).leftBoolean() && this.right == ((BooleanLongPair)other).rightLong();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return (this.left ? 1231 : 1237) * 19 + HashCommon.long2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftBoolean() + "," + this.rightLong() + ">";
    }
}
