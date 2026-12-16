// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ShortShortImmutablePair implements ShortShortPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final short left;
    protected final short right;
    
    public ShortShortImmutablePair(final short left, final short right) {
        this.left = left;
        this.right = right;
    }
    
    public static ShortShortImmutablePair of(final short left, final short right) {
        return new ShortShortImmutablePair(left, right);
    }
    
    @Override
    public short leftShort() {
        return this.left;
    }
    
    @Override
    public short rightShort() {
        return this.right;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ShortShortPair) {
            return this.left == ((ShortShortPair)other).leftShort() && this.right == ((ShortShortPair)other).rightShort();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.leftShort() + "," + this.rightShort() + ">";
    }
}
