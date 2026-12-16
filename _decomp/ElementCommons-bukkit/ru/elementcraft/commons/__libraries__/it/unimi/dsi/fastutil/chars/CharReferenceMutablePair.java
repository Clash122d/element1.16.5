// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class CharReferenceMutablePair<V> implements CharReferencePair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected char left;
    protected V right;
    
    public CharReferenceMutablePair(final char left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> CharReferenceMutablePair<V> of(final char left, final V right) {
        return new CharReferenceMutablePair<V>(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public CharReferenceMutablePair<V> left(final char l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public CharReferenceMutablePair<V> right(final V r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof CharReferencePair) {
            return this.left == ((CharReferencePair)other).leftChar() && this.right == ((CharReferencePair)other).right();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && this.right == ((Pair)other).right();
    }
    
    @Override
    public int hashCode() {
        return this.left * '\u0013' + ((this.right == null) ? 0 : System.identityHashCode(this.right));
    }
    
    @Override
    public String toString() {
        return "<" + this.leftChar() + "," + this.right() + ">";
    }
}
