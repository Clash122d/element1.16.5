// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceByteMutablePair<K> implements ReferenceBytePair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected K left;
    protected byte right;
    
    public ReferenceByteMutablePair(final K left, final byte right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ReferenceByteMutablePair<K> of(final K left, final byte right) {
        return new ReferenceByteMutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public ReferenceByteMutablePair<K> left(final K l) {
        this.left = l;
        return this;
    }
    
    @Override
    public byte rightByte() {
        return this.right;
    }
    
    @Override
    public ReferenceByteMutablePair<K> right(final byte r) {
        this.right = r;
        return this;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ReferenceBytePair) {
            return this.left == ((ReferenceBytePair)other).left() && this.right == ((ReferenceBytePair)other).rightByte();
        }
        return other instanceof Pair && this.left == ((Pair)other).left() && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + this.right;
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightByte() + ">";
    }
}
