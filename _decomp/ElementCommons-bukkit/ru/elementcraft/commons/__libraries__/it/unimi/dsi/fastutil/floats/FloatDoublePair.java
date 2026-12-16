// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface FloatDoublePair extends Pair<Float, Double>
{
    float leftFloat();
    
    @Deprecated
    default Float left() {
        return this.leftFloat();
    }
    
    default FloatDoublePair left(final float l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatDoublePair left(final Float l) {
        return this.left((float)l);
    }
    
    default float firstFloat() {
        return this.leftFloat();
    }
    
    @Deprecated
    default Float first() {
        return this.firstFloat();
    }
    
    default FloatDoublePair first(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatDoublePair first(final Float l) {
        return this.first((float)l);
    }
    
    default float keyFloat() {
        return this.firstFloat();
    }
    
    @Deprecated
    default Float key() {
        return this.keyFloat();
    }
    
    default FloatDoublePair key(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatDoublePair key(final Float l) {
        return this.key((float)l);
    }
    
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default FloatDoublePair right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatDoublePair right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default FloatDoublePair second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatDoublePair second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default FloatDoublePair value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatDoublePair value(final Double l) {
        return this.value((double)l);
    }
    
    default FloatDoublePair of(final float left, final double right) {
        return new FloatDoubleImmutablePair(left, right);
    }
    
    default Comparator<FloatDoublePair> lexComparator() {
        return (x, y) -> {
            final int t = Float.compare(x.leftFloat(), y.leftFloat());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
