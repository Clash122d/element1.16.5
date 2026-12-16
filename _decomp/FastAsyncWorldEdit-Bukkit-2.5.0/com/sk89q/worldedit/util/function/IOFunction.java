// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.function;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.function.Function;

@FunctionalInterface
public interface IOFunction<T, R>
{
    default <T, R> Function<T, R> unchecked(final IOFunction<T, R> function) {
        return (Function<T, R>)(param -> {
            try {
                return function.apply(param);
            }
            catch (final IOException e) {
                throw new UncheckedIOException(e);
            }
        });
    }
    
    R apply(final T param) throws IOException;
}
