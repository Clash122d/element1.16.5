// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.lang.reflect.Modifier;
import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.NodeTuple;
import java.util.HashMap;
import java.lang.reflect.Array;
import java.util.List;
import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.SequenceNode;
import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.ScalarNode;
import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.MappingNode;
import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.Node;
import com.sekwah.advancedportals.shadowed.snakeyaml.LoaderOptions;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.util.InfoLogger;
import sun.misc.Unsafe;
import com.sekwah.advancedportals.shadowed.snakeyaml.constructor.Constructor;

public class ReflectiveConstructor<T> extends Constructor
{
    private static final Unsafe unsafe;
    private final Class<T> clazz;
    @Inject
    private InfoLogger infoLogger;
    
    public ReflectiveConstructor(final Class<T> clazz, final LoaderOptions loadingConfig) {
        super(clazz, loadingConfig);
        this.clazz = clazz;
    }
    
    @Override
    protected Object constructObject(final Node node) {
        return this.constructObject(this.clazz, node);
    }
    
    private Object constructObject(final Class<?> currentClass, final Node node) {
        if (node instanceof final MappingNode mappingNode) {
            return this.constructFromMappingNode(currentClass, mappingNode);
        }
        if (node instanceof final ScalarNode scalarNode) {
            return this.constructFromScalarNode(scalarNode);
        }
        if (node instanceof final SequenceNode sequenceNode) {
            return this.constructFromSequenceNode(sequenceNode);
        }
        this.infoLogger.warning("Unexpected node type encountered: " + node.getClass().getSimpleName());
        return null;
    }
    
    private Object constructFromSequenceNode(final SequenceNode sequenceNode) {
        final List<?> list = (List<?>)super.constructObject(sequenceNode);
        if (list == null || list.isEmpty()) {
            return list;
        }
        final Class<?> componentType = list.get(0).getClass();
        final Object array = Array.newInstance(componentType, list.size());
        for (int i = 0; i < list.size(); ++i) {
            Array.set(array, i, list.get(i));
        }
        return array;
    }
    
    private <U> Object constructFromMappingNode(final Class<U> currentClass, final MappingNode mappingNode) {
        if (currentClass.equals(HashMap.class)) {
            final Map<String, Object> values = new HashMap<String, Object>();
            for (NodeTuple tuple : mappingNode.getValue()) {
                final String key = (String)this.constructObject(tuple.getKeyNode());
                final Node valueNode;
                final Node node = valueNode = tuple.getValueNode();
                if (valueNode instanceof final ScalarNode scalarNode) {
                    final Object constructedItem = this.constructFromScalarNode(scalarNode);
                    values.put(key, constructedItem);
                }
                else {
                    final Node node2 = node;
                    if (node2 instanceof final SequenceNode sequenceNode) {
                        final Object constructedItem = this.constructFromSequenceNode(sequenceNode);
                        values.put(key, constructedItem);
                    }
                    else {
                        final Node node3 = node;
                        if (node3 instanceof final MappingNode mappingNodeChild) {
                            try {
                                final Object value = this.constructFromMappingNode(Object.class, mappingNodeChild);
                                values.put(key, value);
                            }
                            catch (final Exception e) {
                                this.infoLogger.warning("Failed to construct object from mapping node: " + e.getMessage());
                            }
                        }
                        else {
                            this.infoLogger.warning("Unexpected node type encountered: " + node.getClass().getSimpleName());
                        }
                    }
                }
            }
            return values;
        }
        try {
            Object instance;
            try {
                instance = currentClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final NoSuchMethodException e2) {
                this.infoLogger.info("No default constructor found for " + currentClass.getName() + ", using unsafe allocation.");
                instance = ReflectiveConstructor.unsafe.allocateInstance(currentClass);
            }
            final Map<String, Object> mappedValues = this.mapMappingNode(currentClass, mappingNode);
            final Field[] allFields;
            final Field[] fields = allFields = this.getAllFields(currentClass);
            for (int length = allFields.length, i = 0; i < length; ++i) {
                final Field field = allFields[i];
                if (!Modifier.isTransient(field.getModifiers())) {
                    try {
                        if (mappedValues.containsKey(field.getName())) {
                            final Object value2 = mappedValues.get(field.getName());
                            this.setField(instance, field, value2);
                        }
                        else {
                            this.infoLogger.warning("Field " + field.getName() + " not found in mapping node " + instance.getClass().getName() + " will use default value.");
                        }
                    }
                    catch (final Exception e3) {
                        this.infoLogger.warning("Failed to set field " + field.getName() + " in " + currentClass.getName() + ": " + e3.getMessage());
                        this.infoLogger.error(e3);
                        throw new RuntimeException("Failed to set field " + field.getName() + " in " + currentClass.getName(), (Throwable)e3);
                    }
                }
            }
            return instance;
        }
        catch (final Exception e4) {
            this.infoLogger.warning("Failed to instantiate " + currentClass.getName() + ": " + e4.getMessage());
            throw new RuntimeException("Failed to instantiate " + currentClass.getName(), (Throwable)e4);
        }
    }
    
    private Field[] getAllFields(Class<?> clazz) {
        final Map<String, Field> fields = new HashMap<String, Field>();
        while (clazz != null) {
            for (final Field field : clazz.getDeclaredFields()) {
                fields.putIfAbsent(field.getName(), field);
            }
            clazz = clazz.getSuperclass();
        }
        return fields.values().toArray(new Field[0]);
    }
    
    private Object constructFromScalarNode(final ScalarNode scalarNode) {
        return super.constructObject(scalarNode);
    }
    
    private Map<String, Object> mapMappingNode(final Class<?> currentClass, final MappingNode mappingNode) {
        final Map<String, Object> values = new HashMap<String, Object>();
        for (NodeTuple tuple : mappingNode.getValue()) {
            final String key = (String)super.constructObject(tuple.getKeyNode());
            final Node valueNode;
            final Node node = valueNode = tuple.getValueNode();
            if (valueNode instanceof final ScalarNode scalarNode) {
                values.put(key, this.constructFromScalarNode(scalarNode));
            }
            else {
                final Node node2 = node;
                if (node2 instanceof final MappingNode mappingNodeChild) {
                    try {
                        final Field field = currentClass.getDeclaredField(key);
                        final Object value = this.constructFromMappingNode(field.getType(), mappingNodeChild);
                        values.put(key, value);
                    }
                    catch (final NoSuchFieldException e) {
                        this.infoLogger.warning("Field " + key + " not found on " + currentClass.getName());
                    }
                }
                else {
                    this.infoLogger.warning("Expected mapping node: " + node.getClass().getSimpleName());
                }
            }
        }
        return values;
    }
    
    private void setField(final Object instance, final Field field, Object value) throws IllegalAccessException {
        if (field.getType() == Float.TYPE && value instanceof Double) {
            value = ((Double)value).floatValue();
        }
        else if (field.getType() == Integer.TYPE && value instanceof Long) {
            value = ((Long)value).intValue();
        }
        else if (field.getType() == Short.TYPE && value instanceof Integer) {
            value = ((Integer)value).shortValue();
        }
        else if (field.getType() == Byte.TYPE && value instanceof Integer) {
            value = ((Integer)value).byteValue();
        }
        field.setAccessible(true);
        field.set(instance, value);
    }
    
    private static Unsafe getUnsafe() {
        try {
            final Field f = Unsafe.class.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            return (Unsafe)f.get(null);
        }
        catch (final Exception e) {
            throw new RuntimeException("Failed to get Unsafe instance", e);
        }
    }
    
    static {
        unsafe = getUnsafe();
    }
}
