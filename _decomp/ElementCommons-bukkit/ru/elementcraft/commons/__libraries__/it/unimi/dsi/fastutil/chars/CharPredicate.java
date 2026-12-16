// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

@FunctionalInterface
public interface CharPredicate extends Predicate<Character>, IntPredicate
{
    boolean test(final char p0);
    
    @Deprecated
    default boolean test(final int t) {
        return this.test(SafeMath.safeIntToChar(t));
    }
    
    @Deprecated
    default boolean test(final Character t) {
        return this.test((char)t);
    }
    
    default CharPredicate and(final CharPredicate other) {
        Objects.requireNonNull(other);
        return t -> this.test(t) && other.test(t);
    }
    
    default CharPredicate and(final IntPredicate other) {
        CharPredicate other2;
        if (other instanceof CharPredicate) {
            other2 = (CharPredicate)other;
        }
        else {
            Objects.requireNonNull(other);
            other2 = other::test;
        }
        return this.and(other2);
    }
    
    @Deprecated
    default Predicate<Character> and(final Predicate<? super Character> other) {
        return super.and(other);
    }
    
    default CharPredicate negate() {
        return t -> !this.test(t);
    }
    
    default CharPredicate or(final CharPredicate other) {
        Objects.requireNonNull(other);
        return t -> this.test(t) || other.test(t);
    }
    
    default CharPredicate or(final IntPredicate other) {
        CharPredicate other2;
        if (other instanceof CharPredicate) {
            other2 = (CharPredicate)other;
        }
        else {
            Objects.requireNonNull(other);
            other2 = other::test;
        }
        return this.or(other2);
    }
    
    @Deprecated
    default Predicate<Character> or(final Predicate<? super Character> other) {
        return super.or(other);
    }
}
