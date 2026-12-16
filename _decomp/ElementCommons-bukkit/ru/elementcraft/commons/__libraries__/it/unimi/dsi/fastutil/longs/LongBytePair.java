// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface LongBytePair extends Pair<Long, Byte>
{
    long leftLong();
    
    @Deprecated
    default Long left() {
        return this.leftLong();
    }
    
    default LongBytePair left(final long l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongBytePair left(final Long l) {
        return this.left((long)l);
    }
    
    default long firstLong() {
        return this.leftLong();
    }
    
    @Deprecated
    default Long first() {
        return this.firstLong();
    }
    
    default LongBytePair first(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongBytePair first(final Long l) {
        return this.first((long)l);
    }
    
    default long keyLong() {
        return this.firstLong();
    }
    
    @Deprecated
    default Long key() {
        return this.keyLong();
    }
    
    default LongBytePair key(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongBytePair key(final Long l) {
        return this.key((long)l);
    }
    
    byte rightByte();
    
    @Deprecated
    default Byte right() {
        return this.rightByte();
    }
    
    default LongBytePair right(final byte r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongBytePair right(final Byte l) {
        return this.right((byte)l);
    }
    
    default byte secondByte() {
        return this.rightByte();
    }
    
    @Deprecated
    default Byte second() {
        return this.secondByte();
    }
    
    default LongBytePair second(final byte r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongBytePair second(final Byte l) {
        return this.second((byte)l);
    }
    
    default byte valueByte() {
        return this.rightByte();
    }
    
    @Deprecated
    default Byte value() {
        return this.valueByte();
    }
    
    default LongBytePair value(final byte r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongBytePair value(final Byte l) {
        return this.value((byte)l);
    }
    
    default LongBytePair of(final long left, final byte right) {
        return new LongByteImmutablePair(left, right);
    }
    
    default Comparator<LongBytePair> lexComparator() {
        return (x, y) -> {
            final int t = Long.compare(x.leftLong(), y.leftLong());
            if (t != 0) {
                return t;
            }
            else {
                return Byte.compare(x.rightByte(), y.rightByte());
            }
        };
    }
}
