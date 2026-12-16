// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface ShortFloatPair extends Pair<Short, Float>
{
    short leftShort();
    
    @Deprecated
    default Short left() {
        return this.leftShort();
    }
    
    default ShortFloatPair left(final short l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ShortFloatPair left(final Short l) {
        return this.left((short)l);
    }
    
    default short firstShort() {
        return this.leftShort();
    }
    
    @Deprecated
    default Short first() {
        return this.firstShort();
    }
    
    default ShortFloatPair first(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortFloatPair first(final Short l) {
        return this.first((short)l);
    }
    
    default short keyShort() {
        return this.firstShort();
    }
    
    @Deprecated
    default Short key() {
        return this.keyShort();
    }
    
    default ShortFloatPair key(final short l) {
        return this.left(l);
    }
    
    @Deprecated
    default ShortFloatPair key(final Short l) {
        return this.key((short)l);
    }
    
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default ShortFloatPair right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default ShortFloatPair right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default ShortFloatPair second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default ShortFloatPair second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default ShortFloatPair value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default ShortFloatPair value(final Float l) {
        return this.value((float)l);
    }
    
    default ShortFloatPair of(final short left, final float right) {
        return new ShortFloatImmutablePair(left, right);
    }
    
    default Comparator<ShortFloatPair> lexComparator() {
        return (x, y) -> {
            final int t = Short.compare(x.leftShort(), y.leftShort());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
