// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface BooleanDoublePair extends Pair<Boolean, Double>
{
    boolean leftBoolean();
    
    @Deprecated
    default Boolean left() {
        return this.leftBoolean();
    }
    
    default BooleanDoublePair left(final boolean l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanDoublePair left(final Boolean l) {
        return this.left((boolean)l);
    }
    
    default boolean firstBoolean() {
        return this.leftBoolean();
    }
    
    @Deprecated
    default Boolean first() {
        return this.firstBoolean();
    }
    
    default BooleanDoublePair first(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanDoublePair first(final Boolean l) {
        return this.first((boolean)l);
    }
    
    default boolean keyBoolean() {
        return this.firstBoolean();
    }
    
    @Deprecated
    default Boolean key() {
        return this.keyBoolean();
    }
    
    default BooleanDoublePair key(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanDoublePair key(final Boolean l) {
        return this.key((boolean)l);
    }
    
    double rightDouble();
    
    @Deprecated
    default Double right() {
        return this.rightDouble();
    }
    
    default BooleanDoublePair right(final double r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanDoublePair right(final Double l) {
        return this.right((double)l);
    }
    
    default double secondDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double second() {
        return this.secondDouble();
    }
    
    default BooleanDoublePair second(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanDoublePair second(final Double l) {
        return this.second((double)l);
    }
    
    default double valueDouble() {
        return this.rightDouble();
    }
    
    @Deprecated
    default Double value() {
        return this.valueDouble();
    }
    
    default BooleanDoublePair value(final double r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanDoublePair value(final Double l) {
        return this.value((double)l);
    }
    
    default BooleanDoublePair of(final boolean left, final double right) {
        return new BooleanDoubleImmutablePair(left, right);
    }
    
    default Comparator<BooleanDoublePair> lexComparator() {
        return (x, y) -> {
            final int t = Boolean.compare(x.leftBoolean(), y.leftBoolean());
            if (t != 0) {
                return t;
            }
            else {
                return Double.compare(x.rightDouble(), y.rightDouble());
            }
        };
    }
}
