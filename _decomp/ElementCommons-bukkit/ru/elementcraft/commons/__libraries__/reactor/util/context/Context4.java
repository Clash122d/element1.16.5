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

final class Context4 implements CoreContext
{
    final Object key1;
    final Object value1;
    final Object key2;
    final Object value2;
    final Object key3;
    final Object value3;
    final Object key4;
    final Object value4;
    
    static void checkKeys(final Object... keys) {
        final int size = keys.length;
        for (int i = 0; i < size - 1; ++i) {
            final Object key = Objects.requireNonNull(keys[i], "key" + (i + 1));
            for (int j = i + 1; j < size; ++j) {
                final Object otherKey = keys[j];
                if (key.equals(otherKey)) {
                    throw new IllegalArgumentException("Key #" + (i + 1) + " (" + key + ") is duplicated");
                }
            }
        }
        if (size != 0) {
            Objects.requireNonNull(keys[size - 1], "key" + size);
        }
    }
    
    Context4(final Object key1, final Object value1, final Object key2, final Object value2, final Object key3, final Object value3, final Object key4, final Object value4) {
        checkKeys(key1, key2, key3, key4);
        this.key1 = Objects.requireNonNull(key1, "key1");
        this.value1 = Objects.requireNonNull(value1, "value1");
        this.key2 = Objects.requireNonNull(key2, "key2");
        this.value2 = Objects.requireNonNull(value2, "value2");
        this.key3 = Objects.requireNonNull(key3, "key3");
        this.value3 = Objects.requireNonNull(value3, "value3");
        this.key4 = Objects.requireNonNull(key4, "key4");
        this.value4 = Objects.requireNonNull(value4, "value4");
    }
    
    @Override
    public Context put(final Object key, final Object value) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        if (this.key1.equals(key)) {
            return new Context4(key, value, this.key2, this.value2, this.key3, this.value3, this.key4, this.value4);
        }
        if (this.key2.equals(key)) {
            return new Context4(this.key1, this.value1, key, value, this.key3, this.value3, this.key4, this.value4);
        }
        if (this.key3.equals(key)) {
            return new Context4(this.key1, this.value1, this.key2, this.value2, key, value, this.key4, this.value4);
        }
        if (this.key4.equals(key)) {
            return new Context4(this.key1, this.value1, this.key2, this.value2, this.key3, this.value3, key, value);
        }
        return new Context5(this.key1, this.value1, this.key2, this.value2, this.key3, this.value3, this.key4, this.value4, key, value);
    }
    
    @Override
    public Context delete(final Object key) {
        Objects.requireNonNull(key, "key");
        if (this.key1.equals(key)) {
            return new Context3(this.key2, this.value2, this.key3, this.value3, this.key4, this.value4);
        }
        if (this.key2.equals(key)) {
            return new Context3(this.key1, this.value1, this.key3, this.value3, this.key4, this.value4);
        }
        if (this.key3.equals(key)) {
            return new Context3(this.key1, this.value1, this.key2, this.value2, this.key4, this.value4);
        }
        if (this.key4.equals(key)) {
            return new Context3(this.key1, this.value1, this.key2, this.value2, this.key3, this.value3);
        }
        return this;
    }
    
    @Override
    public boolean hasKey(final Object key) {
        return this.key1.equals(key) || this.key2.equals(key) || this.key3.equals(key) || this.key4.equals(key);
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
        if (this.key4.equals(key)) {
            return (T)this.value4;
        }
        throw new NoSuchElementException("Context does not contain key: " + key);
    }
    
    @Override
    public int size() {
        return 4;
    }
    
    @Override
    public Stream<Map.Entry<Object, Object>> stream() {
        return (Stream<Map.Entry<Object, Object>>)Stream.of((Map.Entry[])new Map.Entry[] { new AbstractMap.SimpleImmutableEntry(this.key1, this.value1), new AbstractMap.SimpleImmutableEntry(this.key2, this.value2), new AbstractMap.SimpleImmutableEntry(this.key3, this.value3), new AbstractMap.SimpleImmutableEntry(this.key4, this.value4) });
    }
    
    @Override
    public void forEach(final BiConsumer<Object, Object> action) {
        action.accept(this.key1, this.value1);
        action.accept(this.key2, this.value2);
        action.accept(this.key3, this.value3);
        action.accept(this.key4, this.value4);
    }
    
    @Override
    public Context putAllInto(final Context base) {
        return base.put(this.key1, this.value1).put(this.key2, this.value2).put(this.key3, this.value3).put(this.key4, this.value4);
    }
    
    @Override
    public void unsafePutAllInto(final ContextN other) {
        other.accept(this.key1, this.value1);
        other.accept(this.key2, this.value2);
        other.accept(this.key3, this.value3);
        other.accept(this.key4, this.value4);
    }
    
    @Override
    public String toString() {
        return "Context4{" + this.key1 + '=' + this.value1 + ", " + this.key2 + '=' + this.value2 + ", " + this.key3 + '=' + this.value3 + ", " + this.key4 + '=' + this.value4 + '}';
    }
}
