// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface DoubleDoublePair extends Pair<Double, Double>
{
    double leftDouble();
    
    @Deprecated
    default Double left() {
        return this.leftDouble();
    }
    
    default DoubleDoublePair left(final double l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleDoublePair left(final Double l) {
        return this.left((double)l);
    }
    
    default double firstDouble() {
        return this.leftDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    default DoubleDoublePair first(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleDoublePair first(final Double l) {
        return this.first((double)l);
    }
    
    default double keyDouble() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double key() {
        return this.keyDouble();
    }
    
    default DoubleDoublePair key(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleDoublePair key(final Double l) {
        return this.key((double)l);
    }
    
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default DoubleDoublePair right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleDoublePair right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default DoubleDoublePair second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleDoublePair second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default DoubleDoublePair value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleDoublePair value(final Double l) {
        return this.value((double)l);
    }
    
    default DoubleDoublePair of(final double left, final double right) {
        return new DoubleDoubleImmutablePair(left, right);
    }
    
    default Comparator<DoubleDoublePair> lexComparator() {
        return (x, y) -> {
            final int t = Double.compare(x.leftDouble(), y.leftDouble());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
