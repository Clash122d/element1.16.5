// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ByteDoublePair extends Pair<Byte, Double>
{
    byte leftByte();
    
    @Deprecated
    default Byte left() {
        return this.leftByte();
    }
    
    default ByteDoublePair left(final byte l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ByteDoublePair left(final Byte l) {
        return this.left((byte)l);
    }
    
    default byte firstByte() {
        return this.leftByte();
    }
    
    @Deprecated
    default Byte first() {
        return this.firstByte();
    }
    
    default ByteDoublePair first(final byte l) {
        return this.left(l);
    }
    
    @Deprecated
    default ByteDoublePair first(final Byte l) {
        return this.first((byte)l);
    }
    
    default byte keyByte() {
        return this.firstByte();
    }
    
    @Deprecated
    default Byte key() {
        return this.keyByte();
    }
    
    default ByteDoublePair key(final byte l) {
        return this.left(l);
    }
    
    @Deprecated
    default ByteDoublePair key(final Byte l) {
        return this.key((byte)l);
    }
    
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default ByteDoublePair right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ByteDoublePair right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default ByteDoublePair second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default ByteDoublePair second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default ByteDoublePair value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default ByteDoublePair value(final Double l) {
        return this.value((double)l);
    }
    
    default ByteDoublePair of(final byte left, final double right) {
        return new ByteDoubleImmutablePair(left, right);
    }
    
    default Comparator<ByteDoublePair> lexComparator() {
        return (x, y) -> {
            final int t = Byte.compare(x.leftByte(), y.leftByte());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
