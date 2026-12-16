// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ShortBooleanImmutablePair implements ShortBooleanPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final short left;
    protected final boolean right;
    
    public ShortBooleanImmutablePair(final short left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static ShortBooleanImmutablePair of(final short left, final boolean right) {
        return new ShortBooleanImmutablePair(left, right);
    }
    
    @Override
    public short leftShort() {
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
        if (other instanceof ShortBooleanPair) {
            return this.left == ((ShortBooleanPair)other).leftShort() && this.right == ((ShortBooleanPair)other).rightBoolean();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + (this.right ? 1231 : 1237);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftShort() + "," + this.rightBoolean() + ">";
    }
}
