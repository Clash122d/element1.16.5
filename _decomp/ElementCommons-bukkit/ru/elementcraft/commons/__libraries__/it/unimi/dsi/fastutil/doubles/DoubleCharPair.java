// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface DoubleCharPair extends Pair<Double, Character>
{
    double leftDouble();
    
    @Deprecated
    default Double left() {
        return this.leftDouble();
    }
    
    default DoubleCharPair left(final double l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleCharPair left(final Double l) {
        return this.left((double)l);
    }
    
    default double firstDouble() {
        return this.leftDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    default DoubleCharPair first(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleCharPair first(final Double l) {
        return this.first((double)l);
    }
    
    default double keyDouble() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double key() {
        return this.keyDouble();
    }
    
    default DoubleCharPair key(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleCharPair key(final Double l) {
        return this.key((double)l);
    }
    
    char rightChar();
    
    @Deprecated
    default Character right() {
        return this.rightChar();
    }
    
    default DoubleCharPair right(final char r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleCharPair right(final Character l) {
        return this.right((char)l);
    }
    
    default char secondChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character second() {
        return this.secondChar();
    }
    
    default DoubleCharPair second(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleCharPair second(final Character l) {
        return this.second((char)l);
    }
    
    default char valueChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character value() {
        return this.valueChar();
    }
    
    default DoubleCharPair value(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleCharPair value(final Character l) {
        return this.value((char)l);
    }
    
    default DoubleCharPair of(final double left, final char right) {
        return new DoubleCharImmutablePair(left, right);
    }
    
    default Comparator<DoubleCharPair> lexComparator() {
        return (x, y) -> {
            final int t = Double.compare(x.leftDouble(), y.leftDouble());
            if (t != 0) {
                return t;
            }
            else {
                return Character.compare(x.rightChar(), y.rightChar());
            }
        };
    }
}
