// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.HashMap;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import java.util.Map;

final class AggregateParsingContextImpl<C> implements AggregateParsingContext<C>
{
    private final Map<CloudKey<?>, Object> storage;
    private final Collection<String> validKeys;
    
    AggregateParsingContextImpl(final AggregateParser<C, ?> parser) {
        this.storage = new HashMap<CloudKey<?>, Object>();
        this.validKeys = parser.components().stream().map((Function<? super Object, ?>)CommandComponent::name).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
    }
    
    @Override
    public <V> void store(final CloudKey<V> key, final V value) {
        this.storage.put(key, value);
    }
    
    @Override
    public <V> void store(final String key, final V value) {
        this.storage.put(CloudKey.of(key), value);
    }
    
    @Override
    public void remove(final CloudKey<?> key) {
        this.storage.remove(key);
    }
    
    @Override
    public <V> V computeIfAbsent(final CloudKey<V> key, final Function<CloudKey<V>, V> defaultFunction) {
        return (V)this.storage.computeIfAbsent(key, k -> defaultFunction.apply(k));
    }
    
    @Override
    public <V> Optional<V> optional(final CloudKey<V> key) {
        final Object value = this.storage.get(key);
        if (value != null) {
            final V castedValue = (V)value;
            return Optional.of(castedValue);
        }
        return Optional.empty();
    }
    
    @Override
    public <V> Optional<V> optional(final String key) {
        final Object value = this.storage.get(CloudKey.of(key));
        if (value != null) {
            final V castedValue = (V)value;
            return Optional.of(castedValue);
        }
        return Optional.empty();
    }
    
    @Override
    public <V> V get(final CloudKey<V> key) {
        if (!this.validKeys.contains(key.name())) {
            throw new NullPointerException("No value with the given key has been stored in the context");
        }
        final Object value = Objects.requireNonNull(this.storage.get(key));
        return (V)value;
    }
    
    @Override
    public <V> V get(final String key) {
        if (!this.validKeys.contains(key)) {
            throw new NullPointerException("No value with the given key has been stored in the context");
        }
        final Object value = Objects.requireNonNull(this.storage.get(CloudKey.of(key)));
        return (V)value;
    }
    
    @Override
    public boolean contains(final CloudKey<?> key) {
        return this.storage.containsKey(key);
    }
    
    @Override
    public boolean contains(final String key) {
        return this.storage.containsKey(CloudKey.of(key));
    }
    
    @Override
    public Map<CloudKey<?>, ?> all() {
        return this.storage;
    }
}
