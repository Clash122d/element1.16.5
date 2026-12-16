// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;
import java.util.Map;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedConsumer;

@FunctionalInterface
public interface ConfigurationNodeFactory<N extends ConfigurationNode>
{
    default ConfigurationOptions defaultOptions() {
        return ConfigurationOptions.defaults();
    }
    
    N createNode(final ConfigurationOptions options);
    
    default N createNode() {
        return this.createNode(this.defaultOptions());
    }
    
    default <E extends Exception> N createNode(final CheckedConsumer<N, E> action) throws E, Exception {
        final N node = this.createNode();
        action.accept(node);
        return node;
    }
    
    default <E extends Exception> N createNode(final ConfigurationOptions options, final CheckedConsumer<N, E> action) throws E, Exception {
        final N node = this.createNode(options);
        action.accept(node);
        return node;
    }
    
    default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(final TypeToken<V> valueType) {
        return Collector.of(this::createNode, (node, entry) -> {
            try {
                node.node(entry.getKey()).set(valueType, entry.getValue());
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, (a, b) -> {
            a.mergeFrom(b);
            return a;
        }, new Collector.Characteristics[0]);
    }
    
    default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(final Class<V> valueType) {
        return Collector.of(this::createNode, (node, entry) -> {
            try {
                node.node(entry.getKey()).set(valueType, entry.getValue());
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, (a, b) -> {
            a.mergeFrom(b);
            return a;
        }, new Collector.Characteristics[0]);
    }
    
    default <V> Collector<V, N, N> toListCollector(final TypeToken<V> valueType) {
        return Collector.of(this::createNode, (node, value) -> {
            try {
                node.appendListNode().set(valueType, value);
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, (a, b) -> {
            a.mergeFrom(b);
            return a;
        }, new Collector.Characteristics[0]);
    }
    
    default <V> Collector<V, N, N> toListCollector(final Class<V> valueType) {
        return Collector.of(this::createNode, (node, value) -> {
            try {
                node.appendListNode().set(valueType, value);
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, (a, b) -> {
            a.mergeFrom(b);
            return a;
        }, new Collector.Characteristics[0]);
    }
}
