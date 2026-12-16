// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.context;

import java.util.function.BiConsumer;
import java.util.Map;
import java.util.stream.Stream;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.NoSuchElementException;

public interface ContextView
{
     <T> T get(final Object p0);
    
    default <T> T get(final Class<T> key) {
        final T v = this.get((Object)key);
        if (key.isInstance(v)) {
            return v;
        }
        throw new NoSuchElementException("Context does not contain a value of type " + key.getName());
    }
    
    @Nullable
    default <T> T getOrDefault(final Object key, @Nullable final T defaultValue) {
        if (!this.hasKey(key)) {
            return defaultValue;
        }
        return this.get(key);
    }
    
    default <T> Optional<T> getOrEmpty(final Object key) {
        if (this.hasKey(key)) {
            return Optional.of(this.get(key));
        }
        return Optional.empty();
    }
    
    boolean hasKey(final Object p0);
    
    default boolean isEmpty() {
        return this.size() == 0;
    }
    
    int size();
    
    Stream<Map.Entry<Object, Object>> stream();
    
    default void forEach(final BiConsumer<Object, Object> action) {
        this.stream().forEach(entry -> action.accept(entry.getKey(), entry.getValue()));
    }
}
