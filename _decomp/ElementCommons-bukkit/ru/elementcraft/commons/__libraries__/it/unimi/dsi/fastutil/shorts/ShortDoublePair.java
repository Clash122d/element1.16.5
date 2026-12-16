// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ShortDoublePair extends Pair<Short, Double>
{
    short leftShort();
    
    @Deprecated
    default Short left() {
        return this.leftShort();
    }
    
    default ShortDoublePair left(final short l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ShortDoublePair left(final Short l) {
        return this.left((short)l);
    }
    
    default short firstShort() {
        return this.leftShort();
    }
    
    @Deprecated
    default Short first() {
        return this.firstShort();
    }
    
    default ShortDoublePair first(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortDoublePair first(final Short l) {
        return this.first((short)l);
    }
    
    default short keyShort() {
        return this.firstShort();
    }
    
    @Deprecated
    default Short key() {
        return this.keyShort();
    }
    
    default ShortDoublePair key(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortDoublePair key(final Short l) {
        return this.key((short)l);
    }
    
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default ShortDoublePair right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ShortDoublePair right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default ShortDoublePair second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default ShortDoublePair second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default ShortDoublePair value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default ShortDoublePair value(final Double l) {
        return this.value((double)l);
    }
    
    default ShortDoublePair of(final short left, final double right) {
        return new ShortDoubleImmutablePair(left, right);
    }
    
    default Comparator<ShortDoublePair> lexComparator() {
        return (x, y) -> {
            final int t = Short.compare(x.leftShort(), y.leftShort());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
