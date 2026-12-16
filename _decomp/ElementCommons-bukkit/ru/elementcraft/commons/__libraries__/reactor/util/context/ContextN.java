// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.context;

import java.util.function.Function;
import java.util.AbstractMap;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Objects;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.LinkedHashMap;

final class ContextN extends LinkedHashMap<Object, Object> implements CoreContext, BiConsumer<Object, Object>, Consumer<Map.Entry<Object, Object>>
{
    ContextN(final Object key1, final Object value1, final Object key2, final Object value2, final Object key3, final Object value3, final Object key4, final Object value4, final Object key5, final Object value5, final Object key6, final Object value6) {
        super(6, 1.0f);
        this.accept(key1, value1);
        this.accept(key2, value2);
        this.accept(key3, value3);
        this.accept(key4, value4);
        this.accept(key5, value5);
        this.accept(key6, value6);
    }
    
    ContextN(final Map<Object, Object> originalToCopy) {
        super(Objects.requireNonNull(originalToCopy, "originalToCopy"));
    }
    
    ContextN(final int initialCapacity) {
        super(initialCapacity, 1.0f);
    }
    
    @Override
    public void accept(final Object key, final Object value) {
        super.put(Objects.requireNonNull(key, "key"), Objects.requireNonNull(value, "value"));
    }
    
    @Override
    public void accept(final Map.Entry<Object, Object> entry) {
        this.accept(entry.getKey(), entry.getValue());
    }
    
    @Override
    public Context put(final Object key, final Object value) {
        final ContextN newContext = new ContextN(this);
        newContext.accept(key, value);
        return newContext;
    }
    
    @Override
    public Context delete(final Object key) {
        Objects.requireNonNull(key, "key");
        if (!this.hasKey(key)) {
            return this;
        }
        final int s = this.size() - 1;
        if (s == 5) {
            final Map.Entry<Object, Object>[] arr = new Map.Entry[s];
            int idx = 0;
            for (final Map.Entry<Object, Object> entry : this.entrySet()) {
                if (!entry.getKey().equals(key)) {
                    arr[idx] = entry;
                    ++idx;
                }
            }
            return new Context5(arr[0].getKey(), arr[0].getValue(), arr[1].getKey(), arr[1].getValue(), arr[2].getKey(), arr[2].getValue(), arr[3].getKey(), arr[3].getValue(), arr[4].getKey(), arr[4].getValue());
        }
        final ContextN newInstance = new ContextN(this);
        newInstance.remove(key);
        return newInstance;
    }
    
    @Override
    public boolean hasKey(final Object key) {
        return super.containsKey(key);
    }
    
    @Override
    public Object get(final Object key) {
        final Object o = super.get(key);
        if (o != null) {
            return o;
        }
        throw new NoSuchElementException("Context does not contain key: " + key);
    }
    
    @Nullable
    @Override
    public Object getOrDefault(final Object key, @Nullable final Object defaultValue) {
        final Object o = super.get(key);
        if (o != null) {
            return o;
        }
        return defaultValue;
    }
    
    @Override
    public Stream<Map.Entry<Object, Object>> stream() {
        return this.entrySet().stream().map((Function<? super Object, ? extends Map.Entry<Object, Object>>)SimpleImmutableEntry::new);
    }
    
    @Override
    public Context putAllInto(final Context base) {
        if (base instanceof CoreContext) {
            final ContextN newContext = new ContextN(base.size() + this.size());
            ((CoreContext)base).unsafePutAllInto(newContext);
            newContext.putAll((Map<?, ?>)this);
            return newContext;
        }
        final Context[] holder = { base };
        this.forEach((k, v) -> holder[0] = holder[0].put(k, v));
        return holder[0];
    }
    
    @Override
    public void unsafePutAllInto(final ContextN other) {
        other.putAll((Map<?, ?>)this);
    }
    
    @Override
    public void putAll(final Map<?, ?> m) {
        super.putAll(m);
    }
    
    @Override
    public Context putAll(final ContextView other) {
        if (other.isEmpty()) {
            return this;
        }
        final ContextN newContext = new ContextN(this);
        if (other instanceof CoreContext) {
            final CoreContext coreContext = (CoreContext)other;
            coreContext.unsafePutAllInto(newContext);
        }
        else {
            other.stream().sequential().forEach(newContext);
        }
        return newContext;
    }
    
    @Override
    public Context putAllMap(final Map<?, ?> from) {
        if (from.isEmpty()) {
            return this;
        }
        final ContextN newContext = new ContextN(this);
        from.forEach(newContext);
        return newContext;
    }
    
    @Override
    public String toString() {
        return "ContextN" + super.toString();
    }
}
