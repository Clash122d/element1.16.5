// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class IntByteImmutablePair implements IntBytePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final int left;
    protected final byte right;
    
    public IntByteImmutablePair(final int left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static IntByteImmutablePair of(final int left, final byte right) {
        return new IntByteImmutablePair(left, right);
    }
    
    @Override
    public int leftInt() {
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
        if (other instanceof IntBytePair) {
            return this.left == ((IntBytePair)other).leftInt() && this.right == ((IntBytePair)other).rightByte();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftInt() + "," + this.rightByte() + ">";
    }
}
