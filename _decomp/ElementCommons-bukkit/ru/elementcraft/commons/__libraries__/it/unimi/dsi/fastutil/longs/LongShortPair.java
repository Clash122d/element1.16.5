// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface LongShortPair extends Pair<Long, Short>
{
    long leftLong();
    
    @Deprecated
    default Long left() {
        return this.leftLong();
    }
    
    default LongShortPair left(final long l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongShortPair left(final Long l) {
        return this.left((long)l);
    }
    
    default long firstLong() {
        return this.leftLong();
    }
    
    @Deprecated
    default Long first() {
        return this.firstLong();
    }
    
    default LongShortPair first(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongShortPair first(final Long l) {
        return this.first((long)l);
    }
    
    default long keyLong() {
        return this.firstLong();
    }
    
    @Deprecated
    default Long key() {
        return this.keyLong();
    }
    
    default LongShortPair key(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongShortPair key(final Long l) {
        return this.key((long)l);
    }
    
    short rightShort();
    
    @Deprecated
    default Short right() {
        return this.rightShort();
    }
    
    default LongShortPair right(final short r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongShortPair right(final Short l) {
        return this.right((short)l);
    }
    
    default short secondShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short second() {
        return this.secondShort();
    }
    
    default LongShortPair second(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongShortPair second(final Short l) {
        return this.second((short)l);
    }
    
    default short valueShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short value() {
        return this.valueShort();
    }
    
    default LongShortPair value(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongShortPair value(final Short l) {
        return this.value((short)l);
    }
    
    default LongShortPair of(final long left, final short right) {
        return new LongShortImmutablePair(left, right);
    }
    
    default Comparator<LongShortPair> lexComparator() {
        return (x, y) -> {
            final int t = Long.compare(x.leftLong(), y.leftLong());
            if (t != 0) {
                return t;
            }
            else {
                return Short.compare(x.rightShort(), y.rightShort());
            }
        };
    }
}
