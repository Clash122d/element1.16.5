// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser;

import java.util.HashMap;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ObjectNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.JsonNodeFactory;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedField;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.KeyDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import java.io.Serializable;

public abstract class SettableAnyProperty implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected final BeanProperty _property;
    protected final AnnotatedMember _setter;
    protected final boolean _setterIsField;
    protected final JavaType _type;
    protected JsonDeserializer<Object> _valueDeserializer;
    protected final TypeDeserializer _valueTypeDeserializer;
    protected final KeyDeserializer _keyDeserializer;
    
    public SettableAnyProperty(final BeanProperty property, final AnnotatedMember setter, final JavaType type, final KeyDeserializer keyDeser, final JsonDeserializer<Object> valueDeser, final TypeDeserializer typeDeser) {
        this._property = property;
        this._setter = setter;
        this._type = type;
        this._valueDeserializer = valueDeser;
        this._valueTypeDeserializer = typeDeser;
        this._keyDeserializer = keyDeser;
        this._setterIsField = (setter instanceof AnnotatedField);
    }
    
    public static SettableAnyProperty constructForMethod(final DeserializationContext ctxt, final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final KeyDeserializer keyDeser, final JsonDeserializer<Object> valueDeser, final TypeDeserializer typeDeser) {
        return new MethodAnyProperty(property, field, valueType, keyDeser, valueDeser, typeDeser);
    }
    
    public static SettableAnyProperty constructForMapField(final DeserializationContext ctxt, final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final KeyDeserializer keyDeser, final JsonDeserializer<Object> valueDeser, final TypeDeserializer typeDeser) {
        Class<?> mapType = field.getRawType();
        if (mapType == Map.class) {
            mapType = LinkedHashMap.class;
        }
        final ValueInstantiator vi = JDKValueInstantiators.findStdValueInstantiator(ctxt.getConfig(), mapType);
        return new MapFieldAnyProperty(property, field, valueType, keyDeser, valueDeser, typeDeser, vi);
    }
    
    public static SettableAnyProperty constructForJsonNodeField(final DeserializationContext ctxt, final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final JsonDeserializer<Object> valueDeser) {
        return new JsonNodeFieldAnyProperty(property, field, valueType, valueDeser, ctxt.getNodeFactory());
    }
    
    public static SettableAnyProperty constructForMapParameter(final DeserializationContext ctxt, final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final KeyDeserializer keyDeser, final JsonDeserializer<Object> valueDeser, final TypeDeserializer typeDeser, final int parameterIndex) {
        Class<?> mapType = field.getRawType();
        if (mapType == Map.class) {
            mapType = LinkedHashMap.class;
        }
        final ValueInstantiator vi = JDKValueInstantiators.findStdValueInstantiator(ctxt.getConfig(), mapType);
        return new MapParameterAnyProperty(property, field, valueType, keyDeser, valueDeser, typeDeser, vi, parameterIndex);
    }
    
    public static SettableAnyProperty constructForJsonNodeParameter(final DeserializationContext ctxt, final BeanProperty prop, final AnnotatedMember mutator, final JavaType valueType, final JsonDeserializer<Object> valueDeser, final int parameterIndex) {
        return new JsonNodeParameterAnyProperty(prop, mutator, valueType, valueDeser, ctxt.getNodeFactory(), parameterIndex);
    }
    
    public abstract SettableAnyProperty withValueDeserializer(final JsonDeserializer<Object> p0);
    
    public void fixAccess(final DeserializationConfig config) {
        this._setter.fixAccess(config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }
    
    Object readResolve() {
        if (this._setter == null || this._setter.getAnnotated() == null) {
            throw new IllegalArgumentException("Missing method/field (broken JDK (de)serialization?)");
        }
        return this;
    }
    
    public BeanProperty getProperty() {
        return this._property;
    }
    
    public boolean hasValueDeserializer() {
        return this._valueDeserializer != null;
    }
    
    public JavaType getType() {
        return this._type;
    }
    
    public String getPropertyName() {
        return this._property.getName();
    }
    
    public int getParameterIndex() {
        return -1;
    }
    
    public boolean isFieldType() {
        return this._setterIsField;
    }
    
    public boolean isSetterType() {
        return this._setter instanceof AnnotatedMethod;
    }
    
    public Object createParameterObject() {
        throw new UnsupportedOperationException("Cannot call createParameterObject() on " + this.getClass().getName());
    }
    
    public void deserializeAndSet(final JsonParser p, final DeserializationContext ctxt, final Object instance, final String propName) throws IOException {
        try {
            final Object key = (this._keyDeserializer == null) ? propName : this._keyDeserializer.deserializeKey(propName, ctxt);
            this.set(instance, key, this.deserialize(p, ctxt));
        }
        catch (final UnresolvedForwardReference reference) {
            if (this._valueDeserializer.getObjectIdReader() == null) {
                throw JsonMappingException.from(p, "Unresolved forward reference but no identity info.", reference);
            }
            final AnySetterReferring referring = new AnySetterReferring(this, reference, this._type.getRawClass(), instance, propName);
            reference.getRoid().appendReferring(referring);
        }
    }
    
    public Object deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (p.hasToken(JsonToken.VALUE_NULL)) {
            return this._valueDeserializer.getNullValue(ctxt);
        }
        if (this._valueTypeDeserializer != null) {
            return this._valueDeserializer.deserializeWithType(p, ctxt, this._valueTypeDeserializer);
        }
        return this._valueDeserializer.deserialize(p, ctxt);
    }
    
    public void set(final Object instance, final Object propName, final Object value) throws IOException {
        try {
            this._set(instance, propName, value);
        }
        catch (final IOException e) {
            throw e;
        }
        catch (final Exception e2) {
            this._throwAsIOE(e2, propName, value);
        }
    }
    
    protected abstract void _set(final Object p0, final Object p1, final Object p2) throws Exception;
    
    protected void _throwAsIOE(final Exception e, final Object propName, final Object value) throws IOException {
        if (e instanceof IllegalArgumentException) {
            final String actType = ClassUtil.classNameOf(value);
            final StringBuilder msg = new StringBuilder("Problem deserializing \"any-property\" '").append(propName);
            msg.append("' of class " + this.getClassName() + " (expected type: ").append(this._type);
            msg.append("; actual type: ").append(actType).append(")");
            final String origMsg = ClassUtil.exceptionMessage(e);
            if (origMsg != null) {
                msg.append(", problem: ").append(origMsg);
            }
            else {
                msg.append(" (no error message provided)");
            }
            throw new JsonMappingException(null, msg.toString(), e);
        }
        ClassUtil.throwIfIOE(e);
        ClassUtil.throwIfRTE(e);
        final Throwable t = ClassUtil.getRootCause(e);
        throw new JsonMappingException(null, ClassUtil.exceptionMessage(t), t);
    }
    
    private String getClassName() {
        return ClassUtil.nameOf(this._setter.getDeclaringClass());
    }
    
    @Override
    public String toString() {
        return "[any property on class " + this.getClassName() + "]";
    }
    
    private static class AnySetterReferring extends ReadableObjectId.Referring
    {
        private final SettableAnyProperty _parent;
        private final Object _pojo;
        private final String _propName;
        
        public AnySetterReferring(final SettableAnyProperty parent, final UnresolvedForwardReference reference, final Class<?> type, final Object instance, final String propName) {
            super(reference, type);
            this._parent = parent;
            this._pojo = instance;
            this._propName = propName;
        }
        
        @Override
        public void handleResolvedForwardReference(final Object id, final Object value) throws IOException {
            if (!this.hasId(id)) {
                throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + id.toString() + "] that wasn't previously registered.");
            }
            this._parent.set(this._pojo, this._propName, value);
        }
    }
    
    protected static class MethodAnyProperty extends SettableAnyProperty implements Serializable
    {
        private static final long serialVersionUID = 1L;
        
        public MethodAnyProperty(final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final KeyDeserializer keyDeser, final JsonDeserializer<Object> valueDeser, final TypeDeserializer typeDeser) {
            super(property, field, valueType, keyDeser, valueDeser, typeDeser);
        }
        
        @Override
        protected void _set(final Object instance, final Object propName, final Object value) throws Exception {
            ((AnnotatedMethod)this._setter).callOnWith(instance, propName, value);
        }
        
        @Override
        public SettableAnyProperty withValueDeserializer(final JsonDeserializer<Object> deser) {
            return new MethodAnyProperty(this._property, this._setter, this._type, this._keyDeserializer, deser, this._valueTypeDeserializer);
        }
    }
    
    protected static class MapFieldAnyProperty extends SettableAnyProperty implements Serializable
    {
        private static final long serialVersionUID = 1L;
        protected final ValueInstantiator _valueInstantiator;
        
        public MapFieldAnyProperty(final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final KeyDeserializer keyDeser, final JsonDeserializer<Object> valueDeser, final TypeDeserializer typeDeser, final ValueInstantiator inst) {
            super(property, field, valueType, keyDeser, valueDeser, typeDeser);
            this._valueInstantiator = inst;
        }
        
        @Override
        public SettableAnyProperty withValueDeserializer(final JsonDeserializer<Object> deser) {
            return new MapFieldAnyProperty(this._property, this._setter, this._type, this._keyDeserializer, deser, this._valueTypeDeserializer, this._valueInstantiator);
        }
        
        @Override
        protected void _set(final Object instance, final Object propName, final Object value) throws Exception {
            final AnnotatedField field = (AnnotatedField)this._setter;
            Map<Object, Object> val = (Map<Object, Object>)field.getValue(instance);
            if (val == null) {
                val = this._createAndSetMap(null, field, instance, propName);
            }
            val.put(propName, value);
        }
        
        protected Map<Object, Object> _createAndSetMap(final DeserializationContext ctxt, final AnnotatedField field, final Object instance, final Object propName) throws IOException {
            if (this._valueInstantiator == null) {
                throw JsonMappingException.from(ctxt, String.format("Cannot create an instance of %s for use as \"any-setter\" '%s'", ClassUtil.nameOf(this._type.getRawClass()), this._property.getName()));
            }
            final Map<Object, Object> map = (Map<Object, Object>)this._valueInstantiator.createUsingDefault(ctxt);
            field.setValue(instance, map);
            return map;
        }
    }
    
    protected static class JsonNodeFieldAnyProperty extends SettableAnyProperty implements Serializable
    {
        private static final long serialVersionUID = 1L;
        protected final JsonNodeFactory _nodeFactory;
        
        public JsonNodeFieldAnyProperty(final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final JsonDeserializer<Object> valueDeser, final JsonNodeFactory nodeFactory) {
            super(property, field, valueType, null, valueDeser, null);
            this._nodeFactory = nodeFactory;
        }
        
        @Override
        public void deserializeAndSet(final JsonParser p, final DeserializationContext ctxt, final Object instance, final String propName) throws IOException {
            this.setProperty(instance, propName, (JsonNode)this.deserialize(p, ctxt));
        }
        
        @Override
        public Object deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
            return this._valueDeserializer.deserialize(p, ctxt);
        }
        
        @Override
        protected void _set(final Object instance, final Object propName, final Object value) throws Exception {
            this.setProperty(instance, (String)propName, (JsonNode)value);
        }
        
        protected void setProperty(final Object instance, final String propName, final JsonNode value) throws IOException {
            final AnnotatedField field = (AnnotatedField)this._setter;
            final Object val0 = field.getValue(instance);
            ObjectNode objectNode;
            if (val0 == null) {
                objectNode = this._nodeFactory.objectNode();
                field.setValue(instance, objectNode);
            }
            else {
                if (!(val0 instanceof ObjectNode)) {
                    throw JsonMappingException.from((DeserializationContext)null, String.format("Value \"any-setter\" '%s' not `ObjectNode` but %s", this.getPropertyName(), ClassUtil.nameOf(val0.getClass())));
                }
                objectNode = (ObjectNode)val0;
            }
            objectNode.set(propName, value);
        }
        
        @Override
        public SettableAnyProperty withValueDeserializer(final JsonDeserializer<Object> deser) {
            return this;
        }
    }
    
    protected static class MapParameterAnyProperty extends SettableAnyProperty implements Serializable
    {
        private static final long serialVersionUID = 1L;
        protected final ValueInstantiator _valueInstantiator;
        protected final int _parameterIndex;
        
        public MapParameterAnyProperty(final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final KeyDeserializer keyDeser, final JsonDeserializer<Object> valueDeser, final TypeDeserializer typeDeser, final ValueInstantiator inst, final int parameterIndex) {
            super(property, field, valueType, keyDeser, valueDeser, typeDeser);
            this._valueInstantiator = Objects.requireNonNull(inst, "ValueInstantiator for MapParameterAnyProperty cannot be `null`");
            this._parameterIndex = parameterIndex;
        }
        
        @Override
        public SettableAnyProperty withValueDeserializer(final JsonDeserializer<Object> deser) {
            return new MapParameterAnyProperty(this._property, this._setter, this._type, this._keyDeserializer, deser, this._valueTypeDeserializer, this._valueInstantiator, this._parameterIndex);
        }
        
        @Override
        protected void _set(final Object instance, final Object propName, final Object value) {
            ((Map)instance).put(propName, value);
        }
        
        @Override
        public int getParameterIndex() {
            return this._parameterIndex;
        }
        
        @Override
        public Object createParameterObject() {
            return new HashMap();
        }
    }
    
    protected static class JsonNodeParameterAnyProperty extends SettableAnyProperty implements Serializable
    {
        private static final long serialVersionUID = 1L;
        protected final JsonNodeFactory _nodeFactory;
        protected final int _parameterIndex;
        
        public JsonNodeParameterAnyProperty(final BeanProperty property, final AnnotatedMember field, final JavaType valueType, final JsonDeserializer<Object> valueDeser, final JsonNodeFactory nodeFactory, final int parameterIndex) {
            super(property, field, valueType, null, valueDeser, null);
            this._nodeFactory = nodeFactory;
            this._parameterIndex = parameterIndex;
        }
        
        @Override
        public Object deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
            return this._valueDeserializer.deserialize(p, ctxt);
        }
        
        @Override
        protected void _set(final Object instance, final Object propName, final Object value) throws Exception {
            ((ObjectNode)instance).set((String)propName, (JsonNode)value);
        }
        
        @Override
        public SettableAnyProperty withValueDeserializer(final JsonDeserializer<Object> deser) {
            throw new UnsupportedOperationException("Cannot call withValueDeserializer() on " + this.getClass().getName());
        }
        
        @Override
        public int getParameterIndex() {
            return this._parameterIndex;
        }
        
        @Override
        public Object createParameterObject() {
            return this._nodeFactory.objectNode();
        }
    }
}
