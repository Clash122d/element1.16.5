// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Consumer;

public class Consumers
{
    private static final Consumer NOP;
    
    public static <T> void accept(final Consumer<T> consumer, final T object) {
        if (consumer != null) {
            consumer.accept(object);
        }
    }
    
    public static <T> Consumer<T> nop() {
        return Consumers.NOP;
    }
    
    private Consumers() {
    }
    
    static {
        final Function<Object, Object> identity = Function.identity();
        Objects.requireNonNull(identity);
        NOP = identity::apply;
    }
}
