// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class IntShortImmutablePair implements IntShortPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final int left;
    protected final short right;
    
    public IntShortImmutablePair(final int left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static IntShortImmutablePair of(final int left, final short right) {
        return new IntShortImmutablePair(left, right);
    }
    
    @Override
    public int leftInt() {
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
        if (other instanceof IntShortPair) {
            return this.left == ((IntShortPair)other).leftInt() && this.right == ((IntShortPair)other).rightShort();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftInt() + "," + this.rightShort() + ">";
    }
}
