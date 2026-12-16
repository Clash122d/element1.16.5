// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class IntCharMutablePair implements IntCharPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected int left;
    protected char right;
    
    public IntCharMutablePair(final int left, final char right) {
        this.left = left;
        this.right = right;
    }
    
    public static IntCharMutablePair of(final int left, final char right) {
        return new IntCharMutablePair(left, right);
    }
    
    @Override
    public int leftInt() {
        return this.left;
    }
    
    @Override
    public IntCharMutablePair left(final int l) {
        this.left = l;
        return this;
    }
    
    @Override
    public char rightChar() {
        return this.right;
    }
    
    @Override
    public IntCharMutablePair right(final char r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof IntCharPair) {
            return this.left == ((IntCharPair)other).leftInt() && this.right == ((IntCharPair)other).rightChar();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftInt() + "," + this.rightChar() + ">";
    }
}
