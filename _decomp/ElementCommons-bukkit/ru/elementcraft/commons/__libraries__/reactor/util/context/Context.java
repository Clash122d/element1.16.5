// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.context;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Objects;
import java.util.Map;

public interface Context extends ContextView
{
    default Context empty() {
        return Context0.INSTANCE;
    }
    
    default Context of(final Object key, final Object value) {
        return new Context1(key, value);
    }
    
    default Context of(final Object key1, final Object value1, final Object key2, final Object value2) {
        return new Context2(key1, value1, key2, value2);
    }
    
    default Context of(final Object key1, final Object value1, final Object key2, final Object value2, final Object key3, final Object value3) {
        return new Context3(key1, value1, key2, value2, key3, value3);
    }
    
    default Context of(final Object key1, final Object value1, final Object key2, final Object value2, final Object key3, final Object value3, final Object key4, final Object value4) {
        return new Context4(key1, value1, key2, value2, key3, value3, key4, value4);
    }
    
    default Context of(final Object key1, final Object value1, final Object key2, final Object value2, final Object key3, final Object value3, final Object key4, final Object value4, final Object key5, final Object value5) {
        return new Context5(key1, value1, key2, value2, key3, value3, key4, value4, key5, value5);
    }
    
    default Context of(final Map<?, ?> map) {
        final int size = Objects.requireNonNull(map, "map").size();
        if (size == 0) {
            return empty();
        }
        if (size <= 5) {
            final Map.Entry[] entries = map.entrySet().toArray(new Map.Entry[size]);
            switch (size) {
                case 1: {
                    return new Context1(entries[0].getKey(), entries[0].getValue());
                }
                case 2: {
                    return new Context2(entries[0].getKey(), entries[0].getValue(), entries[1].getKey(), entries[1].getValue());
                }
                case 3: {
                    return new Context3(entries[0].getKey(), entries[0].getValue(), entries[1].getKey(), entries[1].getValue(), entries[2].getKey(), entries[2].getValue());
                }
                case 4: {
                    return new Context4(entries[0].getKey(), entries[0].getValue(), entries[1].getKey(), entries[1].getValue(), entries[2].getKey(), entries[2].getValue(), entries[3].getKey(), entries[3].getValue());
                }
                case 5: {
                    return new Context5(entries[0].getKey(), entries[0].getValue(), entries[1].getKey(), entries[1].getValue(), entries[2].getKey(), entries[2].getValue(), entries[3].getKey(), entries[3].getValue(), entries[4].getKey(), entries[4].getValue());
                }
            }
        }
        map.forEach((key, value) -> {
            Objects.requireNonNull(key, "null key found");
            if (value == null) {
                new NullPointerException("null value for key " + key);
                throw;
            }
            else {
                return;
            }
        });
        final Map<Object, Object> generifiedMap = (Map<Object, Object>)map;
        return new ContextN(generifiedMap);
    }
    
    default Context of(final ContextView contextView) {
        Objects.requireNonNull(contextView, "contextView");
        if (contextView instanceof Context) {
            return (Context)contextView;
        }
        return empty().putAll(contextView);
    }
    
    default ContextView readOnly() {
        return this;
    }
    
    Context put(final Object p0, final Object p1);
    
    default Context putNonNull(final Object key, @Nullable final Object valueOrNull) {
        if (valueOrNull != null) {
            return this.put(key, valueOrNull);
        }
        return this;
    }
    
    Context delete(final Object p0);
    
    default Context putAll(final ContextView other) {
        if (other.isEmpty()) {
            return this;
        }
        if (other instanceof CoreContext) {
            final CoreContext coreContext = (CoreContext)other;
            return coreContext.putAllInto(this);
        }
        final ContextN newContext = new ContextN(this.size() + other.size());
        this.stream().sequential().forEach(newContext);
        other.stream().sequential().forEach(newContext);
        if (newContext.size() <= 5) {
            return of((Map<?, ?>)newContext);
        }
        return newContext;
    }
    
    default Context putAllMap(final Map<?, ?> from) {
        if (from.isEmpty()) {
            return this;
        }
        final ContextN combined = new ContextN(this.size() + from.size());
        this.forEach(combined);
        from.forEach(combined);
        if (combined.size() <= 5) {
            return of((Map<?, ?>)combined);
        }
        return combined;
    }
    
    @Deprecated
    default Context putAll(final Context context) {
        return this.putAll(context.readOnly());
    }
}
