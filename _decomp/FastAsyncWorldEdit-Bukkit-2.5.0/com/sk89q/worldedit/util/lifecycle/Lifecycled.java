// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.lifecycle;

import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.Optional;

public interface Lifecycled<T>
{
    Optional<T> value();
    
    default T valueOrThrow() throws IllegalStateException {
        return this.value().orElseThrow(() -> new IllegalStateException("Currently invalid"));
    }
    
    default boolean isValid() {
        return this.value().isPresent();
    }
    
    Events<T> events();
    
    default <U> Lifecycled<U> map(final Function<T, U> mapper) {
        return new MapLifecycled<Object, U>(this, mapper);
    }
    
    default Lifecycled<T> filter(final Predicate<T> filterer) {
        final SimpleLifecycled<T> downstream = SimpleLifecycled.invalid();
        this.events().onInvalidated(downstream, (d, lifecycled) -> d.invalidate());
        this.events().onNewValue(downstream, (d, lifecycled) -> {
            final T value = (T)lifecycled.valueOrThrow();
            if (filterer.test(value)) {
                d.newValue(value);
            }
            return;
        });
        return downstream;
    }
    
    default <U> Lifecycled<U> flatMap(final Function<T, Lifecycled<U>> mapper) {
        return new FlatMapLifecycled<Object, U>(this, mapper);
    }
    
    public interface Events<T>
    {
         <O> void onNewValue(final O owner, final BiConsumer<O, ? super Lifecycled<T>> callback);
        
         <O> void onInvalidated(final O owner, final BiConsumer<O, ? super Lifecycled<T>> callback);
    }
}
