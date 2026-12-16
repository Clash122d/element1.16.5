// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharLongMutablePair implements CharLongPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected char left;
    protected long right;
    
    public CharLongMutablePair(final char left, final long right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharLongMutablePair of(final char left, final long right) {
        return new CharLongMutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public CharLongMutablePair left(final char l) {
        this.left = l;
        return this;
    }
    
    @Override
    public long rightLong() {
        return this.right;
    }
    
    @Override
    public CharLongMutablePair right(final long r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharLongPair) {
            return this.left == ((CharLongPair)other).leftChar() && this.right == ((CharLongPair)other).rightLong();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + HashCommon.long2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.rightLong() + ">";
    }
}
