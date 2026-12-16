// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharDoubleMutablePair implements CharDoublePair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected char left;
    protected double right;
    
    public CharDoubleMutablePair(final char left, final double right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharDoubleMutablePair of(final char left, final double right) {
        return new CharDoubleMutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public CharDoubleMutablePair left(final char l) {
        this.left = l;
        return this;
    }
    
    @Override
    public double rightDouble() {
        return this.right;
    }
    
    @Override
    public CharDoubleMutablePair right(final double r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharDoublePair) {
            return this.left == ((CharDoublePair)other).leftChar() && this.right == ((CharDoublePair)other).rightDouble();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + HashCommon.double2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.rightDouble() + ">";
    }
}
