// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationOptions;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.GenericTypeReflector;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;

public abstract class ScalarSerializer<T> implements TypeSerializer<T>
{
    private final TypeToken<T> type;
    
    protected ScalarSerializer(final TypeToken<T> type) {
        final Type boxed = GenericTypeReflector.box(type.getType());
        this.type = (TypeToken<T>)((boxed == type.getType()) ? type : TypeToken.get(boxed));
    }
    
    protected ScalarSerializer(final Class<T> type) {
        if (type.getTypeParameters().length > 0) {
            throw new IllegalArgumentException("Provided type " + type + " has type parameters but was not provided as a TypeToken!");
        }
        this.type = TypeToken.get(type);
    }
    
    ScalarSerializer(final Type type) {
        this.type = (TypeToken<T>)TypeToken.get(type);
    }
    
    public final TypeToken<T> type() {
        return this.type;
    }
    
    @Override
    public final T deserialize(Type type, final ConfigurationNode node) throws SerializationException {
        ConfigurationNode deserializeFrom = node;
        if (node.isList()) {
            final List<? extends ConfigurationNode> children = node.childrenList();
            if (children.size() == 1) {
                deserializeFrom = (ConfigurationNode)children.get(0);
            }
        }
        if (deserializeFrom.isList() || deserializeFrom.isMap()) {
            throw new SerializationException(type, "Value must be provided as a scalar!");
        }
        final Object value = deserializeFrom.rawScalar();
        if (value == null) {
            throw new SerializationException(type, "No scalar value present");
        }
        type = GenericTypeReflector.box(type);
        final T possible = this.cast(value);
        if (possible != null) {
            return possible;
        }
        return this.deserialize(type, value);
    }
    
    public final T deserialize(final Object value) throws SerializationException {
        final T possible = this.cast(value);
        if (possible != null) {
            return possible;
        }
        return this.deserialize(this.type().getType(), value);
    }
    
    public abstract T deserialize(final Type type, final Object obj) throws SerializationException;
    
    @Override
    public final void serialize(final Type type, final T obj, final ConfigurationNode node) {
        if (obj == null) {
            node.raw(null);
            return;
        }
        if (node.options().acceptsType(obj.getClass())) {
            node.raw(obj);
            return;
        }
        final ConfigurationOptions options = node.options();
        Objects.requireNonNull(options);
        node.raw(this.serialize(obj, (Predicate<Class<?>>)options::acceptsType));
    }
    
    protected abstract Object serialize(final T item, final Predicate<Class<?>> typeSupported);
    
    private T cast(final Object value) {
        final Class<?> rawType = GenericTypeReflector.erase(this.type().getType());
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
        catch (final SerializationException ex) {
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
