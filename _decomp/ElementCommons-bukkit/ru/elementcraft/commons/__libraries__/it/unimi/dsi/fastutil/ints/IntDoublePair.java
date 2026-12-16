// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface IntDoublePair extends Pair<Integer, Double>
{
    int leftInt();
    
    @Deprecated
    default Integer left() {
        return this.leftInt();
    }
    
    default IntDoublePair left(final int l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default IntDoublePair left(final Integer l) {
        return this.left((int)l);
    }
    
    default int firstInt() {
        return this.leftInt();
    }
    
    @Deprecated
    default Integer first() {
        return this.firstInt();
    }
    
    default IntDoublePair first(final int l) {
        return this.left(l);
    }
    
    @Deprecated
    default IntDoublePair first(final Integer l) {
        return this.first((int)l);
    }
    
    default int keyInt() {
        return this.firstInt();
    }
    
    @Deprecated
    default Integer key() {
        return this.keyInt();
    }
    
    default IntDoublePair key(final int l) {
        return this.left(l);
    }
    
    @Deprecated
    default IntDoublePair key(final Integer l) {
        return this.key((int)l);
    }
    
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default IntDoublePair right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default IntDoublePair right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default IntDoublePair second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default IntDoublePair second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default IntDoublePair value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default IntDoublePair value(final Double l) {
        return this.value((double)l);
    }
    
    default IntDoublePair of(final int left, final double right) {
        return new IntDoubleImmutablePair(left, right);
    }
    
    default Comparator<IntDoublePair> lexComparator() {
        return (x, y) -> {
            final int t = Integer.compare(x.leftInt(), y.leftInt());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
