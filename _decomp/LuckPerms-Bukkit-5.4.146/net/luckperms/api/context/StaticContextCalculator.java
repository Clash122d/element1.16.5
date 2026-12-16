// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import java.util.Objects;
import java.util.function.Supplier;

@FunctionalInterface
public interface StaticContextCalculator extends ContextCalculator<Object>
{
    default StaticContextCalculator forSingleContext(final String key, final Supplier<String> valueFunction) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(valueFunction, "valueFunction");
        return consumer -> {
            final String value = valueFunction.get();
            if (value != null) {
                consumer.accept(key, value);
            }
        };
    }
    
    void calculate(final ContextConsumer p0);
    
    default void calculate(final Object target, final ContextConsumer consumer) {
        this.calculate(consumer);
    }
}
