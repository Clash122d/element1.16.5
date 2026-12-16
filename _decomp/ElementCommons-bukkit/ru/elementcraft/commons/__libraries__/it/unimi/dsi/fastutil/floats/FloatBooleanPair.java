// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface FloatBooleanPair extends Pair<Float, Boolean>
{
    float leftFloat();
    
    @Deprecated
    default Float left() {
        return this.leftFloat();
    }
    
    default FloatBooleanPair left(final float l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatBooleanPair left(final Float l) {
        return this.left((float)l);
    }
    
    default float firstFloat() {
        return this.leftFloat();
    }
    
    @Deprecated
    default Float first() {
        return this.firstFloat();
    }
    
    default FloatBooleanPair first(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatBooleanPair first(final Float l) {
        return this.first((float)l);
    }
    
    default float keyFloat() {
        return this.firstFloat();
    }
    
    @Deprecated
    default Float key() {
        return this.keyFloat();
    }
    
    default FloatBooleanPair key(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatBooleanPair key(final Float l) {
        return this.key((float)l);
    }
    
    boolean rightBoolean();
    
    @Deprecated
    default Boolean right() {
        return this.rightBoolean();
    }
    
    default FloatBooleanPair right(final boolean r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatBooleanPair right(final Boolean l) {
        return this.right((boolean)l);
    }
    
    default boolean secondBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean second() {
        return this.secondBoolean();
    }
    
    default FloatBooleanPair second(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatBooleanPair second(final Boolean l) {
        return this.second((boolean)l);
    }
    
    default boolean valueBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean value() {
        return this.valueBoolean();
    }
    
    default FloatBooleanPair value(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatBooleanPair value(final Boolean l) {
        return this.value((boolean)l);
    }
    
    default FloatBooleanPair of(final float left, final boolean right) {
        return new FloatBooleanImmutablePair(left, right);
    }
    
    default Comparator<FloatBooleanPair> lexComparator() {
        return (x, y) -> {
            final int t = Float.compare(x.leftFloat(), y.leftFloat());
            if (t != 0) {
                return t;
            }
            else {
                return Boolean.compare(x.rightBoolean(), y.rightBoolean());
            }
        };
    }
}
