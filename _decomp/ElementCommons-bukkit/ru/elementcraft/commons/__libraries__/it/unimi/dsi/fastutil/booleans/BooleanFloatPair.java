// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface BooleanFloatPair extends Pair<Boolean, Float>
{
    boolean leftBoolean();
    
    @Deprecated
    default Boolean left() {
        return this.leftBoolean();
    }
    
    default BooleanFloatPair left(final boolean l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanFloatPair left(final Boolean l) {
        return this.left((boolean)l);
    }
    
    default boolean firstBoolean() {
        return this.leftBoolean();
    }
    
    @Deprecated
    default Boolean first() {
        return this.firstBoolean();
    }
    
    default BooleanFloatPair first(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanFloatPair first(final Boolean l) {
        return this.first((boolean)l);
    }
    
    default boolean keyBoolean() {
        return this.firstBoolean();
    }
    
    @Deprecated
    default Boolean key() {
        return this.keyBoolean();
    }
    
    default BooleanFloatPair key(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanFloatPair key(final Boolean l) {
        return this.key((boolean)l);
    }
    
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default BooleanFloatPair right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanFloatPair right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default BooleanFloatPair second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanFloatPair second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default BooleanFloatPair value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanFloatPair value(final Float l) {
        return this.value((float)l);
    }
    
    default BooleanFloatPair of(final boolean left, final float right) {
        return new BooleanFloatImmutablePair(left, right);
    }
    
    default Comparator<BooleanFloatPair> lexComparator() {
        return (x, y) -> {
            final int t = Boolean.compare(x.leftBoolean(), y.leftBoolean());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
