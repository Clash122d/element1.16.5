// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JacksonException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.AccessPattern;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.LogicalType;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.NullValueProvider;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import java.util.EnumSet;

public class EnumSetDeserializer extends StdDeserializer<EnumSet<?>> implements ContextualDeserializer
{
    private static final long serialVersionUID = 2L;
    protected final JavaType _enumType;
    protected JsonDeserializer<Enum<?>> _enumDeserializer;
    protected final TypeDeserializer _valueTypeDeserializer;
    protected final NullValueProvider _nullProvider;
    protected final boolean _skipNullValues;
    protected final Boolean _unwrapSingle;
    
    public EnumSetDeserializer(final JavaType enumType, final JsonDeserializer<?> deser, final TypeDeserializer valueTypeDeser) {
        super(EnumSet.class);
        this._enumType = enumType;
        if (!enumType.isEnumType()) {
            throw new IllegalArgumentException("Type " + enumType + " not Java Enum type");
        }
        this._enumDeserializer = (JsonDeserializer<Enum<?>>)deser;
        this._valueTypeDeserializer = valueTypeDeser;
        this._unwrapSingle = null;
        this._nullProvider = null;
        this._skipNullValues = false;
    }
    
    @Deprecated
    public EnumSetDeserializer(final JavaType enumType, final JsonDeserializer<?> deser) {
        this(enumType, deser, null);
    }
    
    @Deprecated
    protected EnumSetDeserializer(final EnumSetDeserializer base, final JsonDeserializer<?> deser, final Boolean unwrapSingle) {
        this(base, deser, base._nullProvider, unwrapSingle);
    }
    
    protected EnumSetDeserializer(final EnumSetDeserializer base, final JsonDeserializer<?> deser, final NullValueProvider nuller, final Boolean unwrapSingle) {
        super(base);
        this._enumType = base._enumType;
        this._enumDeserializer = (JsonDeserializer<Enum<?>>)deser;
        this._valueTypeDeserializer = base._valueTypeDeserializer;
        this._nullProvider = nuller;
        this._skipNullValues = NullsConstantProvider.isSkipper(nuller);
        this._unwrapSingle = unwrapSingle;
    }
    
    public EnumSetDeserializer withDeserializer(final JsonDeserializer<?> deser) {
        if (this._enumDeserializer == deser) {
            return this;
        }
        return new EnumSetDeserializer(this, deser, this._nullProvider, this._unwrapSingle);
    }
    
    public EnumSetDeserializer withResolved(final JsonDeserializer<?> deser, final TypeDeserializer valueTypeDeser, final NullValueProvider nuller, final Boolean unwrapSingle) {
        if (Objects.equals(this._unwrapSingle, unwrapSingle) && this._enumDeserializer == deser && this._valueTypeDeserializer == valueTypeDeser && this._nullProvider == deser) {
            return this;
        }
        return new EnumSetDeserializer(this, deser, nuller, unwrapSingle);
    }
    
    @Deprecated
    public EnumSetDeserializer withResolved(final JsonDeserializer<?> deser, final NullValueProvider nuller, final Boolean unwrapSingle) {
        return this.withResolved(deser, this._valueTypeDeserializer, nuller, unwrapSingle);
    }
    
    @Override
    public boolean isCachable() {
        return this._enumType.getValueHandler() == null && this._valueTypeDeserializer == null;
    }
    
    @Override
    public LogicalType logicalType() {
        return LogicalType.Collection;
    }
    
    @Override
    public Boolean supportsUpdate(final DeserializationConfig config) {
        return Boolean.TRUE;
    }
    
    @Override
    public Object getEmptyValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this.constructSet();
    }
    
    @Override
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.DYNAMIC;
    }
    
    @Override
    public JsonDeserializer<?> createContextual(final DeserializationContext ctxt, final BeanProperty property) throws JsonMappingException {
        final Boolean unwrapSingle = this.findFormatFeature(ctxt, property, EnumSet.class, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        JsonDeserializer<?> deser = this._enumDeserializer;
        if (deser == null) {
            deser = ctxt.findContextualValueDeserializer(this._enumType, property);
        }
        else {
            deser = ctxt.handleSecondaryContextualization(deser, property, this._enumType);
        }
        TypeDeserializer valueTypeDeser = this._valueTypeDeserializer;
        if (valueTypeDeser != null) {
            valueTypeDeser = valueTypeDeser.forProperty(property);
        }
        return this.withResolved(deser, valueTypeDeser, this.findContentNullProvider(ctxt, property, deser), unwrapSingle);
    }
    
    @Override
    public EnumSet<?> deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        final EnumSet result = this.constructSet();
        if (!p.isExpectedStartArrayToken()) {
            return this.handleNonArray(p, ctxt, result);
        }
        return this._deserialize(p, ctxt, result);
    }
    
    @Override
    public EnumSet<?> deserialize(final JsonParser p, final DeserializationContext ctxt, final EnumSet<?> result) throws IOException {
        if (!p.isExpectedStartArrayToken()) {
            return this.handleNonArray(p, ctxt, result);
        }
        return this._deserialize(p, ctxt, result);
    }
    
    protected final EnumSet<?> _deserialize(final JsonParser p, final DeserializationContext ctxt, final EnumSet result) throws IOException {
        final TypeDeserializer typeDeser = this._valueTypeDeserializer;
        try {
            JsonToken t;
            while ((t = p.nextToken()) != JsonToken.END_ARRAY) {
                Enum<?> value;
                if (t == JsonToken.VALUE_NULL) {
                    if (this._skipNullValues) {
                        continue;
                    }
                    value = (Enum)this._nullProvider.getNullValue(ctxt);
                }
                else if (typeDeser == null) {
                    value = this._enumDeserializer.deserialize(p, ctxt);
                }
                else {
                    value = (Enum)this._enumDeserializer.deserializeWithType(p, ctxt, typeDeser);
                }
                if (value != null) {
                    result.add(value);
                }
            }
        }
        catch (final Exception e) {
            throw JsonMappingException.wrapWithPath(e, result, result.size());
        }
        return result;
    }
    
    @Override
    public Object deserializeWithType(final JsonParser p, final DeserializationContext ctxt, final TypeDeserializer typeDeserializer) throws IOException {
        return typeDeserializer.deserializeTypedFromArray(p, ctxt);
    }
    
    private EnumSet constructSet() {
        return EnumSet.noneOf(this._enumType.getRawClass());
    }
    
    protected EnumSet<?> handleNonArray(final JsonParser p, final DeserializationContext ctxt, final EnumSet result) throws IOException {
        final boolean canWrap = this._unwrapSingle == Boolean.TRUE || (this._unwrapSingle == null && ctxt.isEnabled(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY));
        if (!canWrap) {
            return (EnumSet)ctxt.handleUnexpectedToken(EnumSet.class, p);
        }
        if (p.hasToken(JsonToken.VALUE_NULL)) {
            return (EnumSet)ctxt.handleUnexpectedToken(this._enumType, p);
        }
        try {
            final Enum<?> value = this._enumDeserializer.deserialize(p, ctxt);
            if (value != null) {
                result.add(value);
            }
        }
        catch (final Exception e) {
            throw JsonMappingException.wrapWithPath(e, result, result.size());
        }
        return result;
    }
}
