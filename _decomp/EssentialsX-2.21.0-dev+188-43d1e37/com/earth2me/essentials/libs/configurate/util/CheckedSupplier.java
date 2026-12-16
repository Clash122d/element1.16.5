// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.util;

import java.util.Objects;
import java.util.function.Supplier;

@FunctionalInterface
public interface CheckedSupplier<V, E extends Throwable>
{
    V get() throws E, Throwable;
    
    default <V> CheckedSupplier<V, RuntimeException> from(final Supplier<V> consumer) {
        Objects.requireNonNull(consumer);
        return consumer::get;
    }
}
