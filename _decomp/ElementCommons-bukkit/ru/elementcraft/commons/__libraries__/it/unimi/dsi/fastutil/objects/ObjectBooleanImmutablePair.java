// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class ObjectBooleanImmutablePair<K> implements ObjectBooleanPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected final K left;
    protected final boolean right;
    
    public ObjectBooleanImmutablePair(final K left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ObjectBooleanImmutablePair<K> of(final K left, final boolean right) {
        return new ObjectBooleanImmutablePair<K>(left, right);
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
        if (other instanceof ObjectBooleanPair) {
            return Objects.equals(this.left, ((ObjectBooleanPair)other).left()) && this.right == ((ObjectBooleanPair)other).rightBoolean();
        }
        return other instanceof Pair && Objects.equals(this.left, ((Pair)other).left()) && Objects.equals(this.right, ((Pair)other).right());
    }
    
    @Override
    public int hashCode() {
        return ((this.left == null) ? 0 : this.left.hashCode()) * 19 + (this.right ? 1231 : 1237);
    }
    
    @Override
    public String toString() {
        return "<" + this.left() + "," + this.rightBoolean() + ">";
    }
}
