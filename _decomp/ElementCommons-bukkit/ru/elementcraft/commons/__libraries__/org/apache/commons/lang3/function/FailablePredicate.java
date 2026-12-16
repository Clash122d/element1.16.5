// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

import java.util.Objects;

@FunctionalInterface
public interface FailablePredicate<T, E extends Throwable>
{
    public static final FailablePredicate FALSE = t -> false;
    public static final FailablePredicate TRUE = t -> true;
    
    default <T, E extends Throwable> FailablePredicate<T, E> falsePredicate() {
        return FailablePredicate.FALSE;
    }
    
    default <T, E extends Throwable> FailablePredicate<T, E> truePredicate() {
        return FailablePredicate.TRUE;
    }
    
    default FailablePredicate<T, E> and(final FailablePredicate<? super T, E> other) {
        Objects.requireNonNull(other);
        return t -> this.test(t) && other.test(t);
    }
    
    default FailablePredicate<T, E> negate() {
        return t -> !this.test(t);
    }
    
    default FailablePredicate<T, E> or(final FailablePredicate<? super T, E> other) {
        Objects.requireNonNull(other);
        return t -> this.test(t) || other.test(t);
    }
    
    boolean test(final T p0) throws E, Throwable;
}
