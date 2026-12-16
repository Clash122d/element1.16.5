// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util;

import java.util.Objects;
import java.util.function.Consumer;

@FunctionalInterface
public interface CheckedConsumer<V, E extends Throwable>
{
    void accept(final V value) throws E, Throwable;
    
    default <V> CheckedConsumer<V, RuntimeException> from(final Consumer<V> consumer) {
        Objects.requireNonNull(consumer);
        return consumer::accept;
    }
}
