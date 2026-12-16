// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharBooleanMutablePair implements CharBooleanPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected char left;
    protected boolean right;
    
    public CharBooleanMutablePair(final char left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharBooleanMutablePair of(final char left, final boolean right) {
        return new CharBooleanMutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public CharBooleanMutablePair left(final char l) {
        this.left = l;
        return this;
    }
    
    @Override
    public boolean rightBoolean() {
        return this.right;
    }
    
    @Override
    public CharBooleanMutablePair right(final boolean r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharBooleanPair) {
            return this.left == ((CharBooleanPair)other).leftChar() && this.right == ((CharBooleanPair)other).rightBoolean();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + (this.right ? 1231 : 1237);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.rightBoolean() + ">";
    }
}
