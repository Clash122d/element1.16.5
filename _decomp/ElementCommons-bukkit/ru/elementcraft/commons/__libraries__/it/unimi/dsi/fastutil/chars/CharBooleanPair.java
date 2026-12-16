// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface CharBooleanPair extends Pair<Character, Boolean>
{
    char leftChar();
    
    @Deprecated
    default Character left() {
        return this.leftChar();
    }
    
    default CharBooleanPair left(final char l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharBooleanPair left(final Character l) {
        return this.left((char)l);
    }
    
    default char firstChar() {
        return this.leftChar();
    }
    
    @Deprecated
    default Character first() {
        return this.firstChar();
    }
    
    default CharBooleanPair first(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharBooleanPair first(final Character l) {
        return this.first((char)l);
    }
    
    default char keyChar() {
        return this.firstChar();
    }
    
    @Deprecated
    default Character key() {
        return this.keyChar();
    }
    
    default CharBooleanPair key(final char l) {
        return this.left(l);
    }
    
    @Deprecated
    default CharBooleanPair key(final Character l) {
        return this.key((char)l);
    }
    
    boolean rightBoolean();
    
    @Deprecated
    default Boolean right() {
        return this.rightBoolean();
    }
    
    default CharBooleanPair right(final boolean r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default CharBooleanPair right(final Boolean l) {
        return this.right((boolean)l);
    }
    
    default boolean secondBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean second() {
        return this.secondBoolean();
    }
    
    default CharBooleanPair second(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharBooleanPair second(final Boolean l) {
        return this.second((boolean)l);
    }
    
    default boolean valueBoolean() {
        return this.rightBoolean();
    }
    
    @Deprecated
    default Boolean value() {
        return this.valueBoolean();
    }
    
    default CharBooleanPair value(final boolean r) {
        return this.right(r);
    }
    
    @Deprecated
    default CharBooleanPair value(final Boolean l) {
        return this.value((boolean)l);
    }
    
    default CharBooleanPair of(final char left, final boolean right) {
        return new CharBooleanImmutablePair(left, right);
    }
    
    default Comparator<CharBooleanPair> lexComparator() {
        return (x, y) -> {
            final int t = Character.compare(x.leftChar(), y.leftChar());
            if (t != 0) {
                return t;
            }
            else {
                return Boolean.compare(x.rightBoolean(), y.rightBoolean());
            }
        };
    }
}
