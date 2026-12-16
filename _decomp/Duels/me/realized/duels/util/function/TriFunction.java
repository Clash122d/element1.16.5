// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.function;

import java.util.Objects;
import java.util.function.Function;

@FunctionalInterface
public interface TriFunction<S, T, U, R>
{
    R apply(final S s, final T t, final U u);
    
    default <V> TriFunction<S, T, U, V> andThen(final Function<? super R, ? extends V> after) {
        Objects.requireNonNull(after);
        return (s, t, u) -> after.apply(this.apply(s, t, u));
    }
}
