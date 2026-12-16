// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class CharObjectImmutablePair<V> implements CharObjectPair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final char left;
    protected final V right;
    
    public CharObjectImmutablePair(final char left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> CharObjectImmutablePair<V> of(final char left, final V right) {
        return new CharObjectImmutablePair<V>(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharObjectPair) {
            return this.left == ((CharObjectPair)other).leftChar() && Objects.equals(this.right, ((CharObjectPair)other).right());
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + ((this.right == null) ? 0 : this.right.hashCode());
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.right() + ">";
    }
}
