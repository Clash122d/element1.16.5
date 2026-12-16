// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface IntShortPair extends Pair<Integer, Short>
{
    int leftInt();
    
    @Deprecated
    default Integer left() {
        return this.leftInt();
    }
    
    default IntShortPair left(final int l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default IntShortPair left(final Integer l) {
        return this.left((int)l);
    }
    
    default int firstInt() {
        return this.leftInt();
    }
    
    @Deprecated
    default Integer first() {
        return this.firstInt();
    }
    
    default IntShortPair first(final int l) {
        return this.left(l);
    }
    
    @Deprecated
    default IntShortPair first(final Integer l) {
        return this.first((int)l);
    }
    
    default int keyInt() {
        return this.firstInt();
    }
    
    @Deprecated
    default Integer key() {
        return this.keyInt();
    }
    
    default IntShortPair key(final int l) {
        return this.left(l);
    }
    
    @Deprecated
    default IntShortPair key(final Integer l) {
        return this.key((int)l);
    }
    
    short rightShort();
    
    @Deprecated
    default Short right() {
        return this.rightShort();
    }
    
    default IntShortPair right(final short r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default IntShortPair right(final Short l) {
        return this.right((short)l);
    }
    
    default short secondShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short second() {
        return this.secondShort();
    }
    
    default IntShortPair second(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default IntShortPair second(final Short l) {
        return this.second((short)l);
    }
    
    default short valueShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short value() {
        return this.valueShort();
    }
    
    default IntShortPair value(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default IntShortPair value(final Short l) {
        return this.value((short)l);
    }
    
    default IntShortPair of(final int left, final short right) {
        return new IntShortImmutablePair(left, right);
    }
    
    default Comparator<IntShortPair> lexComparator() {
        return (x, y) -> {
            final int t = Integer.compare(x.leftInt(), y.leftInt());
            if (t != 0) {
                return t;
            }
            else {
                return Short.compare(x.rightShort(), y.rightShort());
            }
        };
    }
}
