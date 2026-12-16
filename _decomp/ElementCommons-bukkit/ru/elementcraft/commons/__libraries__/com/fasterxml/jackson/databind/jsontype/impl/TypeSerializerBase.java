// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.impl;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.WritableTypeId;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;

public abstract class TypeSerializerBase extends TypeSerializer
{
    protected final TypeIdResolver _idResolver;
    protected final BeanProperty _property;
    
    protected TypeSerializerBase(final TypeIdResolver idRes, final BeanProperty property) {
        this._idResolver = idRes;
        this._property = property;
    }
    
    @Override
    public abstract JsonTypeInfo.As getTypeInclusion();
    
    @Override
    public String getPropertyName() {
        return null;
    }
    
    @Override
    public TypeIdResolver getTypeIdResolver() {
        return this._idResolver;
    }
    
    @Override
    public WritableTypeId writeTypePrefix(final JsonGenerator g, final WritableTypeId idMetadata) throws IOException {
        this._generateTypeId(idMetadata);
        if (idMetadata.id == null) {
            return this._writeTypePrefixForNull(g, idMetadata);
        }
        return g.writeTypePrefix(idMetadata);
    }
    
    @Override
    public WritableTypeId writeTypeSuffix(final JsonGenerator g, final WritableTypeId idMetadata) throws IOException {
        if (idMetadata == null) {
            return this._writeTypeSuffixfixForNull(g, idMetadata);
        }
        return g.writeTypeSuffix(idMetadata);
    }
    
    private WritableTypeId _writeTypePrefixForNull(final JsonGenerator g, final WritableTypeId typeIdDef) throws IOException {
        final JsonToken valueShape = typeIdDef.valueShape;
        typeIdDef.wrapperWritten = false;
        if (valueShape == JsonToken.START_OBJECT) {
            g.writeStartObject(typeIdDef.forValue);
        }
        else if (valueShape == JsonToken.START_ARRAY) {
            g.writeStartArray(typeIdDef.forValue);
        }
        return typeIdDef;
    }
    
    private WritableTypeId _writeTypeSuffixfixForNull(final JsonGenerator g, final WritableTypeId typeIdDef) throws IOException {
        final JsonToken valueShape = typeIdDef.valueShape;
        if (valueShape == JsonToken.START_OBJECT) {
            g.writeEndObject();
        }
        else if (valueShape == JsonToken.START_ARRAY) {
            g.writeEndArray();
        }
        return typeIdDef;
    }
    
    protected void _generateTypeId(final WritableTypeId idMetadata) {
        Object id = idMetadata.id;
        if (id == null) {
            final Object value = idMetadata.forValue;
            final Class<?> typeForId = idMetadata.forValueType;
            if (typeForId == null) {
                id = this.idFromValue(value);
            }
            else {
                id = this.idFromValueAndType(value, typeForId);
            }
            idMetadata.id = id;
        }
    }
    
    protected String idFromValue(final Object value) {
        final String id = this._idResolver.idFromValue(value);
        if (id == null) {
            this.handleMissingId(value);
        }
        return id;
    }
    
    protected String idFromValueAndType(final Object value, final Class<?> type) {
        final String id = this._idResolver.idFromValueAndType(value, type);
        if (id == null) {
            this.handleMissingId(value);
        }
        return id;
    }
    
    protected void handleMissingId(final Object value) {
    }
}
