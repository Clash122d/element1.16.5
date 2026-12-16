// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

import java.util.Objects;

@FunctionalInterface
public interface BooleanConsumer
{
    public static final BooleanConsumer NOP = t -> {};
    
    default BooleanConsumer nop() {
        return BooleanConsumer.NOP;
    }
    
    void accept(final boolean p0);
    
    default BooleanConsumer andThen(final BooleanConsumer after) {
        Objects.requireNonNull(after);
        return t -> {
            this.accept(t);
            after.accept(t);
        };
    }
}
