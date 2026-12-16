// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedConsumer;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationOptions;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;

public abstract class AbstractListChildSerializer<T> implements TypeSerializer<T>
{
    protected AbstractListChildSerializer() {
    }
    
    @Override
    public final T deserialize(final Type type, final ConfigurationNode node) throws SerializationException {
        final Type entryType = this.elementType(type);
        final TypeSerializer<?> entrySerial = node.options().serializers().get(entryType);
        if (entrySerial == null) {
            throw new SerializationException(node, entryType, "No applicable type serializer for type");
        }
        if (node.isList()) {
            final List<? extends ConfigurationNode> values = node.childrenList();
            final T ret = this.createNew(values.size(), entryType);
            for (int i = 0; i < values.size(); ++i) {
                try {
                    this.deserializeSingle(i, ret, entrySerial.deserialize(entryType, (ConfigurationNode)values.get(i)));
                }
                catch (final SerializationException ex) {
                    final SerializationException ex2 = ex;
                    final ConfigurationNode obj = (ConfigurationNode)values.get(i);
                    Objects.requireNonNull(obj);
                    ex2.initPath(obj::path);
                    throw ex;
                }
            }
            return ret;
        }
        final Object unwrappedVal = node.raw();
        if (unwrappedVal != null) {
            final T ret = this.createNew(1, entryType);
            this.deserializeSingle(0, ret, entrySerial.deserialize(entryType, node));
            return ret;
        }
        return this.createNew(0, entryType);
    }
    
    @Override
    public final void serialize(final Type type, final T obj, final ConfigurationNode node) throws SerializationException {
        final Type entryType = this.elementType(type);
        final TypeSerializer entrySerial = node.options().serializers().get(entryType);
        if (entrySerial == null) {
            throw new SerializationException(node, entryType, "No applicable type serializer for type");
        }
        node.raw(Collections.emptyList());
        if (obj != null) {
            this.forEachElement(obj, el -> {
                final ConfigurationNode child = node.appendListNode();
                try {
                    entrySerial.serialize(entryType, el, child);
                }
                catch (final SerializationException ex) {
                    final ConfigurationNode obj2;
                    Objects.requireNonNull(obj2);
                    final ConfigurateException ex2;
                    ex2.initPath(obj2::path);
                    throw ex;
                }
            });
        }
    }
    
    @Override
    public T emptyValue(final Type specificType, final ConfigurationOptions options) {
        try {
            return this.createNew(0, this.elementType(specificType));
        }
        catch (final SerializationException ex) {
            return null;
        }
    }
    
    protected abstract Type elementType(final Type containerType) throws SerializationException;
    
    protected abstract T createNew(final int length, final Type elementType) throws SerializationException;
    
    protected abstract void forEachElement(final T collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException;
    
    protected abstract void deserializeSingle(final int index, final T collection, final Object deserialized) throws SerializationException;
}
