// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class CharObjectMutablePair<V> implements CharObjectPair<V>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected char left;
    protected V right;
    
    public CharObjectMutablePair(final char left, final V right) {
        this.left = left;
        this.right = right;
    }
    
    public static <V> CharObjectMutablePair<V> of(final char left, final V right) {
        return new CharObjectMutablePair<V>(left, right);
    }
    
    @Override
    public char leftChar() {
        return this.left;
    }
    
    @Override
    public CharObjectMutablePair<V> left(final char l) {
        this.left = l;
        return this;
    }
    
    @Override
    public V right() {
        return this.right;
    }
    
    @Override
    public CharObjectMutablePair<V> right(final V r) {
        this.right = r;
        return this;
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
