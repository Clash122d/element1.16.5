// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Objects;
import java.util.function.Consumer;

@FunctionalInterface
public interface DoubleConsumer extends Consumer<Double>, java.util.function.DoubleConsumer
{
    @Deprecated
    default void accept(final Double t) {
        this.accept(t);
    }
    
    default DoubleConsumer andThen(final java.util.function.DoubleConsumer after) {
        Objects.requireNonNull(after);
        return t -> {
            this.accept(t);
            after.accept(t);
        };
    }
    
    default DoubleConsumer andThen(final DoubleConsumer after) {
        return this.andThen((java.util.function.DoubleConsumer)after);
    }
    
    @Deprecated
    default Consumer<Double> andThen(final Consumer<? super Double> after) {
        return super.andThen(after);
    }
}
