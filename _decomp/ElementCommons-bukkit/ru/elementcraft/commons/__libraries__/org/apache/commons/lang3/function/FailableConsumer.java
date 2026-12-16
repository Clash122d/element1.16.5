// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

import java.util.function.Function;
import java.util.Objects;

@FunctionalInterface
public interface FailableConsumer<T, E extends Throwable>
{
    public static final FailableConsumer NOP = identity::apply;
    
    default <T, E extends Throwable> FailableConsumer<T, E> nop() {
        return FailableConsumer.NOP;
    }
    
    void accept(final T p0) throws E, Throwable;
    
    default FailableConsumer<T, E> andThen(final FailableConsumer<? super T, E> after) {
        Objects.requireNonNull(after);
        return t -> {
            this.accept(t);
            after.accept(t);
        };
    }
    
    default static {
        final Function<Object, Object> identity = Function.identity();
        Objects.requireNonNull(identity);
    }
}
