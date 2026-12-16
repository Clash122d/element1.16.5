// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface CharLongPair extends Pair<Character, Long>
{
    char leftChar();
    
    @Deprecated
    default Character left() {
        return this.leftChar();
    }
    
    default CharLongPair left(final char l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharLongPair left(final Character l) {
        return this.left((char)l);
    }
    
    default char firstChar() {
        return this.leftChar();
    }
    
    @Deprecated
    default Character first() {
        return this.firstChar();
    }
    
    default CharLongPair first(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharLongPair first(final Character l) {
        return this.first((char)l);
    }
    
    default char keyChar() {
        return this.firstChar();
    }
    
    @Deprecated
    default Character key() {
        return this.keyChar();
    }
    
    default CharLongPair key(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharLongPair key(final Character l) {
        return this.key((char)l);
    }
    
    long rightLong();
    
    @Deprecated
    default Long right() {
        return this.rightLong();
    }
    
    default CharLongPair right(final long r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharLongPair right(final Long l) {
        return this.right((long)l);
    }
    
    default long secondLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long second() {
        return this.secondLong();
    }
    
    default CharLongPair second(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharLongPair second(final Long l) {
        return this.second((long)l);
    }
    
    default long valueLong() {
        return this.rightLong();
    }
    
    @Deprecated
    default Long value() {
        return this.valueLong();
    }
    
    default CharLongPair value(final long r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharLongPair value(final Long l) {
        return this.value((long)l);
    }
    
    default CharLongPair of(final char left, final long right) {
        return new CharLongImmutablePair(left, right);
    }
    
    default Comparator<CharLongPair> lexComparator() {
        return (x, y) -> {
            final int t = Character.compare(x.leftChar(), y.leftChar());
            if (t != 0) {
                return t;
            }
            else {
                return Long.compare(x.rightLong(), y.rightLong());
            }
        };
    }
}
