// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface FloatCharPair extends Pair<Float, Character>
{
    float leftFloat();
    
    @Deprecated
    default Float left() {
        return this.leftFloat();
    }
    
    default FloatCharPair left(final float l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatCharPair left(final Float l) {
        return this.left((float)l);
    }
    
    default float firstFloat() {
        return this.leftFloat();
    }
    
    @Deprecated
    default Float first() {
        return this.firstFloat();
    }
    
    default FloatCharPair first(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatCharPair first(final Float l) {
        return this.first((float)l);
    }
    
    default float keyFloat() {
        return this.firstFloat();
    }
    
    @Deprecated
    default Float key() {
        return this.keyFloat();
    }
    
    default FloatCharPair key(final float l) {
        return this.left(l);
    }
    
    @Deprecated
    default FloatCharPair key(final Float l) {
        return this.key((float)l);
    }
    
    char rightChar();
    
    @Deprecated
    default Character right() {
        return this.rightChar();
    }
    
    default FloatCharPair right(final char r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default FloatCharPair right(final Character l) {
        return this.right((char)l);
    }
    
    default char secondChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character second() {
        return this.secondChar();
    }
    
    default FloatCharPair second(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatCharPair second(final Character l) {
        return this.second((char)l);
    }
    
    default char valueChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character value() {
        return this.valueChar();
    }
    
    default FloatCharPair value(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default FloatCharPair value(final Character l) {
        return this.value((char)l);
    }
    
    default FloatCharPair of(final float left, final char right) {
        return new FloatCharImmutablePair(left, right);
    }
    
    default Comparator<FloatCharPair> lexComparator() {
        return (x, y) -> {
            final int t = Float.compare(x.leftFloat(), y.leftFloat());
            if (t != 0) {
                return t;
            }
            else {
                return Character.compare(x.rightChar(), y.rightChar());
            }
        };
    }
}
