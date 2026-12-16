// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface LongBooleanPair extends Pair<Long, Boolean>
{
    long leftLong();
    
    @Deprecated
    default Long left() {
        return this.leftLong();
    }
    
    default LongBooleanPair left(final long l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongBooleanPair left(final Long l) {
        return this.left((long)l);
    }
    
    default long firstLong() {
        return this.leftLong();
    }
    
    @Deprecated
    default Long first() {
        return this.firstLong();
    }
    
    default LongBooleanPair first(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongBooleanPair first(final Long l) {
        return this.first((long)l);
    }
    
    default long keyLong() {
        return this.firstLong();
    }
    
    @Deprecated
    default Long key() {
        return this.keyLong();
    }
    
    default LongBooleanPair key(final long l) {
        return this.left(l);
    }
    
    @Deprecated
    default LongBooleanPair key(final Long l) {
        return this.key((long)l);
    }
    
    boolean rightBoolean();
    
    @Deprecated
    default Boolean right() {
        return this.rightBoolean();
    }
    
    default LongBooleanPair right(final boolean r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default LongBooleanPair right(final Boolean l) {
        return this.right((boolean)l);
    }
    
    default boolean secondBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean second() {
        return this.secondBoolean();
    }
    
    default LongBooleanPair second(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongBooleanPair second(final Boolean l) {
        return this.second((boolean)l);
    }
    
    default boolean valueBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean value() {
        return this.valueBoolean();
    }
    
    default LongBooleanPair value(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default LongBooleanPair value(final Boolean l) {
        return this.value((boolean)l);
    }
    
    default LongBooleanPair of(final long left, final boolean right) {
        return new LongBooleanImmutablePair(left, right);
    }
    
    default Comparator<LongBooleanPair> lexComparator() {
        return (x, y) -> {
            final int t = Long.compare(x.leftLong(), y.leftLong());
            if (t != 0) {
                return t;
            }
            else {
                return Boolean.compare(x.rightBoolean(), y.rightBoolean());
            }
        };
    }
}
