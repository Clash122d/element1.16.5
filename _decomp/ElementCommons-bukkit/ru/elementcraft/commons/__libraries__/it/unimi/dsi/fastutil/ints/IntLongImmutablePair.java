// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class IntLongImmutablePair implements IntLongPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final int left;
    protected final long right;
    
    public IntLongImmutablePair(final int left, final long right) {
        this.left = left;
        this.right = right;
    }
    
    public static IntLongImmutablePair of(final int left, final long right) {
        return new IntLongImmutablePair(left, right);
    }
    
    @Override
    public int leftInt() {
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
        if (other instanceof IntLongPair) {
            return this.left == ((IntLongPair)other).leftInt() && this.right == ((IntLongPair)other).rightLong();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + HashCommon.long2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftInt() + "," + this.rightLong() + ">";
    }
}
