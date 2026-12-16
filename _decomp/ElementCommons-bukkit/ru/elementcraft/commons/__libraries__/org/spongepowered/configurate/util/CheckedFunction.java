// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util;

import java.util.Objects;
import java.util.function.Function;

@FunctionalInterface
public interface CheckedFunction<I, O, E extends Exception>
{
    O apply(final I one) throws E, Exception;
    
    default <I, O> CheckedFunction<I, O, RuntimeException> from(final Function<I, O> func) {
        final Function<I, O> obj = Objects.requireNonNull(func, "func");
        Objects.requireNonNull(obj);
        return (CheckedFunction<I, O, RuntimeException>)obj::apply;
    }
}
