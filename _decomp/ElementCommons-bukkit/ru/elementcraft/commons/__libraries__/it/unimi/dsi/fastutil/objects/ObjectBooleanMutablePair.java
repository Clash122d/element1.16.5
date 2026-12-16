// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;
import java.util.Objects;
import java.io.Serializable;

public class ObjectBooleanMutablePair<K> implements ObjectBooleanPair<K>, Serializable
{
    private static final long serialVersionUID = 0L;
    protected K left;
    protected boolean right;
    
    public ObjectBooleanMutablePair(final K left, final boolean right) {
        this.left = left;
        this.right = right;
    }
    
    public static <K> ObjectBooleanMutablePair<K> of(final K left, final boolean right) {
        return new ObjectBooleanMutablePair<K>(left, right);
    }
    
    @Override
    public K left() {
        return this.left;
    }
    
    @Override
    public ObjectBooleanMutablePair<K> left(final K l) {
        this.left = l;
        return this;
    }
    
    @Override
    public boolean rightBoolean() {
        return this.right;
    }
    
    @Override
    public ObjectBooleanMutablePair<K> right(final boolean r) {
        this.right = r;
        return this;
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
