// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface IntFloatPair extends Pair<Integer, Float>
{
    int leftInt();
    
    @Deprecated
    default Integer left() {
        return this.leftInt();
    }
    
    default IntFloatPair left(final int l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default IntFloatPair left(final Integer l) {
        return this.left((int)l);
    }
    
    default int firstInt() {
        return this.leftInt();
    }
    
    @Deprecated
    default Integer first() {
        return this.firstInt();
    }
    
    default IntFloatPair first(final int l) {
        return this.left(l);
    }
    
    @Deprecated
    default IntFloatPair first(final Integer l) {
        return this.first((int)l);
    }
    
    default int keyInt() {
        return this.firstInt();
    }
    
    @Deprecated
    default Integer key() {
        return this.keyInt();
    }
    
    default IntFloatPair key(final int l) {
        return this.left(l);
    }
    
    @Deprecated
    default IntFloatPair key(final Integer l) {
        return this.key((int)l);
    }
    
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default IntFloatPair right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default IntFloatPair right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default IntFloatPair second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default IntFloatPair second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default IntFloatPair value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default IntFloatPair value(final Float l) {
        return this.value((float)l);
    }
    
    default IntFloatPair of(final int left, final float right) {
        return new IntFloatImmutablePair(left, right);
    }
    
    default Comparator<IntFloatPair> lexComparator() {
        return (x, y) -> {
            final int t = Integer.compare(x.leftInt(), y.leftInt());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
