// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.Scalars;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeFactory;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.Types;
import java.util.function.Supplier;
import java.lang.reflect.Type;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;
import java.util.Map;
import java.util.List;

public interface ConfigurationNode
{
    public static final int NUMBER_DEF = 0;
    
    Object key();
    
    NodePath path();
    
    ConfigurationNode parent();
    
    ConfigurationNode node(final Object... path);
    
    ConfigurationNode node(final Iterable<?> path);
    
    boolean hasChild(final Object... path);
    
    boolean hasChild(final Iterable<?> path);
    
    boolean virtual();
    
    ConfigurationOptions options();
    
    boolean isNull();
    
    boolean isList();
    
    boolean isMap();
    
    boolean empty();
    
    List<? extends ConfigurationNode> childrenList();
    
    Map<Object, ? extends ConfigurationNode> childrenMap();
    
    default <V> Collector<Map.Entry<?, V>, ? extends ConfigurationNode, ? extends ConfigurationNode> toMapCollector(final TypeToken<V> valueType) {
        return Collector.of(() -> this, (node, entry) -> {
            try {
                node.node(entry.getKey()).set(valueType, entry.getValue());
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
    }
    
    default <V> Collector<Map.Entry<?, V>, ? extends ConfigurationNode, ? extends ConfigurationNode> toMapCollector(final Class<V> valueType) {
        return Collector.of(() -> this, (node, entry) -> {
            try {
                node.node(entry.getKey()).set(valueType, entry.getValue());
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
    }
    
    default <V> Collector<V, ? extends ConfigurationNode, ? extends ConfigurationNode> toListCollector(final TypeToken<V> valueType) {
        return Collector.of(() -> this, (node, value) -> {
            try {
                node.appendListNode().set(valueType, value);
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
    }
    
    default <V> Collector<V, ? extends ConfigurationNode, ? extends ConfigurationNode> toListCollector(final Class<V> valueType) {
        return Collector.of(() -> this, (node, value) -> {
            try {
                node.appendListNode().set(valueType, value);
            }
            catch (final SerializationException e) {
                throw new IllegalArgumentException(e);
            }
        }, ConfigurationNode::mergeFrom, new Collector.Characteristics[0]);
    }
    
    default <V> V require(final TypeToken<V> type) throws SerializationException {
        final V ret = (V)this.get((TypeToken<Object>)type);
        if (ret == null) {
            throw new NoSuchElementException("Node value was null when a non-null node was require()d");
        }
        return ret;
    }
    
    default <V> V require(final Class<V> type) throws SerializationException {
        final V ret = (V)this.get((Class<Object>)type);
        if (ret == null) {
            throw new NoSuchElementException("Node value was null when a non-null node was require()d");
        }
        return ret;
    }
    
    default Object require(final Type type) throws SerializationException {
        final Object ret = this.get(type);
        if (ret == null) {
            throw new NoSuchElementException("Node value was null when a non-null node was require()d");
        }
        return ret;
    }
    
    default <V> V get(final TypeToken<V> type) throws SerializationException {
        return (V)this.get(type.getType());
    }
    
    default <V> V get(final TypeToken<V> type, final V def) throws SerializationException {
        return (V)this.get(type.getType(), def);
    }
    
    default <V> V get(final TypeToken<V> type, final Supplier<V> defSupplier) throws SerializationException {
        return (V)this.get(type.getType(), defSupplier);
    }
    
    default <V> V get(final Class<V> type) throws SerializationException {
        return (V)this.get((Type)type);
    }
    
    default <V> V get(final Class<V> type, final V def) throws SerializationException {
        return (V)this.get(type, (Object)def);
    }
    
    default <V> V get(final Class<V> type, final Supplier<V> defSupplier) throws SerializationException {
        return (V)this.get((Type)type, defSupplier);
    }
    
    Object get(final Type type) throws SerializationException;
    
    default Object get(final Type type, final Object def) throws SerializationException {
        final Object value = this.get(type);
        return (value == null) ? AbstractConfigurationNode.storeDefault(this, type, def) : value;
    }
    
    default Object get(final Type type, final Supplier<?> defSupplier) throws SerializationException {
        final Object value = this.get(type);
        return (value == null) ? AbstractConfigurationNode.storeDefault(this, type, defSupplier.get()) : value;
    }
    
    default <V> List<V> getList(final TypeToken<V> type) throws SerializationException {
        return this.get(Types.makeListType(type));
    }
    
    default <V> List<V> getList(final TypeToken<V> elementType, final List<V> def) throws SerializationException {
        final TypeToken<List<V>> type = Types.makeListType(elementType);
        final List<V> ret = this.get(type, def);
        return (ret == null || ret.isEmpty()) ? AbstractConfigurationNode.storeDefault(this, type.getType(), def) : ret;
    }
    
    default <V> List<V> getList(final TypeToken<V> elementType, final Supplier<List<V>> defSupplier) throws SerializationException {
        final TypeToken<List<V>> type = Types.makeListType(elementType);
        final List<V> ret = this.get(type, defSupplier);
        return ret.isEmpty() ? AbstractConfigurationNode.storeDefault(this, type.getType(), defSupplier.get()) : ret;
    }
    
    default <V> List<V> getList(final Class<V> type) throws SerializationException {
        return (List)this.get(TypeFactory.parameterizedClass(List.class, type));
    }
    
    default <V> List<V> getList(final Class<V> elementType, final List<V> def) throws SerializationException {
        final Type type = TypeFactory.parameterizedClass(List.class, elementType);
        final List<V> ret = (List<V>)this.get(type, def);
        return (ret == null || ret.isEmpty()) ? AbstractConfigurationNode.storeDefault(this, type, def) : ret;
    }
    
    default <V> List<V> getList(final Class<V> elementType, final Supplier<List<V>> defSupplier) throws SerializationException {
        final Type type = TypeFactory.parameterizedClass(List.class, elementType);
        final List<V> ret = (List<V>)this.get(type, defSupplier);
        return ret.isEmpty() ? AbstractConfigurationNode.storeDefault(this, type, defSupplier.get()) : ret;
    }
    
    default String getString() {
        return Scalars.STRING.tryDeserialize(this.rawScalar());
    }
    
    default String getString(final String def) {
        Objects.requireNonNull(def, "def");
        final String value = this.getString();
        if (value != null) {
            return value;
        }
        if (this.options().shouldCopyDefaults()) {
            Scalars.STRING.serialize(Float.TYPE, def, this);
        }
        return def;
    }
    
    default float getFloat() {
        return this.getFloat(0.0f);
    }
    
    default float getFloat(final float def) {
        final Float val = Scalars.FLOAT.tryDeserialize(this.rawScalar());
        if (val != null) {
            return val;
        }
        if (this.options().shouldCopyDefaults() && def != 0.0f) {
            Scalars.FLOAT.serialize(Float.TYPE, def, this);
        }
        return def;
    }
    
    default double getDouble() {
        return this.getDouble(0.0);
    }
    
    default double getDouble(final double def) {
        final Double val = Scalars.DOUBLE.tryDeserialize(this.rawScalar());
        if (val != null) {
            return val;
        }
        if (this.options().shouldCopyDefaults() && def != 0.0) {
            Scalars.DOUBLE.serialize(Double.TYPE, def, this);
        }
        return def;
    }
    
    default int getInt() {
        return this.getInt(0);
    }
    
    default int getInt(final int def) {
        final Integer val = Scalars.INTEGER.tryDeserialize(this.rawScalar());
        if (val != null) {
            return val;
        }
        if (this.options().shouldCopyDefaults() && def != 0) {
            Scalars.INTEGER.serialize(Integer.TYPE, def, this);
        }
        return def;
    }
    
    default long getLong() {
        return this.getLong(0L);
    }
    
    default long getLong(final long def) {
        final Long val = Scalars.LONG.tryDeserialize(this.rawScalar());
        if (val != null) {
            return val;
        }
        if (this.options().shouldCopyDefaults() && def != 0L) {
            Scalars.LONG.serialize(Long.TYPE, def, this);
        }
        return def;
    }
    
    default boolean getBoolean() {
        return this.getBoolean(false);
    }
    
    default boolean getBoolean(final boolean def) {
        final Boolean val = Scalars.BOOLEAN.tryDeserialize(this.rawScalar());
        if (val != null) {
            return val;
        }
        if (this.options().shouldCopyDefaults()) {
            Scalars.BOOLEAN.serialize(Boolean.TYPE, def, this);
        }
        return def;
    }
    
    ConfigurationNode set(final Object value) throws SerializationException;
    
     <V> ConfigurationNode set(final TypeToken<V> type, final V value) throws SerializationException;
    
     <V> ConfigurationNode set(final Class<V> type, final V value) throws SerializationException;
    
    ConfigurationNode set(final Type type, final Object value) throws SerializationException;
    
    default <V> ConfigurationNode setList(final Class<V> elementType, final List<V> items) throws SerializationException {
        return this.set(TypeFactory.parameterizedClass(List.class, elementType), items);
    }
    
    default <V> ConfigurationNode setList(final TypeToken<V> elementType, final List<V> items) throws SerializationException {
        return this.set(TypeFactory.parameterizedClass(List.class, elementType.getType()), items);
    }
    
    Object raw();
    
    ConfigurationNode raw(final Object value);
    
    Object rawScalar();
    
    ConfigurationNode from(final ConfigurationNode other);
    
    ConfigurationNode mergeFrom(final ConfigurationNode other);
    
    boolean removeChild(final Object key);
    
    ConfigurationNode appendListNode();
    
    ConfigurationNode copy();
    
    default <S, T, E extends Exception> T visit(final ConfigurationVisitor<S, T, E> visitor) throws E, Exception {
        return this.visit(visitor, visitor.newState());
    }
    
     <S, T, E extends Exception> T visit(final ConfigurationVisitor<S, T, E> visitor, final S state) throws E, Exception;
    
    default <S, T> T visit(final ConfigurationVisitor.Safe<S, T> visitor) {
        return this.visit(visitor, visitor.newState());
    }
    
     <S, T> T visit(final ConfigurationVisitor.Safe<S, T> visitor, final S state);
    
     <V> ConfigurationNode hint(final RepresentationHint<V> hint, final V value);
    
     <V> V hint(final RepresentationHint<V> hint);
    
     <V> V ownHint(final RepresentationHint<V> hint);
    
    Map<RepresentationHint<?>, ?> ownHints();
}
