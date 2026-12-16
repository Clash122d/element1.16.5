// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.impl;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util.JsonParserSequence;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.TokenBuffer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;

public class AsPropertyTypeDeserializer extends AsArrayTypeDeserializer
{
    private static final long serialVersionUID = 1L;
    protected final JsonTypeInfo.As _inclusion;
    protected final boolean _strictTypeIdHandling;
    protected final String _msgForMissingId;
    
    @Deprecated
    public AsPropertyTypeDeserializer(final JavaType bt, final TypeIdResolver idRes, final String typePropertyName, final boolean typeIdVisible, final JavaType defaultImpl) {
        this(bt, idRes, typePropertyName, typeIdVisible, defaultImpl, JsonTypeInfo.As.PROPERTY);
    }
    
    @Deprecated
    public AsPropertyTypeDeserializer(final JavaType bt, final TypeIdResolver idRes, final String typePropertyName, final boolean typeIdVisible, final JavaType defaultImpl, final JsonTypeInfo.As inclusion) {
        this(bt, idRes, typePropertyName, typeIdVisible, defaultImpl, inclusion, true);
    }
    
    public AsPropertyTypeDeserializer(final AsPropertyTypeDeserializer src, final BeanProperty property) {
        super(src, property);
        this._msgForMissingId = ((this._property == null) ? String.format("missing type id property '%s'", this._typePropertyName) : String.format("missing type id property '%s' (for POJO property '%s')", this._typePropertyName, this._property.getName()));
        this._inclusion = src._inclusion;
        this._strictTypeIdHandling = src._strictTypeIdHandling;
    }
    
    public AsPropertyTypeDeserializer(final JavaType bt, final TypeIdResolver idRes, final String typePropertyName, final boolean typeIdVisible, final JavaType defaultImpl, final JsonTypeInfo.As inclusion, final boolean strictTypeIdHandling) {
        super(bt, idRes, typePropertyName, typeIdVisible, defaultImpl);
        this._msgForMissingId = ((this._property == null) ? String.format("missing type id property '%s'", this._typePropertyName) : String.format("missing type id property '%s' (for POJO property '%s')", this._typePropertyName, this._property.getName()));
        this._inclusion = inclusion;
        this._strictTypeIdHandling = strictTypeIdHandling;
    }
    
    @Override
    public TypeDeserializer forProperty(final BeanProperty prop) {
        return (prop == this._property) ? this : new AsPropertyTypeDeserializer(this, prop);
    }
    
    @Override
    public JsonTypeInfo.As getTypeInclusion() {
        return this._inclusion;
    }
    
    @Override
    public Object deserializeTypedFromObject(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (p.canReadTypeId()) {
            final Object typeId = p.getTypeId();
            if (typeId != null) {
                return this._deserializeWithNativeTypeId(p, ctxt, typeId);
            }
        }
        JsonToken t = p.currentToken();
        if (t == JsonToken.START_OBJECT) {
            t = p.nextToken();
        }
        else if (t != JsonToken.FIELD_NAME) {
            return this._deserializeTypedUsingDefaultImpl(p, ctxt, null, this._msgForMissingId);
        }
        TokenBuffer tb = null;
        final boolean ignoreCase = ctxt.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
        while (t == JsonToken.FIELD_NAME) {
            final String name = p.currentName();
            p.nextToken();
            if (name.equals(this._typePropertyName) || (ignoreCase && name.equalsIgnoreCase(this._typePropertyName))) {
                final String typeId2 = p.getValueAsString();
                if (typeId2 != null) {
                    return this._deserializeTypedForId(p, ctxt, tb, typeId2);
                }
            }
            if (tb == null) {
                tb = ctxt.bufferForInputBuffering(p);
            }
            tb.writeFieldName(name);
            tb.copyCurrentStructure(p);
            t = p.nextToken();
        }
        return this._deserializeTypedUsingDefaultImpl(p, ctxt, tb, this._msgForMissingId);
    }
    
    protected Object _deserializeTypedForId(JsonParser p, final DeserializationContext ctxt, TokenBuffer tb, final String typeId) throws IOException {
        final JsonDeserializer<Object> deser = this._findDeserializer(ctxt, typeId);
        if (this._typeIdVisible) {
            if (tb == null) {
                tb = ctxt.bufferForInputBuffering(p);
            }
            tb.writeFieldName(p.currentName());
            tb.writeString(typeId);
        }
        if (tb != null) {
            p.clearCurrentToken();
            p = JsonParserSequence.createFlattened(false, tb.asParser(p), p);
        }
        if (p.currentToken() != JsonToken.END_OBJECT) {
            p.nextToken();
        }
        return deser.deserialize(p, ctxt);
    }
    
    @Deprecated
    protected Object _deserializeTypedUsingDefaultImpl(final JsonParser p, final DeserializationContext ctxt, final TokenBuffer tb) throws IOException {
        return this._deserializeTypedUsingDefaultImpl(p, ctxt, tb, null);
    }
    
    protected Object _deserializeTypedUsingDefaultImpl(JsonParser p, final DeserializationContext ctxt, final TokenBuffer tb, final String priorFailureMsg) throws IOException {
        if (!this.hasDefaultImpl()) {
            final Object result = TypeDeserializer.deserializeIfNatural(p, ctxt, this._baseType);
            if (result != null) {
                return result;
            }
            if (p.isExpectedStartArrayToken()) {
                return super.deserializeTypedFromAny(p, ctxt);
            }
            if (p.hasToken(JsonToken.VALUE_STRING) && ctxt.isEnabled(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
                final String str = p.getText().trim();
                if (str.isEmpty()) {
                    return null;
                }
            }
        }
        JsonDeserializer<Object> deser = this._findDefaultImplDeserializer(ctxt);
        if (deser == null) {
            final JavaType t = this._strictTypeIdHandling ? this._handleMissingTypeId(ctxt, priorFailureMsg) : this._baseType;
            if (t == null) {
                return null;
            }
            deser = ctxt.findContextualValueDeserializer(t, this._property);
        }
        if (tb != null) {
            tb.writeEndObject();
            p = tb.asParser(p);
            p.nextToken();
        }
        return deser.deserialize(p, ctxt);
    }
    
    @Override
    public Object deserializeTypedFromAny(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (p.hasToken(JsonToken.START_ARRAY)) {
            return super.deserializeTypedFromArray(p, ctxt);
        }
        return this.deserializeTypedFromObject(p, ctxt);
    }
}
