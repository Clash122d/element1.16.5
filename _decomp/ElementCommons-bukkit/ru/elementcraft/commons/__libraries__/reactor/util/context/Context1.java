// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.context;

import java.util.function.BiConsumer;
import java.util.AbstractMap;
import java.util.Map;
import java.util.stream.Stream;
import java.util.NoSuchElementException;
import java.util.Objects;

final class Context1 implements CoreContext
{
    final Object key;
    final Object value;
    
    Context1(final Object key, final Object value) {
        this.key = Objects.requireNonNull(key, "key");
        this.value = Objects.requireNonNull(value, "value");
    }
    
    @Override
    public Context put(final Object key, final Object value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        if (this.key.equals(key)) {
            return new Context1(key, value);
        }
        return new Context2(this.key, this.value, key, value);
    }
    
    @Override
    public Context delete(final Object key) {
        Objects.requireNonNull(key, "key");
        if (this.key.equals(key)) {
            return Context.empty();
        }
        return this;
    }
    
    @Override
    public boolean hasKey(final Object key) {
        return this.key.equals(key);
    }
    
    @Override
    public <T> T get(final Object key) {
        if (this.hasKey(key)) {
            return (T)this.value;
        }
        throw new NoSuchElementException("Context does not contain key: " + key);
    }
    
    @Override
    public Stream<Map.Entry<Object, Object>> stream() {
        return (Stream<Map.Entry<Object, Object>>)Stream.of(new AbstractMap.SimpleImmutableEntry(this.key, this.value));
    }
    
    @Override
    public void forEach(final BiConsumer<Object, Object> action) {
        action.accept(this.key, this.value);
    }
    
    @Override
    public Context putAllInto(final Context base) {
        return base.put(this.key, this.value);
    }
    
    @Override
    public void unsafePutAllInto(final ContextN other) {
        other.accept(this.key, this.value);
    }
    
    @Override
    public int size() {
        return 1;
    }
    
    @Override
    public String toString() {
        return "Context1{" + this.key + '=' + this.value + '}';
    }
}
