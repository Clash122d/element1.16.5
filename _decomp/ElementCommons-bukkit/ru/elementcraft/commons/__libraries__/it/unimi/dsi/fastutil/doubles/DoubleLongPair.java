// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface DoubleLongPair extends Pair<Double, Long>
{
    double leftDouble();
    
    @Deprecated
    default Double left() {
        return this.leftDouble();
    }
    
    default DoubleLongPair left(final double l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleLongPair left(final Double l) {
        return this.left((double)l);
    }
    
    default double firstDouble() {
        return this.leftDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    default DoubleLongPair first(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleLongPair first(final Double l) {
        return this.first((double)l);
    }
    
    default double keyDouble() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double key() {
        return this.keyDouble();
    }
    
    default DoubleLongPair key(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleLongPair key(final Double l) {
        return this.key((double)l);
    }
    
    long rightLong();
    
    @Deprecated
    default Long right() {
        return this.rightLong();
    }
    
    default DoubleLongPair right(final long r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleLongPair right(final Long l) {
        return this.right((long)l);
    }
    
    default long secondLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long second() {
        return this.secondLong();
    }
    
    default DoubleLongPair second(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleLongPair second(final Long l) {
        return this.second((long)l);
    }
    
    default long valueLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long value() {
        return this.valueLong();
    }
    
    default DoubleLongPair value(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleLongPair value(final Long l) {
        return this.value((long)l);
    }
    
    default DoubleLongPair of(final double left, final long right) {
        return new DoubleLongImmutablePair(left, right);
    }
    
    default Comparator<DoubleLongPair> lexComparator() {
        return (x, y) -> {
            final int t = Double.compare(x.leftDouble(), y.leftDouble());
            if (t != 0) {
                return t;
            }
            else {
                return Long.compare(x.rightLong(), y.rightLong());
            }
        };
    }
}
