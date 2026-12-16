// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.context;

import java.util.function.BiConsumer;
import java.util.Map;
import java.util.stream.Stream;
import java.util.NoSuchElementException;
import java.util.Objects;

final class Context0 implements CoreContext
{
    static final Context0 INSTANCE;
    
    @Override
    public Context put(final Object key, final Object value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        return new Context1(key, value);
    }
    
    @Override
    public Context delete(final Object key) {
        return this;
    }
    
    @Override
    public <T> T get(final Object key) {
        throw new NoSuchElementException("Context is empty");
    }
    
    @Override
    public boolean hasKey(final Object key) {
        return false;
    }
    
    @Override
    public int size() {
        return 0;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public String toString() {
        return "Context0{}";
    }
    
    @Override
    public Stream<Map.Entry<Object, Object>> stream() {
        return Stream.empty();
    }
    
    @Override
    public void forEach(final BiConsumer<Object, Object> action) {
    }
    
    @Override
    public Context putAllInto(final Context base) {
        return base;
    }
    
    @Override
    public void unsafePutAllInto(final ContextN other) {
    }
    
    static {
        INSTANCE = new Context0();
    }
}
