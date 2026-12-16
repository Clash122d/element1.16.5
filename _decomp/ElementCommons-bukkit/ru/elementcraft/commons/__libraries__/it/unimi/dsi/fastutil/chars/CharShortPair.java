// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface CharShortPair extends Pair<Character, Short>
{
    char leftChar();
    
    @Deprecated
    default Character left() {
        return this.leftChar();
    }
    
    default CharShortPair left(final char l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharShortPair left(final Character l) {
        return this.left((char)l);
    }
    
    default char firstChar() {
        return this.leftChar();
    }
    
    @Deprecated
    default Character first() {
        return this.firstChar();
    }
    
    default CharShortPair first(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharShortPair first(final Character l) {
        return this.first((char)l);
    }
    
    default char keyChar() {
        return this.firstChar();
    }
    
    @Deprecated
    default Character key() {
        return this.keyChar();
    }
    
    default CharShortPair key(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharShortPair key(final Character l) {
        return this.key((char)l);
    }
    
    short rightShort();
    
    @Deprecated
    default Short right() {
        return this.rightShort();
    }
    
    default CharShortPair right(final short r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharShortPair right(final Short l) {
        return this.right((short)l);
    }
    
    default short secondShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short second() {
        return this.secondShort();
    }
    
    default CharShortPair second(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharShortPair second(final Short l) {
        return this.second((short)l);
    }
    
    default short valueShort() {
        return this.rightShort();
    }
    
    @Deprecated
    default Short value() {
        return this.valueShort();
    }
    
    default CharShortPair value(final short r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharShortPair value(final Short l) {
        return this.value((short)l);
    }
    
    default CharShortPair of(final char left, final short right) {
        return new CharShortImmutablePair(left, right);
    }
    
    default Comparator<CharShortPair> lexComparator() {
        return (x, y) -> {
            final int t = Character.compare(x.leftChar(), y.leftChar());
            if (t != 0) {
                return t;
            }
            else {
                return Short.compare(x.rightShort(), y.rightShort());
            }
        };
    }
}
