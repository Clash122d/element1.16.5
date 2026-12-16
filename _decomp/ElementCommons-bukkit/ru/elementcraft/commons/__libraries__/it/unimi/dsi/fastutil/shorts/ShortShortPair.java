// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ShortShortPair extends Pair<Short, Short>
{
    short leftShort();
    
    @Deprecated
    default Short left() {
        return this.leftShort();
    }
    
    default ShortShortPair left(final short l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ShortShortPair left(final Short l) {
        return this.left((short)l);
    }
    
    default short firstShort() {
        return this.leftShort();
    }
    
    @Deprecated
    default Short first() {
        return this.firstShort();
    }
    
    default ShortShortPair first(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortShortPair first(final Short l) {
        return this.first((short)l);
    }
    
    default short keyShort() {
        return this.firstShort();
    }
    
    @Deprecated
    default Short key() {
        return this.keyShort();
    }
    
    default ShortShortPair key(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortShortPair key(final Short l) {
        return this.key((short)l);
    }
    
    short rightShort();
    
    @Deprecated
    default Short right() {
        return this.rightShort();
    }
    
    default ShortShortPair right(final short r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ShortShortPair right(final Short l) {
        return this.right((short)l);
    }
    
    default short secondShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short second() {
        return this.secondShort();
    }
    
    default ShortShortPair second(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default ShortShortPair second(final Short l) {
        return this.second((short)l);
    }
    
    default short valueShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short value() {
        return this.valueShort();
    }
    
    default ShortShortPair value(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default ShortShortPair value(final Short l) {
        return this.value((short)l);
    }
    
    default ShortShortPair of(final short left, final short right) {
        return new ShortShortImmutablePair(left, right);
    }
    
    default Comparator<ShortShortPair> lexComparator() {
        return (x, y) -> {
            final int t = Short.compare(x.leftShort(), y.leftShort());
            if (t != 0) {
                return t;
            }
            else {
                return Short.compare(x.rightShort(), y.rightShort());
            }
        };
    }
}
