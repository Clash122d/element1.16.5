// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.function;

import java.util.function.Function;

@FunctionalInterface
public interface ThrowingFunction<T, R, E extends Throwable>
{
    R apply(final T p0) throws E, Throwable;
    
    default <T, S extends Exception> ThrowingFunction<T, T, S> identity() {
        return (ThrowingFunction<T, T, S>)(t -> t);
    }
    
    default <T, R, E extends Throwable> Function<T, R> asFunction(final ThrowingFunction<T, R, E> function, final Function<E, R> exceptionHandler) {
        return (Function<T, R>)(value -> {
            try {
                return function.apply(value);
            }
            catch (final Throwable exception) {
                return exceptionHandler.apply(exception);
            }
        });
    }
}
