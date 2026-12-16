// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface FloatFloatPair extends Pair<Float, Float>
{
    float leftFloat();
    
    @Deprecated
    default Float left() {
        return this.leftFloat();
    }
    
    default FloatFloatPair left(final float l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatFloatPair left(final Float l) {
        return this.left((float)l);
    }
    
    default float firstFloat() {
        return this.leftFloat();
    }
    
    @Deprecated
    default Float first() {
        return this.firstFloat();
    }
    
    default FloatFloatPair first(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatFloatPair first(final Float l) {
        return this.first((float)l);
    }
    
    default float keyFloat() {
        return this.firstFloat();
    }
    
    @Deprecated
    default Float key() {
        return this.keyFloat();
    }
    
    default FloatFloatPair key(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatFloatPair key(final Float l) {
        return this.key((float)l);
    }
    
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default FloatFloatPair right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatFloatPair right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default FloatFloatPair second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatFloatPair second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default FloatFloatPair value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatFloatPair value(final Float l) {
        return this.value((float)l);
    }
    
    default FloatFloatPair of(final float left, final float right) {
        return new FloatFloatImmutablePair(left, right);
    }
    
    default Comparator<FloatFloatPair> lexComparator() {
        return (x, y) -> {
            final int t = Float.compare(x.leftFloat(), y.leftFloat());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
