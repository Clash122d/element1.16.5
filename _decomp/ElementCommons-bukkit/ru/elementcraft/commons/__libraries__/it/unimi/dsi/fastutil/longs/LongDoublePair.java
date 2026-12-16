// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface LongDoublePair extends Pair<Long, Double>
{
    long leftLong();
    
    @Deprecated
    default Long left() {
        return this.leftLong();
    }
    
    default LongDoublePair left(final long l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongDoublePair left(final Long l) {
        return this.left((long)l);
    }
    
    default long firstLong() {
        return this.leftLong();
    }
    
    @Deprecated
    default Long first() {
        return this.firstLong();
    }
    
    default LongDoublePair first(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongDoublePair first(final Long l) {
        return this.first((long)l);
    }
    
    default long keyLong() {
        return this.firstLong();
    }
    
    @Deprecated
    default Long key() {
        return this.keyLong();
    }
    
    default LongDoublePair key(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongDoublePair key(final Long l) {
        return this.key((long)l);
    }
    
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default LongDoublePair right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongDoublePair right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default LongDoublePair second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongDoublePair second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default LongDoublePair value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongDoublePair value(final Double l) {
        return this.value((double)l);
    }
    
    default LongDoublePair of(final long left, final double right) {
        return new LongDoubleImmutablePair(left, right);
    }
    
    default Comparator<LongDoublePair> lexComparator() {
        return (x, y) -> {
            final int t = Long.compare(x.leftLong(), y.leftLong());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
