// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.ConfigurationOptions;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.List;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

public abstract class ScalarSerializer<T> implements TypeSerializer<T>
{
    private final TypeToken<T> type;
    
    protected ScalarSerializer(final TypeToken<T> type) {
        this.type = (TypeToken<T>)type.wrap();
    }
    
    protected ScalarSerializer(final Class<T> type) {
        if (type.getTypeParameters().length > 0) {
            throw new IllegalArgumentException("Provided type " + type + " has type parameters but was not provided as a TypeToken!");
        }
        this.type = (TypeToken<T>)TypeToken.of((Class)type);
    }
    
    public final TypeToken<T> type() {
        return this.type;
    }
    
    @Override
    public final T deserialize(TypeToken<?> type, final ConfigurationNode node) throws ObjectMappingException {
        ConfigurationNode deserializeFrom = node;
        if (node.isList()) {
            final List<? extends ConfigurationNode> children = node.getChildrenList();
            if (children.size() == 1) {
                deserializeFrom = (ConfigurationNode)children.get(0);
            }
        }
        if (deserializeFrom.isList() || deserializeFrom.isMap()) {
            throw new ObjectMappingException("Value must be provided as a scalar!");
        }
        final Object value = deserializeFrom.getValue();
        if (value == null) {
            return null;
        }
        type = (TypeToken<?>)type.wrap();
        final T possible = this.cast(value);
        if (possible != null) {
            return possible;
        }
        return this.deserialize(type, value);
    }
    
    @Override
    public final void serialize(final TypeToken<?> type, final T obj, final ConfigurationNode node) {
        if (obj == null) {
            node.setValue(null);
            return;
        }
        if (node.getOptions().acceptsType(obj.getClass())) {
            node.setValue(obj);
            return;
        }
        final ConfigurationOptions options = node.getOptions();
        Objects.requireNonNull(options);
        node.setValue(this.serialize(obj, (Predicate<Class<?>>)options::acceptsType));
    }
    
    public abstract T deserialize(final TypeToken<?> type, final Object obj) throws ObjectMappingException;
    
    public abstract Object serialize(final T item, final Predicate<Class<?>> typeSupported);
    
    public final T deserialize(final Object value) throws ObjectMappingException {
        final T possible = this.cast(value);
        if (possible != null) {
            return possible;
        }
        return this.deserialize(this.type(), value);
    }
    
    private T cast(final Object value) {
        final Class<?> rawType = this.type().getRawType();
        if (rawType.isInstance(value)) {
            return (T)value;
        }
        return null;
    }
    
    public final T tryDeserialize(final Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return this.deserialize(obj);
        }
        catch (final ObjectMappingException ex) {
            return null;
        }
    }
    
    public final String serializeToString(final T item) {
        if (item instanceof CharSequence) {
            return item.toString();
        }
        return (String)this.serialize(item, clazz -> clazz.isAssignableFrom(String.class));
    }
}
