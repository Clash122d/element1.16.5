// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharFloatImmutablePair implements CharFloatPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final char left;
    protected final float right;
    
    public CharFloatImmutablePair(final char left, final float right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharFloatImmutablePair of(final char left, final float right) {
        return new CharFloatImmutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public float rightFloat() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharFloatPair) {
            return this.left == ((CharFloatPair)other).leftChar() && this.right == ((CharFloatPair)other).rightFloat();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + HashCommon.float2int(this.right);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.rightFloat() + ">";
    }
}
