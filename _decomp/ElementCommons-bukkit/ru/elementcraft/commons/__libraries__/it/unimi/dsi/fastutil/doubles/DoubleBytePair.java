// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface DoubleBytePair extends Pair<Double, Byte>
{
    double leftDouble();
    
    @Deprecated
    default Double left() {
        return this.leftDouble();
    }
    
    default DoubleBytePair left(final double l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleBytePair left(final Double l) {
        return this.left((double)l);
    }
    
    default double firstDouble() {
        return this.leftDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    default DoubleBytePair first(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleBytePair first(final Double l) {
        return this.first((double)l);
    }
    
    default double keyDouble() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double key() {
        return this.keyDouble();
    }
    
    default DoubleBytePair key(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleBytePair key(final Double l) {
        return this.key((double)l);
    }
    
    byte rightByte();
    
    @Deprecated
    default Byte right() {
        return this.rightByte();
    }
    
    default DoubleBytePair right(final byte r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleBytePair right(final Byte l) {
        return this.right((byte)l);
    }
    
    default byte secondByte() {
        return this.rightByte();
    }
    
    @Deprecated
    default Byte second() {
        return this.secondByte();
    }
    
    default DoubleBytePair second(final byte r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleBytePair second(final Byte l) {
        return this.second((byte)l);
    }
    
    default byte valueByte() {
        return this.rightByte();
    }
    
    @Deprecated
    default Byte value() {
        return this.valueByte();
    }
    
    default DoubleBytePair value(final byte r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleBytePair value(final Byte l) {
        return this.value((byte)l);
    }
    
    default DoubleBytePair of(final double left, final byte right) {
        return new DoubleByteImmutablePair(left, right);
    }
    
    default Comparator<DoubleBytePair> lexComparator() {
        return (x, y) -> {
            final int t = Double.compare(x.leftDouble(), y.leftDouble());
            if (t != 0) {
                return t;
            }
            else {
                return Byte.compare(x.rightByte(), y.rightByte());
            }
        };
    }
}
