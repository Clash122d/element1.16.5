// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class IntBooleanMutablePair implements IntBooleanPair, Serializable
{
    private static final long serialVersionUID = 0L;
    protected int left;
    protected boolean right;
    
    public IntBooleanMutablePair(final int left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static IntBooleanMutablePair of(final int left, final boolean right) {
        return new IntBooleanMutablePair(left, right);
    }
    
    @Override
    public int leftInt() {
        return this.left;
    }
    
    @Override
    public IntBooleanMutablePair left(final int l) {
        this.left = l;
        return this;
    }
    
    @Override
    public boolean rightBoolean() {
        return this.right;
    }
    
    @Override
    public IntBooleanMutablePair right(final boolean r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof IntBooleanPair) {
            return this.left == ((IntBooleanPair)other).leftInt() && this.right == ((IntBooleanPair)other).rightBoolean();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return this.left * 19 + (this.right ? 1231 : 1237);
    }
    
    @Override
    public String toString() {
        return "<" + this.leftInt() + "," + this.rightBoolean() + ">";
    }
}
