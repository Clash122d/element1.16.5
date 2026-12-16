// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import com.earth2me.essentials.libs.configurate.util.CheckedConsumer;
import java.lang.reflect.Type;
import com.google.errorprone.annotations.ForOverride;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import com.earth2me.essentials.libs.configurate.ConfigurationOptions;
import com.earth2me.essentials.libs.configurate.ConfigurateException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.lang.reflect.AnnotatedType;

public abstract class AbstractListChildSerializer<T> implements TypeSerializer.Annotated<T>
{
    protected AbstractListChildSerializer() {
    }
    
    @Override
    public final T deserialize(final AnnotatedType type, final ConfigurationNode node) throws SerializationException {
        final AnnotatedType entryType = this.elementType(type);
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
    public final void serialize(final AnnotatedType type, final T obj, final ConfigurationNode node) throws SerializationException {
        final AnnotatedType entryType = this.elementType(type);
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
    public T emptyValue(final AnnotatedType specificType, final ConfigurationOptions options) {
        try {
            return this.createNew(0, this.elementType(specificType));
        }
        catch (final SerializationException ex) {
            return null;
        }
    }
    
    @ForOverride
    protected AnnotatedType elementType(final AnnotatedType containerType) throws SerializationException {
        return GenericTypeReflector.annotate(this.elementType(containerType.getType()));
    }
    
    @Deprecated
    protected Type elementType(final Type containerType) throws SerializationException {
        throw new IllegalStateException("AbstractListChildSerializer implementations should override elementType(AnnotatedType)");
    }
    
    @ForOverride
    protected T createNew(final int length, final AnnotatedType elementType) throws SerializationException {
        return this.createNew(length, elementType.getType());
    }
    
    @Deprecated
    @ForOverride
    protected T createNew(final int length, final Type elementType) throws SerializationException {
        throw new IllegalStateException("AbstractListChildSerializer implementations should override createNew(int, AnnotatedType)");
    }
    
    @ForOverride
    protected abstract void forEachElement(final T collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException;
    
    @ForOverride
    protected abstract void deserializeSingle(final int index, final T collection, final Object deserialized) throws SerializationException;
}
