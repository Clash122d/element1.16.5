// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.io.Serializable;

public class ReferenceBooleanImmutablePair<K> implements ReferenceBooleanPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final K left;
    protected final boolean right;
    
    public ReferenceBooleanImmutablePair(final K left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ReferenceBooleanImmutablePair<K> of(final K left, final boolean right) {
        return new ReferenceBooleanImmutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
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
        if (other instanceof ReferenceBooleanPair) {
            return this.left == ((ReferenceBooleanPair)other).left() && this.right == ((ReferenceBooleanPair)other).rightBoolean();
        }
        return other instanceof Pair && this.left == ((Pair)other).left() && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.left) * 19 + (this.right ? 1231 : 1237);
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightBoolean() + ">";
    }
}
