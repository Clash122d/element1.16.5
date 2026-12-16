// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface DoubleFloatPair extends Pair<Double, Float>
{
    double leftDouble();
    
    @Deprecated
    default Double left() {
        return this.leftDouble();
    }
    
    default DoubleFloatPair left(final double l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleFloatPair left(final Double l) {
        return this.left((double)l);
    }
    
    default double firstDouble() {
        return this.leftDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    default DoubleFloatPair first(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleFloatPair first(final Double l) {
        return this.first((double)l);
    }
    
    default double keyDouble() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double key() {
        return this.keyDouble();
    }
    
    default DoubleFloatPair key(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleFloatPair key(final Double l) {
        return this.key((double)l);
    }
    
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default DoubleFloatPair right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleFloatPair right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default DoubleFloatPair second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleFloatPair second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default DoubleFloatPair value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleFloatPair value(final Float l) {
        return this.value((float)l);
    }
    
    default DoubleFloatPair of(final double left, final float right) {
        return new DoubleFloatImmutablePair(left, right);
    }
    
    default Comparator<DoubleFloatPair> lexComparator() {
        return (x, y) -> {
            final int t = Double.compare(x.leftDouble(), y.leftDouble());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
