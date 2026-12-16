// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedConsumer;
import java.util.stream.Collector;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.TypeSerializer;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;

public interface ScopedConfigurationNode<N extends ScopedConfigurationNode<N>> extends ConfigurationNode
{
    N self();
    
    N appendListNode();
    
    N copy();
    
    N node(final Object... path);
    
    N node(final Iterable<?> path);
    
    N parent();
    
    N from(final ConfigurationNode other);
    
    N mergeFrom(final ConfigurationNode other);
    
    N set(final Object value) throws SerializationException;
    
    default N set(final Type type, final Object value) throws SerializationException {
        if (value == null) {
            return this.set((Object)null);
        }
        final Class<?> erasedType = GenericTypeReflector.erase(type);
        if (!erasedType.isInstance(value)) {
            throw new SerializationException(this, type, "Got a value of unexpected type " + value.getClass().getName() + ", when the value should be an instance of " + erasedType.getSimpleName());
        }
        final TypeSerializer<?> serial = this.options().serializers().get(type);
        if (serial != null) {
            serial.serialize(type, value, this.self());
        }
        else {
            if (!this.options().acceptsType(value.getClass())) {
                throw new SerializationException(this, type, "No serializer available for type " + type);
            }
            this.raw(value);
        }
        return this.self();
    }
    
    default <V> N set(final Class<V> type, final V value) throws SerializationException {
        return this.set((Type)type, (Object)value);
    }
    
    default <V> N set(final TypeToken<V> type, final V value) throws SerializationException {
        return this.set(type.getType(), (Object)value);
    }
    
    default <V> N setList(final Class<V> elementType, final List<V> items) throws SerializationException {
        super.setList(elementType, items);
        return this.self();
    }
    
    default <V> N setList(final TypeToken<V> elementType, final List<V> items) throws SerializationException {
        super.setList(elementType, items);
        return this.self();
    }
    
    N raw(final Object value);
    
    List<N> childrenList();
    
    Map<Object, N> childrenMap();
    
    default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(final TypeToken<V> valueType) {
        return (Collector<Map.Entry<?, V>, N, N>)super.toMapCollector(valueType);
    }
    
    default <V> Collector<Map.Entry<?, V>, N, N> toMapCollector(final Class<V> valueType) {
        return (Collector<Map.Entry<?, V>, N, N>)super.toMapCollector(valueType);
    }
    
    default <V> Collector<V, N, N> toListCollector(final TypeToken<V> valueType) {
        return (Collector<V, N, N>)super.toListCollector(valueType);
    }
    
    default <V> Collector<V, N, N> toListCollector(final Class<V> valueType) {
        return (Collector<V, N, N>)super.toListCollector(valueType);
    }
    
    default <E extends Exception> N act(final CheckedConsumer<? super N, E> action) throws E, Exception {
        action.accept(this.self());
        return this.self();
    }
    
     <V> N hint(final RepresentationHint<V> hint, final V value);
}
