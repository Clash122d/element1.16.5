// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.EnumNamingStrategy;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.EnumNamingStrategyFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonStringFormatVisitor;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ArrayNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.node.ObjectNode;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.SerializableString;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonNode;
import java.lang.reflect.Type;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.EnumValues;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ser.ContextualSerializer;

@JacksonStdImpl
public class EnumSerializer extends StdScalarSerializer<Enum<?>> implements ContextualSerializer
{
    private static final long serialVersionUID = 1L;
    protected final EnumValues _values;
    protected final Boolean _serializeAsIndex;
    protected final EnumValues _valuesByEnumNaming;
    protected final EnumValues _valuesByToString;
    
    @Deprecated
    public EnumSerializer(final EnumValues v, final Boolean serializeAsIndex) {
        this(v, serializeAsIndex, null, null);
    }
    
    @Deprecated
    public EnumSerializer(final EnumValues v, final Boolean serializeAsIndex, final EnumValues valuesByEnumNaming) {
        this(v, serializeAsIndex, valuesByEnumNaming, null);
    }
    
    public EnumSerializer(final EnumValues v, final Boolean serializeAsIndex, final EnumValues valuesByEnumNaming, final EnumValues valuesByToString) {
        super(v.getEnumClass(), false);
        this._values = v;
        this._serializeAsIndex = serializeAsIndex;
        this._valuesByEnumNaming = valuesByEnumNaming;
        this._valuesByToString = valuesByToString;
    }
    
    public static EnumSerializer construct(final Class<?> enumClass, final SerializationConfig config, final BeanDescription beanDesc, final JsonFormat.Value format) {
        final EnumValues v = EnumValues.constructFromName(config, beanDesc.getClassInfo());
        final EnumValues valuesByEnumNaming = constructEnumNamingStrategyValues(config, (Class<Enum<?>>)enumClass, beanDesc.getClassInfo());
        final EnumValues valuesByToString = EnumValues.constructFromToString(config, beanDesc.getClassInfo());
        final Boolean serializeAsIndex = _isShapeWrittenUsingIndex(enumClass, format, true, null);
        return new EnumSerializer(v, serializeAsIndex, valuesByEnumNaming, valuesByToString);
    }
    
    @Override
    public JsonSerializer<?> createContextual(final SerializerProvider serializers, final BeanProperty property) throws JsonMappingException {
        final JsonFormat.Value format = this.findFormatOverrides(serializers, property, this.handledType());
        if (format != null) {
            final Class<?> type = this.handledType();
            final Boolean serializeAsIndex = _isShapeWrittenUsingIndex(type, format, false, this._serializeAsIndex);
            if (!Objects.equals(serializeAsIndex, this._serializeAsIndex)) {
                return new EnumSerializer(this._values, serializeAsIndex, this._valuesByEnumNaming, this._valuesByToString);
            }
        }
        return this;
    }
    
    public EnumValues getEnumValues() {
        return this._values;
    }
    
    @Override
    public final void serialize(final Enum<?> en, final JsonGenerator gen, final SerializerProvider serializers) throws IOException {
        if (this._valuesByEnumNaming != null) {
            gen.writeString(this._valuesByEnumNaming.serializedValueFor(en));
            return;
        }
        if (this._serializeAsIndex(serializers)) {
            gen.writeNumber(en.ordinal());
            return;
        }
        if (serializers.isEnabled(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
            gen.writeString(this._valuesByToString.serializedValueFor(en));
            return;
        }
        gen.writeString(this._values.serializedValueFor(en));
    }
    
    @Deprecated
    @Override
    public JsonNode getSchema(final SerializerProvider provider, final Type typeHint) {
        if (this._serializeAsIndex(provider)) {
            return this.createSchemaNode("integer", true);
        }
        final ObjectNode objectNode = this.createSchemaNode("string", true);
        if (typeHint != null) {
            final JavaType type = provider.constructType(typeHint);
            if (type.isEnumType()) {
                final ArrayNode enumNode = objectNode.putArray("enum");
                for (final SerializableString value : this._values.values()) {
                    enumNode.add(value.getValue());
                }
            }
        }
        return objectNode;
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final SerializerProvider serializers = visitor.getProvider();
        if (this._serializeAsIndex(serializers)) {
            this.visitIntFormat(visitor, typeHint, JsonParser.NumberType.INT);
            return;
        }
        final JsonStringFormatVisitor stringVisitor = visitor.expectStringFormat(typeHint);
        if (stringVisitor != null) {
            final Set<String> enums = new LinkedHashSet<String>();
            if (serializers != null && serializers.isEnabled(SerializationFeature.WRITE_ENUMS_USING_TO_STRING)) {
                for (final SerializableString value : this._valuesByToString.values()) {
                    enums.add(value.getValue());
                }
            }
            else {
                for (final SerializableString value : this._values.values()) {
                    enums.add(value.getValue());
                }
            }
            stringVisitor.enumTypes(enums);
        }
    }
    
    protected final boolean _serializeAsIndex(final SerializerProvider serializers) {
        if (this._serializeAsIndex != null) {
            return this._serializeAsIndex;
        }
        return serializers.isEnabled(SerializationFeature.WRITE_ENUMS_USING_INDEX);
    }
    
    protected static Boolean _isShapeWrittenUsingIndex(final Class<?> enumClass, final JsonFormat.Value format, final boolean fromClass, final Boolean defaultValue) {
        final JsonFormat.Shape shape = (format == null) ? null : format.getShape();
        if (shape == null) {
            return defaultValue;
        }
        if (shape == JsonFormat.Shape.ANY || shape == JsonFormat.Shape.SCALAR) {
            return defaultValue;
        }
        if (shape == JsonFormat.Shape.STRING || shape == JsonFormat.Shape.NATURAL) {
            return Boolean.FALSE;
        }
        if (shape.isNumeric() || shape == JsonFormat.Shape.ARRAY) {
            return Boolean.TRUE;
        }
        throw new IllegalArgumentException(String.format("Unsupported serialization shape (%s) for Enum %s, not supported as %s annotation", shape, enumClass.getName(), fromClass ? "class" : "property"));
    }
    
    protected static EnumValues constructEnumNamingStrategyValues(final SerializationConfig config, final Class<Enum<?>> enumClass, final AnnotatedClass annotatedClass) {
        final Object namingDef = config.getAnnotationIntrospector().findEnumNamingStrategy(config, annotatedClass);
        final EnumNamingStrategy enumNamingStrategy = EnumNamingStrategyFactory.createEnumNamingStrategyInstance(namingDef, config.canOverrideAccessModifiers());
        return (enumNamingStrategy == null) ? null : EnumValues.constructUsingEnumNamingStrategy(config, annotatedClass, enumNamingStrategy);
    }
}
