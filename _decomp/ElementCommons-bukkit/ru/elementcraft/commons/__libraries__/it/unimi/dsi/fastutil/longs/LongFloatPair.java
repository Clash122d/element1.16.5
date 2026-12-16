// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface LongFloatPair extends Pair<Long, Float>
{
    long leftLong();
    
    @Deprecated
    default Long left() {
        return this.leftLong();
    }
    
    default LongFloatPair left(final long l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongFloatPair left(final Long l) {
        return this.left((long)l);
    }
    
    default long firstLong() {
        return this.leftLong();
    }
    
    @Deprecated
    default Long first() {
        return this.firstLong();
    }
    
    default LongFloatPair first(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongFloatPair first(final Long l) {
        return this.first((long)l);
    }
    
    default long keyLong() {
        return this.firstLong();
    }
    
    @Deprecated
    default Long key() {
        return this.keyLong();
    }
    
    default LongFloatPair key(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongFloatPair key(final Long l) {
        return this.key((long)l);
    }
    
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default LongFloatPair right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongFloatPair right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default LongFloatPair second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongFloatPair second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default LongFloatPair value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongFloatPair value(final Float l) {
        return this.value((float)l);
    }
    
    default LongFloatPair of(final long left, final float right) {
        return new LongFloatImmutablePair(left, right);
    }
    
    default Comparator<LongFloatPair> lexComparator() {
        return (x, y) -> {
            final int t = Long.compare(x.leftLong(), y.leftLong());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
