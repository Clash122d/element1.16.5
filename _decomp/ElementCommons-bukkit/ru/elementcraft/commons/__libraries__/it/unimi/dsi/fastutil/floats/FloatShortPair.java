// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface FloatShortPair extends Pair<Float, Short>
{
    float leftFloat();
    
    @Deprecated
    default Float left() {
        return this.leftFloat();
    }
    
    default FloatShortPair left(final float l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatShortPair left(final Float l) {
        return this.left((float)l);
    }
    
    default float firstFloat() {
        return this.leftFloat();
    }
    
    @Deprecated
    default Float first() {
        return this.firstFloat();
    }
    
    default FloatShortPair first(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatShortPair first(final Float l) {
        return this.first((float)l);
    }
    
    default float keyFloat() {
        return this.firstFloat();
    }
    
    @Deprecated
    default Float key() {
        return this.keyFloat();
    }
    
    default FloatShortPair key(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatShortPair key(final Float l) {
        return this.key((float)l);
    }
    
    short rightShort();
    
    @Deprecated
    default Short right() {
        return this.rightShort();
    }
    
    default FloatShortPair right(final short r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatShortPair right(final Short l) {
        return this.right((short)l);
    }
    
    default short secondShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short second() {
        return this.secondShort();
    }
    
    default FloatShortPair second(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatShortPair second(final Short l) {
        return this.second((short)l);
    }
    
    default short valueShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short value() {
        return this.valueShort();
    }
    
    default FloatShortPair value(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatShortPair value(final Short l) {
        return this.value((short)l);
    }
    
    default FloatShortPair of(final float left, final short right) {
        return new FloatShortImmutablePair(left, right);
    }
    
    default Comparator<FloatShortPair> lexComparator() {
        return (x, y) -> {
            final int t = Float.compare(x.leftFloat(), y.leftFloat());
            if (t != 0) {
                return t;
            }
            else {
                return Short.compare(x.rightShort(), y.rightShort());
            }
        };
    }
}
