// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface LongIntPair extends Pair<Long, Integer>
{
    long leftLong();
    
    @Deprecated
    default Long left() {
        return this.leftLong();
    }
    
    default LongIntPair left(final long l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongIntPair left(final Long l) {
        return this.left((long)l);
    }
    
    default long firstLong() {
        return this.leftLong();
    }
    
    @Deprecated
    default Long first() {
        return this.firstLong();
    }
    
    default LongIntPair first(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongIntPair first(final Long l) {
        return this.first((long)l);
    }
    
    default long keyLong() {
        return this.firstLong();
    }
    
    @Deprecated
    default Long key() {
        return this.keyLong();
    }
    
    default LongIntPair key(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongIntPair key(final Long l) {
        return this.key((long)l);
    }
    
    int rightInt();
    
    @Deprecated
    default Integer right() {
        return this.rightInt();
    }
    
    default LongIntPair right(final int r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongIntPair right(final Integer l) {
        return this.right((int)l);
    }
    
    default int secondInt() {
        return this.rightInt();
    }
    
    @Deprecated
    default Integer second() {
        return this.secondInt();
    }
    
    default LongIntPair second(final int r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongIntPair second(final Integer l) {
        return this.second((int)l);
    }
    
    default int valueInt() {
        return this.rightInt();
    }
    
    @Deprecated
    default Integer value() {
        return this.valueInt();
    }
    
    default LongIntPair value(final int r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongIntPair value(final Integer l) {
        return this.value((int)l);
    }
    
    default LongIntPair of(final long left, final int right) {
        return new LongIntImmutablePair(left, right);
    }
    
    default Comparator<LongIntPair> lexComparator() {
        return (x, y) -> {
            final int t = Long.compare(x.leftLong(), y.leftLong());
            if (t != 0) {
                return t;
            }
            else {
                return Integer.compare(x.rightInt(), y.rightInt());
            }
        };
    }
}
