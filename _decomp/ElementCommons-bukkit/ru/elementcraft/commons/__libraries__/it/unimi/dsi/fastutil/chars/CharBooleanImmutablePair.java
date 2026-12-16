// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharBooleanImmutablePair implements CharBooleanPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final char left;
    protected final boolean right;
    
    public CharBooleanImmutablePair(final char left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharBooleanImmutablePair of(final char left, final boolean right) {
        return new CharBooleanImmutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public boolean rightBoolean() {
        return this.right;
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
