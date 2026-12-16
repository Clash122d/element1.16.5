// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface BooleanLongPair extends Pair<Boolean, Long>
{
    boolean leftBoolean();
    
    @Deprecated
    default Boolean left() {
        return this.leftBoolean();
    }
    
    default BooleanLongPair left(final boolean l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanLongPair left(final Boolean l) {
        return this.left((boolean)l);
    }
    
    default boolean firstBoolean() {
        return this.leftBoolean();
    }
    
    @Deprecated
    default Boolean first() {
        return this.firstBoolean();
    }
    
    default BooleanLongPair first(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanLongPair first(final Boolean l) {
        return this.first((boolean)l);
    }
    
    default boolean keyBoolean() {
        return this.firstBoolean();
    }
    
    @Deprecated
    default Boolean key() {
        return this.keyBoolean();
    }
    
    default BooleanLongPair key(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanLongPair key(final Boolean l) {
        return this.key((boolean)l);
    }
    
    long rightLong();
    
    @Deprecated
    default Long right() {
        return this.rightLong();
    }
    
    default BooleanLongPair right(final long r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanLongPair right(final Long l) {
        return this.right((long)l);
    }
    
    default long secondLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long second() {
        return this.secondLong();
    }
    
    default BooleanLongPair second(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanLongPair second(final Long l) {
        return this.second((long)l);
    }
    
    default long valueLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long value() {
        return this.valueLong();
    }
    
    default BooleanLongPair value(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanLongPair value(final Long l) {
        return this.value((long)l);
    }
    
    default BooleanLongPair of(final boolean left, final long right) {
        return new BooleanLongImmutablePair(left, right);
    }
    
    default Comparator<BooleanLongPair> lexComparator() {
        return (x, y) -> {
            final int t = Boolean.compare(x.leftBoolean(), y.leftBoolean());
            if (t != 0) {
                return t;
            }
            else {
                return Long.compare(x.rightLong(), y.rightLong());
            }
        };
    }
}
