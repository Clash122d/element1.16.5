// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharByteMutablePair implements CharBytePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected char left;
    protected byte right;
    
    public CharByteMutablePair(final char left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharByteMutablePair of(final char left, final byte right) {
        return new CharByteMutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public CharByteMutablePair left(final char l) {
        this.left = l;
        return this;
    }
    
    @Override
    public byte rightByte() {
        return this.right;
    }
    
    @Override
    public CharByteMutablePair right(final byte r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharBytePair) {
            return this.left == ((CharBytePair)other).leftChar() && this.right == ((CharBytePair)other).rightByte();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.rightByte() + ">";
    }
}
