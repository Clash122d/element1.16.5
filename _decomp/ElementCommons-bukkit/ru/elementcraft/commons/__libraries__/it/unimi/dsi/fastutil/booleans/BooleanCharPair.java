// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.Pair;

public interface BooleanCharPair extends Pair<Boolean, Character>
{
    boolean leftBoolean();
    
    @Deprecated
    default Boolean left() {
        return this.leftBoolean();
    }
    
    default BooleanCharPair left(final boolean l) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanCharPair left(final Boolean l) {
        return this.left((boolean)l);
    }
    
    default boolean firstBoolean() {
        return this.leftBoolean();
    }
    
    @Deprecated
    default Boolean first() {
        return this.firstBoolean();
    }
    
    default BooleanCharPair first(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanCharPair first(final Boolean l) {
        return this.first((boolean)l);
    }
    
    default boolean keyBoolean() {
        return this.firstBoolean();
    }
    
    @Deprecated
    default Boolean key() {
        return this.keyBoolean();
    }
    
    default BooleanCharPair key(final boolean l) {
        return this.left(l);
    }
    
    @Deprecated
    default BooleanCharPair key(final Boolean l) {
        return this.key((boolean)l);
    }
    
    char rightChar();
    
    @Deprecated
    default Character right() {
        return this.rightChar();
    }
    
    default BooleanCharPair right(final char r) {
        throw new UnsupportedOperationException();
    }
    
    @Deprecated
    default BooleanCharPair right(final Character l) {
        return this.right((char)l);
    }
    
    default char secondChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character second() {
        return this.secondChar();
    }
    
    default BooleanCharPair second(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanCharPair second(final Character l) {
        return this.second((char)l);
    }
    
    default char valueChar() {
        return this.rightChar();
    }
    
    @Deprecated
    default Character value() {
        return this.valueChar();
    }
    
    default BooleanCharPair value(final char r) {
        return this.right(r);
    }
    
    @Deprecated
    default BooleanCharPair value(final Character l) {
        return this.value((char)l);
    }
    
    default BooleanCharPair of(final boolean left, final char right) {
        return new BooleanCharImmutablePair(left, right);
    }
    
    default Comparator<BooleanCharPair> lexComparator() {
        return (x, y) -> {
            final int t = Boolean.compare(x.leftBoolean(), y.leftBoolean());
            if (t != 0) {
                return t;
            }
            else {
                return Character.compare(x.rightChar(), y.rightChar());
            }
        };
    }
}
