// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import java.util.Objects;
import java.util.function.Function;

@FunctionalInterface
public interface ContextCalculator<T>
{
    default <T> ContextCalculator<T> forSingleContext(final String key, final Function<T, String> valueFunction) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(valueFunction, "valueFunction");
        return (target, consumer) -> {
            final String value = valueFunction.apply(target);
            if (value != null) {
                consumer.accept(key, value);
            }
        };
    }
    
    void calculate(final T p0, final ContextConsumer p1);
    
    default ContextSet estimatePotentialContexts() {
        return ImmutableContextSet.empty();
    }
}
