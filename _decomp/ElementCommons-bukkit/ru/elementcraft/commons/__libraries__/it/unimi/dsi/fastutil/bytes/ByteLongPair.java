// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ByteLongPair extends Pair<Byte, Long>
{
    byte leftByte();
    
    @Deprecated
    default Byte left() {
        return this.leftByte();
    }
    
    default ByteLongPair left(final byte l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ByteLongPair left(final Byte l) {
        return this.left((byte)l);
    }
    
    default byte firstByte() {
        return this.leftByte();
    }
    
    @Deprecated
    default Byte first() {
        return this.firstByte();
    }
    
    default ByteLongPair first(final byte l) {
        return this.left(l);
    }
    
    @Deprecated
    default ByteLongPair first(final Byte l) {
        return this.first((byte)l);
    }
    
    default byte keyByte() {
        return this.firstByte();
    }
    
    @Deprecated
    default Byte key() {
        return this.keyByte();
    }
    
    default ByteLongPair key(final byte l) {
        return this.left(l);
    }
    
    @Deprecated
    default ByteLongPair key(final Byte l) {
        return this.key((byte)l);
    }
    
    long rightLong();
    
    @Deprecated
    default Long right() {
        return this.rightLong();
    }
    
    default ByteLongPair right(final long r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ByteLongPair right(final Long l) {
        return this.right((long)l);
    }
    
    default long secondLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long second() {
        return this.secondLong();
    }
    
    default ByteLongPair second(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default ByteLongPair second(final Long l) {
        return this.second((long)l);
    }
    
    default long valueLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long value() {
        return this.valueLong();
    }
    
    default ByteLongPair value(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default ByteLongPair value(final Long l) {
        return this.value((long)l);
    }
    
    default ByteLongPair of(final byte left, final long right) {
        return new ByteLongImmutablePair(left, right);
    }
    
    default Comparator<ByteLongPair> lexComparator() {
        return (x, y) -> {
            final int t = Byte.compare(x.leftByte(), y.leftByte());
            if (t != 0) {
                return t;
            }
            else {
                return Long.compare(x.rightLong(), y.rightLong());
            }
        };
    }
}
