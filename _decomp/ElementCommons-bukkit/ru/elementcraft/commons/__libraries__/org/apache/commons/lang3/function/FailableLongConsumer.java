// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

import java.util.Objects;

@FunctionalInterface
public interface FailableLongConsumer<E extends Throwable>
{
    public static final FailableLongConsumer NOP = t -> {};
    
    default <E extends Throwable> FailableLongConsumer<E> nop() {
        return FailableLongConsumer.NOP;
    }
    
    void accept(final long p0) throws E, Throwable;
    
    default FailableLongConsumer<E> andThen(final FailableLongConsumer<E> after) {
        Objects.requireNonNull(after);
        return t -> {
            this.accept(t);
            after.accept(t);
        };
    }
}
