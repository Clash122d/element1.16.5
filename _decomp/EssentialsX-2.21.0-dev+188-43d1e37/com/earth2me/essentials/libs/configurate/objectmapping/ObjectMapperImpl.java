// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.objectmapping;

import com.earth2me.essentials.libs.configurate.objectmapping.meta.Processor;
import java.util.function.Supplier;
import com.earth2me.essentials.libs.configurate.serialize.TypeSerializer;
import java.util.Iterator;
import java.util.Objects;
import java.util.ArrayList;
import com.earth2me.essentials.libs.configurate.util.CheckedFunction;
import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.util.Collections;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.PostProcessor;
import java.util.List;
import java.lang.reflect.Type;

class ObjectMapperImpl<I, V> implements ObjectMapper<V>
{
    private final Type type;
    private final List<FieldData<I, V>> fields;
    final FieldDiscoverer.InstanceFactory<I> instanceFactory;
    private final List<PostProcessor> postProcessors;
    
    ObjectMapperImpl(final Type type, final List<FieldData<I, V>> fields, final FieldDiscoverer.InstanceFactory<I> instanceFactory, final List<PostProcessor> postProcessors) {
        this.type = type;
        this.fields = Collections.unmodifiableList((List<? extends FieldData<I, V>>)fields);
        this.instanceFactory = instanceFactory;
        this.postProcessors = postProcessors;
    }
    
    @Override
    public V load(final ConfigurationNode source) throws SerializationException {
        return (V)this.load0(source, intermediate -> this.instanceFactory.complete((I)intermediate));
    }
    
    final V load0(final ConfigurationNode source, final CheckedFunction<I, V, SerializationException> completer) throws SerializationException {
        final I intermediate = this.instanceFactory.begin();
        List<FieldData<I, V>> unseenFields = null;
        SerializationException failure = null;
        for (final FieldData<I, V> field : this.fields) {
            final ConfigurationNode node = field.resolveNode(source);
            if (node == null) {
                continue;
            }
            try {
                final TypeSerializer<?> serial = field.serializerFrom(node);
                Object newVal;
                if (node.isNull()) {
                    newVal = null;
                }
                else {
                    newVal = serial.deserialize(field.resolvedType(), node);
                }
                field.validate(newVal);
                Supplier<Object> implicitInitializer;
                if (newVal == null && node.options().implicitInitialization()) {
                    implicitInitializer = (() -> serial.emptyValue(field.resolvedType(), node.options()));
                }
                else {
                    implicitInitializer = (() -> null);
                }
                field.deserializer().accept(intermediate, newVal, implicitInitializer);
                if (newVal != null || !source.options().shouldCopyDefaults()) {
                    continue;
                }
                if (unseenFields == null) {
                    unseenFields = new ArrayList<FieldData<I, V>>();
                }
                unseenFields.add(field);
            }
            catch (final SerializationException ex) {
                final SerializationException ex2 = ex;
                final ConfigurationNode obj = node;
                Objects.requireNonNull(obj);
                ex2.initPath(obj::path);
                ex.initType(field.resolvedType());
                if (failure == null) {
                    failure = ex;
                }
                else {
                    failure.addSuppressed(ex);
                }
            }
        }
        if (failure != null) {
            throw failure;
        }
        final V complete = completer.apply(intermediate);
        for (final PostProcessor postProcessor : this.postProcessors) {
            try {
                postProcessor.postProcess(complete);
            }
            catch (final SerializationException ex) {
                if (failure == null) {
                    failure = ex;
                }
                else {
                    failure.addSuppressed(ex);
                }
            }
        }
        if (failure != null) {
            throw failure;
        }
        if (unseenFields != null) {
            for (final FieldData<I, V> field2 : unseenFields) {
                this.saveSingle(field2, complete, source);
            }
        }
        return complete;
    }
    
    @Override
    public void save(final V value, final ConfigurationNode target) throws SerializationException {
        for (final FieldData<I, V> field : this.fields) {
            this.saveSingle(field, value, target);
        }
        if (target.virtual()) {
            target.set(Collections.emptyMap());
        }
    }
    
    private void saveSingle(final FieldData<I, V> field, final V value, final ConfigurationNode target) throws SerializationException {
        final ConfigurationNode node = field.resolveNode(target);
        if (node == null) {
            return;
        }
        try {
            Object fieldVal;
            try {
                fieldVal = field.serializer().apply(value);
            }
            catch (final SerializationException ex) {
                throw ex;
            }
            catch (final Exception ex2) {
                throw new SerializationException(node, field.resolvedType(), ex2);
            }
            if (fieldVal == null) {
                node.set(null);
            }
            else {
                final TypeSerializer<Object> serial = (TypeSerializer<Object>)field.serializerFrom(node);
                serial.serialize(field.resolvedType(), fieldVal, node);
                for (final Processor<?> processor : field.processors()) {
                    processor.process(fieldVal, node);
                }
            }
        }
        catch (final SerializationException ex3) {
            final SerializationException ex4 = ex3;
            final ConfigurationNode obj = node;
            Objects.requireNonNull(obj);
            ex4.initPath(obj::path);
            ex3.initType(field.resolvedType());
            throw ex3;
        }
    }
    
    @Override
    public List<FieldData<I, V>> fields() {
        return this.fields;
    }
    
    @Override
    public Type mappedType() {
        return this.type;
    }
    
    @Override
    public boolean canCreateInstances() {
        return this.instanceFactory.canCreateInstances();
    }
    
    static final class Mutable<I, V> extends ObjectMapperImpl<I, V> implements ObjectMapper.Mutable<V>
    {
        Mutable(final Type type, final List<FieldData<I, V>> fields, final FieldDiscoverer.MutableInstanceFactory<I> instanceFactory, final List<PostProcessor> postProcessors) {
            super(type, fields, instanceFactory, postProcessors);
        }
        
        @Override
        public void load(final V value, final ConfigurationNode node) throws SerializationException {
            this.load0(node, intermediate -> {
                ((FieldDiscoverer.MutableInstanceFactory)this.instanceFactory).complete(value, intermediate);
                return value;
            });
        }
    }
}
