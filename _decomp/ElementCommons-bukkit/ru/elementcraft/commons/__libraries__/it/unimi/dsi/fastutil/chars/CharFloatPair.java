// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface CharFloatPair extends Pair<Character, Float>
{
    char leftChar();
    
    @Deprecated
    default Character left() {
        return this.leftChar();
    }
    
    default CharFloatPair left(final char l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharFloatPair left(final Character l) {
        return this.left((char)l);
    }
    
    default char firstChar() {
        return this.leftChar();
    }
    
    @Deprecated
    default Character first() {
        return this.firstChar();
    }
    
    default CharFloatPair first(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharFloatPair first(final Character l) {
        return this.first((char)l);
    }
    
    default char keyChar() {
        return this.firstChar();
    }
    
    @Deprecated
    default Character key() {
        return this.keyChar();
    }
    
    default CharFloatPair key(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharFloatPair key(final Character l) {
        return this.key((char)l);
    }
    
    float rightFloat();
    
    @Deprecated
    default Float right() {
        return this.rightFloat();
    }
    
    default CharFloatPair right(final float r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharFloatPair right(final Float l) {
        return this.right((float)l);
    }
    
    default float secondFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float second() {
        return this.secondFloat();
    }
    
    default CharFloatPair second(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharFloatPair second(final Float l) {
        return this.second((float)l);
    }
    
    default float valueFloat() {
        return this.rightFloat();
    }
    
    @Deprecated
    default Float value() {
        return this.valueFloat();
    }
    
    default CharFloatPair value(final float r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharFloatPair value(final Float l) {
        return this.value((float)l);
    }
    
    default CharFloatPair of(final char left, final float right) {
        return new CharFloatImmutablePair(left, right);
    }
    
    default Comparator<CharFloatPair> lexComparator() {
        return (x, y) -> {
            final int t = Character.compare(x.leftChar(), y.leftChar());
            if (t != 0) {
                return t;
            }
            else {
                return Float.compare(x.rightFloat(), y.rightFloat());
            }
        };
    }
}
