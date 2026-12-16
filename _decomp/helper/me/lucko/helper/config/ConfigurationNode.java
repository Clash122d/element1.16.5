// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import com.google.common.collect.ImmutableList;
import com.google.common.reflect.TypeToken;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.Map;
import java.util.List;
import com.google.common.collect.Iterables;
import java.util.Objects;
import java.util.function.Consumer;

public interface ConfigurationNode
{
    public static final int NUMBER_DEF = 0;
    
    default ConfigurationNode root() {
        return root(ConfigurationOptions.defaults());
    }
    
    default ConfigurationNode root(final Consumer<ConfigurationNode> action) {
        return root(ConfigurationOptions.defaults(), action);
    }
    
    default ConfigurationNode root(final ConfigurationOptions options) {
        return new SimpleConfigurationNode(null, null, options);
    }
    
    default ConfigurationNode root(final ConfigurationOptions options, final Consumer<ConfigurationNode> action) {
        return new SimpleConfigurationNode(null, null, options).act(action);
    }
    
    Object getKey();
    
    Object[] getPath();
    
    ConfigurationNode getParent();
    
    ConfigurationNode getNode(final Object... path);
    
    default ConfigurationNode getNode(final Iterable<?> path) {
        return this.getNode(Iterables.toArray((Iterable)Objects.requireNonNull(path, "path"), (Class)Object.class));
    }
    
    boolean isVirtual();
    
    ConfigurationOptions getOptions();
    
    @Deprecated
    ValueType getValueType();
    
    default boolean isList() {
        return this.getValueType() == ValueType.LIST;
    }
    
    default boolean isMap() {
        return this.getValueType() == ValueType.MAP;
    }
    
    @Deprecated
    default boolean hasListChildren() {
        return this.isList();
    }
    
    @Deprecated
    default boolean hasMapChildren() {
        return this.isMap();
    }
    
    default boolean isEmpty() {
        if (this.isVirtual()) {
            return true;
        }
        if (this.isMap()) {
            return this.getChildrenMap().isEmpty();
        }
        if (this.isList()) {
            return this.getChildrenList().isEmpty();
        }
        return this.getValue() == null;
    }
    
    List<? extends ConfigurationNode> getChildrenList();
    
    Map<Object, ? extends ConfigurationNode> getChildrenMap();
    
    default Object getValue() {
        return this.getValue((Object)null);
    }
    
    Object getValue(final Object def);
    
    Object getValue(final Supplier<Object> defSupplier);
    
    default <T> T getValue(final Function<Object, T> transformer) {
        return this.getValue(transformer, (T)null);
    }
    
     <T> T getValue(final Function<Object, T> transformer, final T def);
    
     <T> T getValue(final Function<Object, T> transformer, final Supplier<T> defSupplier);
    
     <T> List<T> getList(final Function<Object, T> transformer);
    
     <T> List<T> getList(final Function<Object, T> transformer, final List<T> def);
    
     <T> List<T> getList(final Function<Object, T> transformer, final Supplier<List<T>> defSupplier);
    
    default <T> List<T> getList(final TypeToken<T> type) throws ObjectMappingException {
        return this.getList(type, (List<T>)ImmutableList.of());
    }
    
     <T> List<T> getList(final TypeToken<T> type, final List<T> def) throws ObjectMappingException;
    
     <T> List<T> getList(final TypeToken<T> type, final Supplier<List<T>> defSupplier) throws ObjectMappingException;
    
    default String getString() {
        return this.getString(null);
    }
    
    default String getString(final String def) {
        return this.getValue(Types::asString, def);
    }
    
    default float getFloat() {
        return this.getFloat(0.0f);
    }
    
    default float getFloat(final float def) {
        return this.getValue(Types::asFloat, def);
    }
    
    default double getDouble() {
        return this.getDouble(0.0);
    }
    
    default double getDouble(final double def) {
        return this.getValue(Types::asDouble, def);
    }
    
    default int getInt() {
        return this.getInt(0);
    }
    
    default int getInt(final int def) {
        return this.getValue(Types::asInt, def);
    }
    
    default long getLong() {
        return this.getLong(0L);
    }
    
    default long getLong(final long def) {
        return this.getValue(Types::asLong, def);
    }
    
    default boolean getBoolean() {
        return this.getBoolean(false);
    }
    
    default boolean getBoolean(final boolean def) {
        return this.getValue(Types::asBoolean, def);
    }
    
    default <T> T getValue(final TypeToken<T> type) throws ObjectMappingException {
        return this.getValue(type, (T)null);
    }
    
     <T> T getValue(final TypeToken<T> type, final T def) throws ObjectMappingException;
    
     <T> T getValue(final TypeToken<T> type, final Supplier<T> defSupplier) throws ObjectMappingException;
    
    ConfigurationNode setValue(final Object value);
    
    default <T> ConfigurationNode setValue(final TypeToken<T> type, final T value) throws ObjectMappingException {
        if (value == null) {
            this.setValue(null);
            return this;
        }
        final TypeSerializer<T> serial = this.getOptions().getSerializers().get(type);
        if (serial != null) {
            serial.serialize(type, value, this);
        }
        else {
            if (!this.getOptions().acceptsType(value.getClass())) {
                throw new ObjectMappingException("No serializer available for type " + type);
            }
            this.setValue(value);
        }
        return this;
    }
    
    ConfigurationNode mergeValuesFrom(final ConfigurationNode other);
    
    boolean removeChild(final Object key);
    
    @Deprecated
    ConfigurationNode getAppendedNode();
    
    default ConfigurationNode appendListNode() {
        return this.getAppendedNode();
    }
    
    ConfigurationNode copy();
    
    default ConfigurationNode act(final Consumer<? super ConfigurationNode> action) {
        action.accept(this);
        return this;
    }
    
    default <S, T, E extends Exception> T visit(final ConfigurationVisitor<S, T, E> visitor) throws E, Exception {
        return this.visit(visitor, visitor.newState());
    }
    
    default <S, T, E extends Exception> T visit(final ConfigurationVisitor<S, T, E> visitor, final S state) throws E, Exception {
        throw new UnsupportedOperationException("Nodes of type " + this.getClass() + " do not support visitations!");
    }
    
    default <S, T> T visit(final ConfigurationVisitor.Safe<S, T> visitor) {
        return this.visit(visitor, visitor.newState());
    }
    
    default <S, T> T visit(final ConfigurationVisitor.Safe<S, T> visitor, final S state) {
        throw new UnsupportedOperationException("Nodes of type " + this.getClass() + " do not support visitations!");
    }
}
