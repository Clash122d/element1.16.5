// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans;

import java.util.Objects;
import java.util.function.Consumer;

@FunctionalInterface
public interface BooleanConsumer extends Consumer<Boolean>
{
    void accept(final boolean p0);
    
    @Deprecated
    default void accept(final Boolean t) {
        this.accept((boolean)t);
    }
    
    default BooleanConsumer andThen(final BooleanConsumer after) {
        Objects.requireNonNull(after);
        return t -> {
            this.accept(t);
            after.accept(t);
        };
    }
    
    @Deprecated
    default Consumer<Boolean> andThen(final Consumer<? super Boolean> after) {
        return super.andThen(after);
    }
}
