// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface FloatLongPair extends Pair<Float, Long>
{
    float leftFloat();
    
    @Deprecated
    default Float left() {
        return this.leftFloat();
    }
    
    default FloatLongPair left(final float l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatLongPair left(final Float l) {
        return this.left((float)l);
    }
    
    default float firstFloat() {
        return this.leftFloat();
    }
    
    @Deprecated
    default Float first() {
        return this.firstFloat();
    }
    
    default FloatLongPair first(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatLongPair first(final Float l) {
        return this.first((float)l);
    }
    
    default float keyFloat() {
        return this.firstFloat();
    }
    
    @Deprecated
    default Float key() {
        return this.keyFloat();
    }
    
    default FloatLongPair key(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatLongPair key(final Float l) {
        return this.key((float)l);
    }
    
    long rightLong();
    
    @Deprecated
    default Long right() {
        return this.rightLong();
    }
    
    default FloatLongPair right(final long r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatLongPair right(final Long l) {
        return this.right((long)l);
    }
    
    default long secondLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long second() {
        return this.secondLong();
    }
    
    default FloatLongPair second(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatLongPair second(final Long l) {
        return this.second((long)l);
    }
    
    default long valueLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long value() {
        return this.valueLong();
    }
    
    default FloatLongPair value(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatLongPair value(final Long l) {
        return this.value((long)l);
    }
    
    default FloatLongPair of(final float left, final long right) {
        return new FloatLongImmutablePair(left, right);
    }
    
    default Comparator<FloatLongPair> lexComparator() {
        return (x, y) -> {
            final int t = Float.compare(x.leftFloat(), y.leftFloat());
            if (t != 0) {
                return t;
            }
            else {
                return Long.compare(x.rightLong(), y.rightLong());
            }
        };
    }
}
