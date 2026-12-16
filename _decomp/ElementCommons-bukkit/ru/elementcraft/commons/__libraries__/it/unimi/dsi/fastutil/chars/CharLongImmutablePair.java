// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.HashCommon;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharLongImmutablePair implements CharLongPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final char left;
    protected final long right;
    
    public CharLongImmutablePair(final char left, final long right) {
        this.left = left;
        this.right = right;
    }
    
    public static CharLongImmutablePair of(final char left, final long right) {
        return new CharLongImmutablePair(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public long rightLong() {
        return this.right;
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
