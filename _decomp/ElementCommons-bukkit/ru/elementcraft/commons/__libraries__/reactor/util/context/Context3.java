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

final class Context3 implements CoreContext
{
    final Object key1;
    final Object value1;
    final Object key2;
    final Object value2;
    final Object key3;
    final Object value3;
    
    Context3(final Object key1, final Object value1, final Object key2, final Object value2, final Object key3, final Object value3) {
        if (Objects.requireNonNull(key1, "key1").equals(key2) || key1.equals(key3)) {
            throw new IllegalArgumentException("Key #1 (" + key1 + ") is duplicated");
        }
        if (Objects.requireNonNull(key2, "key2").equals(key3)) {
            throw new IllegalArgumentException("Key #2 (" + key2 + ") is duplicated");
        }
        this.key1 = key1;
        this.value1 = Objects.requireNonNull(value1, "value1");
        this.key2 = key2;
        this.value2 = Objects.requireNonNull(value2, "value2");
        this.key3 = Objects.requireNonNull(key3, "key3");
        this.value3 = Objects.requireNonNull(value3, "value3");
    }
    
    @Override
    public Context put(final Object key, final Object value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        if (this.key1.equals(key)) {
            return new Context3(key, value, this.key2, this.value2, this.key3, this.value3);
        }
        if (this.key2.equals(key)) {
            return new Context3(this.key1, this.value1, key, value, this.key3, this.value3);
        }
        if (this.key3.equals(key)) {
            return new Context3(this.key1, this.value1, this.key2, this.value2, key, value);
        }
        return new Context4(this.key1, this.value1, this.key2, this.value2, this.key3, this.value3, key, value);
    }
    
    @Override
    public Context delete(final Object key) {
        Objects.requireNonNull(key, "key");
        if (this.key1.equals(key)) {
            return new Context2(this.key2, this.value2, this.key3, this.value3);
        }
        if (this.key2.equals(key)) {
            return new Context2(this.key1, this.value1, this.key3, this.value3);
        }
        if (this.key3.equals(key)) {
            return new Context2(this.key1, this.value1, this.key2, this.value2);
        }
        return this;
    }
    
    @Override
    public boolean hasKey(final Object key) {
        return this.key1.equals(key) || this.key2.equals(key) || this.key3.equals(key);
    }
    
    @Override
    public <T> T get(final Object key) {
        if (this.key1.equals(key)) {
            return (T)this.value1;
        }
        if (this.key2.equals(key)) {
            return (T)this.value2;
        }
        if (this.key3.equals(key)) {
            return (T)this.value3;
        }
        throw new NoSuchElementException("Context does not contain key: " + key);
    }
    
    @Override
    public int size() {
        return 3;
    }
    
    @Override
    public Stream<Map.Entry<Object, Object>> stream() {
        return (Stream<Map.Entry<Object, Object>>)Stream.of((Map.Entry[])new Map.Entry[] { new AbstractMap.SimpleImmutableEntry(this.key1, this.value1), new AbstractMap.SimpleImmutableEntry(this.key2, this.value2), new AbstractMap.SimpleImmutableEntry(this.key3, this.value3) });
    }
    
    @Override
    public void forEach(final BiConsumer<Object, Object> action) {
        action.accept(this.key1, this.value1);
        action.accept(this.key2, this.value2);
        action.accept(this.key3, this.value3);
    }
    
    @Override
    public Context putAllInto(final Context base) {
        return base.put(this.key1, this.value1).put(this.key2, this.value2).put(this.key3, this.value3);
    }
    
    @Override
    public void unsafePutAllInto(final ContextN other) {
        other.accept(this.key1, this.value1);
        other.accept(this.key2, this.value2);
        other.accept(this.key3, this.value3);
    }
    
    @Override
    public String toString() {
        return "Context3{" + this.key1 + '=' + this.value1 + ", " + this.key2 + '=' + this.value2 + ", " + this.key3 + '=' + this.value3 + '}';
    }
}
