// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface CharIntPair extends Pair<Character, Integer>
{
    char leftChar();
    
    @Deprecated
    default Character left() {
        return this.leftChar();
    }
    
    default CharIntPair left(final char l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharIntPair left(final Character l) {
        return this.left((char)l);
    }
    
    default char firstChar() {
        return this.leftChar();
    }
    
    @Deprecated
    default Character first() {
        return this.firstChar();
    }
    
    default CharIntPair first(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharIntPair first(final Character l) {
        return this.first((char)l);
    }
    
    default char keyChar() {
        return this.firstChar();
    }
    
    @Deprecated
    default Character key() {
        return this.keyChar();
    }
    
    default CharIntPair key(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharIntPair key(final Character l) {
        return this.key((char)l);
    }
    
    int rightInt();
    
    @Deprecated
    default Integer right() {
        return this.rightInt();
    }
    
    default CharIntPair right(final int r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharIntPair right(final Integer l) {
        return this.right((int)l);
    }
    
    default int secondInt() {
        return this.rightInt();
    }
    
    @Deprecated
    default Integer second() {
        return this.secondInt();
    }
    
    default CharIntPair second(final int r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharIntPair second(final Integer l) {
        return this.second((int)l);
    }
    
    default int valueInt() {
        return this.rightInt();
    }
    
    @Deprecated
    default Integer value() {
        return this.valueInt();
    }
    
    default CharIntPair value(final int r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharIntPair value(final Integer l) {
        return this.value((int)l);
    }
    
    default CharIntPair of(final char left, final int right) {
        return new CharIntImmutablePair(left, right);
    }
    
    default Comparator<CharIntPair> lexComparator() {
        return (x, y) -> {
            final int t = Character.compare(x.leftChar(), y.leftChar());
            if (t != 0) {
                return t;
            }
            else {
                return Integer.compare(x.rightInt(), y.rightInt());
            }
        };
    }
}
