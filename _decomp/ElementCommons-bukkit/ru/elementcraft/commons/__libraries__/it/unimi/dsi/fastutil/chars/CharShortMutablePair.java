// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharShortMutablePair implements CharShortPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected char left;
    protected short right;
    
    public CharShortMutablePair(final char left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharShortMutablePair of(final char left, final short right) {
        return new CharShortMutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public CharShortMutablePair left(final char l) {
        this.left = l;
        return this;
    }
    
    @Override
    public short rightShort() {
        return this.right;
    }
    
    @Override
    public CharShortMutablePair right(final short r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharShortPair) {
            return this.left == ((CharShortPair)other).leftChar() && this.right == ((CharShortPair)other).rightShort();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.rightShort() + ">";
    }
}
