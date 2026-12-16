// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface BooleanIntPair extends Pair<Boolean, Integer>
{
    boolean leftBoolean();
    
    @Deprecated
    default Boolean left() {
        return this.leftBoolean();
    }
    
    default BooleanIntPair left(final boolean l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanIntPair left(final Boolean l) {
        return this.left((boolean)l);
    }
    
    default boolean firstBoolean() {
        return this.leftBoolean();
    }
    
    @Deprecated
    default Boolean first() {
        return this.firstBoolean();
    }
    
    default BooleanIntPair first(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanIntPair first(final Boolean l) {
        return this.first((boolean)l);
    }
    
    default boolean keyBoolean() {
        return this.firstBoolean();
    }
    
    @Deprecated
    default Boolean key() {
        return this.keyBoolean();
    }
    
    default BooleanIntPair key(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanIntPair key(final Boolean l) {
        return this.key((boolean)l);
    }
    
    int rightInt();
    
    @Deprecated
    default Integer right() {
        return this.rightInt();
    }
    
    default BooleanIntPair right(final int r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanIntPair right(final Integer l) {
        return this.right((int)l);
    }
    
    default int secondInt() {
        return this.rightInt();
    }
    
    @Deprecated
    default Integer second() {
        return this.secondInt();
    }
    
    default BooleanIntPair second(final int r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanIntPair second(final Integer l) {
        return this.second((int)l);
    }
    
    default int valueInt() {
        return this.rightInt();
    }
    
    @Deprecated
    default Integer value() {
        return this.valueInt();
    }
    
    default BooleanIntPair value(final int r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanIntPair value(final Integer l) {
        return this.value((int)l);
    }
    
    default BooleanIntPair of(final boolean left, final int right) {
        return new BooleanIntImmutablePair(left, right);
    }
    
    default Comparator<BooleanIntPair> lexComparator() {
        return (x, y) -> {
            final int t = Boolean.compare(x.leftBoolean(), y.leftBoolean());
            if (t != 0) {
                return t;
            }
            else {
                return Integer.compare(x.rightInt(), y.rightInt());
            }
        };
    }
}
