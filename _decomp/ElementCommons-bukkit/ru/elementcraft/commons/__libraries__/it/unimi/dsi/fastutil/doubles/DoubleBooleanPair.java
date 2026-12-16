// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface DoubleBooleanPair extends Pair<Double, Boolean>
{
    double leftDouble();
    
    @Deprecated
    default Double left() {
        return this.leftDouble();
    }
    
    default DoubleBooleanPair left(final double l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleBooleanPair left(final Double l) {
        return this.left((double)l);
    }
    
    default double firstDouble() {
        return this.leftDouble();
    }
    
    @Deprecated
    default Double first() {
        return this.firstDouble();
    }
    
    default DoubleBooleanPair first(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleBooleanPair first(final Double l) {
        return this.first((double)l);
    }
    
    default double keyDouble() {
        return this.firstDouble();
    }
    
    @Deprecated
    default Double key() {
        return this.keyDouble();
    }
    
    default DoubleBooleanPair key(final double l) {
        return this.left(l);
    }
    
    @Deprecated
    default DoubleBooleanPair key(final Double l) {
        return this.key((double)l);
    }
    
    boolean rightBoolean();
    
    @Deprecated
    default Boolean right() {
        return this.rightBoolean();
    }
    
    default DoubleBooleanPair right(final boolean r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default DoubleBooleanPair right(final Boolean l) {
        return this.right((boolean)l);
    }
    
    default boolean secondBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean second() {
        return this.secondBoolean();
    }
    
    default DoubleBooleanPair second(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleBooleanPair second(final Boolean l) {
        return this.second((boolean)l);
    }
    
    default boolean valueBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean value() {
        return this.valueBoolean();
    }
    
    default DoubleBooleanPair value(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default DoubleBooleanPair value(final Boolean l) {
        return this.value((boolean)l);
    }
    
    default DoubleBooleanPair of(final double left, final boolean right) {
        return new DoubleBooleanImmutablePair(left, right);
    }
    
    default Comparator<DoubleBooleanPair> lexComparator() {
        return (x, y) -> {
            final int t = Double.compare(x.leftDouble(), y.leftDouble());
            if (t != 0) {
                return t;
            }
            else {
                return Boolean.compare(x.rightBoolean(), y.rightBoolean());
            }
        };
    }
}
