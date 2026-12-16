// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.CoercionAction;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationFeature;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonToken;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type.LogicalType;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonFormat;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import java.util.Objects;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ValueInstantiator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.EnumResolver;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.CompactStringObjectMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ContextualDeserializer;

@JacksonStdImpl
public class EnumDeserializer extends StdScalarDeserializer<Object> implements ContextualDeserializer
{
    private static final long serialVersionUID = 1L;
    protected Object[] _enumsByIndex;
    private final Enum<?> _enumDefaultValue;
    protected final CompactStringObjectMap _lookupByName;
    protected volatile CompactStringObjectMap _lookupByToString;
    protected final Boolean _caseInsensitive;
    private Boolean _useDefaultValueForUnknownEnum;
    private Boolean _useNullForUnknownEnum;
    protected final boolean _isFromIntValue;
    protected final CompactStringObjectMap _lookupByEnumNaming;
    
    @Deprecated
    public EnumDeserializer(final EnumResolver byNameResolver, final Boolean caseInsensitive) {
        this(byNameResolver, Boolean.TRUE.equals(caseInsensitive), null);
    }
    
    @Deprecated
    public EnumDeserializer(final EnumResolver byNameResolver, final boolean caseInsensitive, final EnumResolver byEnumNamingResolver) {
        super(byNameResolver.getEnumClass());
        this._lookupByName = byNameResolver.constructLookup();
        this._enumsByIndex = byNameResolver.getRawEnums();
        this._enumDefaultValue = byNameResolver.getDefaultValue();
        this._caseInsensitive = caseInsensitive;
        this._isFromIntValue = byNameResolver.isFromIntValue();
        this._lookupByEnumNaming = ((byEnumNamingResolver == null) ? null : byEnumNamingResolver.constructLookup());
        this._lookupByToString = null;
    }
    
    public EnumDeserializer(final EnumResolver byNameResolver, final boolean caseInsensitive, final EnumResolver byEnumNamingResolver, final EnumResolver toStringResolver) {
        super(byNameResolver.getEnumClass());
        this._lookupByName = byNameResolver.constructLookup();
        this._enumsByIndex = byNameResolver.getRawEnums();
        this._enumDefaultValue = byNameResolver.getDefaultValue();
        this._caseInsensitive = caseInsensitive;
        this._isFromIntValue = byNameResolver.isFromIntValue();
        this._lookupByEnumNaming = ((byEnumNamingResolver == null) ? null : byEnumNamingResolver.constructLookup());
        this._lookupByToString = ((toStringResolver == null) ? null : toStringResolver.constructLookup());
    }
    
    protected EnumDeserializer(final EnumDeserializer base, final Boolean caseInsensitive, final Boolean useDefaultValueForUnknownEnum, final Boolean useNullForUnknownEnum) {
        super(base);
        this._lookupByName = base._lookupByName;
        this._enumsByIndex = base._enumsByIndex;
        this._enumDefaultValue = base._enumDefaultValue;
        this._caseInsensitive = Boolean.TRUE.equals(caseInsensitive);
        this._isFromIntValue = base._isFromIntValue;
        this._useDefaultValueForUnknownEnum = useDefaultValueForUnknownEnum;
        this._useNullForUnknownEnum = useNullForUnknownEnum;
        this._lookupByEnumNaming = base._lookupByEnumNaming;
        this._lookupByToString = base._lookupByToString;
    }
    
    @Deprecated
    protected EnumDeserializer(final EnumDeserializer base, final Boolean caseInsensitive) {
        this(base, caseInsensitive, null, null);
    }
    
    @Deprecated
    public EnumDeserializer(final EnumResolver byNameResolver) {
        this(byNameResolver, null);
    }
    
    @Deprecated
    public static JsonDeserializer<?> deserializerForCreator(final DeserializationConfig config, final Class<?> enumClass, final AnnotatedMethod factory) {
        return deserializerForCreator(config, enumClass, factory, null, null);
    }
    
    public static JsonDeserializer<?> deserializerForCreator(final DeserializationConfig config, final Class<?> enumClass, final AnnotatedMethod factory, final ValueInstantiator valueInstantiator, final SettableBeanProperty[] creatorProps) {
        if (config.canOverrideAccessModifiers()) {
            ClassUtil.checkAndFixAccess(factory.getMember(), config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new FactoryBasedEnumDeserializer(enumClass, factory, factory.getParameterType(0), valueInstantiator, creatorProps);
    }
    
    public static JsonDeserializer<?> deserializerForNoArgsCreator(final DeserializationConfig config, final Class<?> enumClass, final AnnotatedMethod factory) {
        if (config.canOverrideAccessModifiers()) {
            ClassUtil.checkAndFixAccess(factory.getMember(), config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new FactoryBasedEnumDeserializer(enumClass, factory);
    }
    
    public EnumDeserializer withResolved(final Boolean caseInsensitive, final Boolean useDefaultValueForUnknownEnum, final Boolean useNullForUnknownEnum) {
        if (Objects.equals(this._caseInsensitive, caseInsensitive) && Objects.equals(this._useDefaultValueForUnknownEnum, useDefaultValueForUnknownEnum) && Objects.equals(this._useNullForUnknownEnum, useNullForUnknownEnum)) {
            return this;
        }
        return new EnumDeserializer(this, caseInsensitive, useDefaultValueForUnknownEnum, useNullForUnknownEnum);
    }
    
    @Deprecated
    public EnumDeserializer withResolved(final Boolean caseInsensitive) {
        return this.withResolved(caseInsensitive, this._useDefaultValueForUnknownEnum, this._useNullForUnknownEnum);
    }
    
    @Override
    public JsonDeserializer<?> createContextual(final DeserializationContext ctxt, final BeanProperty property) throws JsonMappingException {
        final Boolean caseInsensitive = Optional.ofNullable(this.findFormatFeature(ctxt, property, this.handledType(), JsonFormat.Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES)).orElse(this._caseInsensitive);
        final Boolean useDefaultValueForUnknownEnum = Optional.ofNullable(this.findFormatFeature(ctxt, property, this.handledType(), JsonFormat.Feature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)).orElse(this._useDefaultValueForUnknownEnum);
        final Boolean useNullForUnknownEnum = Optional.ofNullable(this.findFormatFeature(ctxt, property, this.handledType(), JsonFormat.Feature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)).orElse(this._useNullForUnknownEnum);
        return this.withResolved(caseInsensitive, useDefaultValueForUnknownEnum, useNullForUnknownEnum);
    }
    
    @Override
    public boolean isCachable() {
        return true;
    }
    
    @Override
    public LogicalType logicalType() {
        return LogicalType.Enum;
    }
    
    @Override
    public Object getEmptyValue(final DeserializationContext ctxt) throws JsonMappingException {
        return this._enumDefaultValue;
    }
    
    @Override
    public Object deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (p.hasToken(JsonToken.VALUE_STRING)) {
            return this._fromString(p, ctxt, p.getText());
        }
        if (p.hasToken(JsonToken.VALUE_NUMBER_INT)) {
            if (this._isFromIntValue) {
                return this._fromString(p, ctxt, p.getText());
            }
            return this._fromInteger(p, ctxt, p.getIntValue());
        }
        else {
            if (p.isExpectedStartObjectToken()) {
                return this._fromString(p, ctxt, ctxt.extractScalarFromObject(p, this, this._valueClass));
            }
            return this._deserializeOther(p, ctxt);
        }
    }
    
    protected Object _fromString(final JsonParser p, final DeserializationContext ctxt, final String text) throws IOException {
        final CompactStringObjectMap lookup = this._resolveCurrentLookup(ctxt);
        Object result = lookup.find(text);
        if (result == null) {
            final String trimmed = text.trim();
            if (trimmed == text || (result = lookup.find(trimmed)) == null) {
                return this._deserializeAltString(p, ctxt, lookup, trimmed);
            }
        }
        return result;
    }
    
    private CompactStringObjectMap _resolveCurrentLookup(final DeserializationContext ctxt) {
        if (this._lookupByEnumNaming != null) {
            return this._lookupByEnumNaming;
        }
        return ctxt.isEnabled(DeserializationFeature.READ_ENUMS_USING_TO_STRING) ? this._getToStringLookup(ctxt) : this._lookupByName;
    }
    
    protected Object _fromInteger(final JsonParser p, final DeserializationContext ctxt, final int index) throws IOException {
        final CoercionAction act = ctxt.findCoercionAction(this.logicalType(), this.handledType(), CoercionInputShape.Integer);
        if (act == CoercionAction.Fail) {
            if (ctxt.isEnabled(DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return ctxt.handleWeirdNumberValue(this._enumClass(), index, "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow", new Object[0]);
            }
            this._checkCoercionFail(ctxt, act, this.handledType(), index, "Integer value (" + index + ")");
        }
        switch (act) {
            case AsNull: {
                return null;
            }
            case AsEmpty: {
                return this.getEmptyValue(ctxt);
            }
            default: {
                if (index >= 0 && index < this._enumsByIndex.length) {
                    return this._enumsByIndex[index];
                }
                if (this.useDefaultValueForUnknownEnum(ctxt)) {
                    return this._enumDefaultValue;
                }
                if (!this.useNullForUnknownEnum(ctxt)) {
                    return ctxt.handleWeirdNumberValue(this._enumClass(), index, "index value outside legal index range [0..%s]", this._enumsByIndex.length - 1);
                }
                return null;
            }
        }
    }
    
    private final Object _deserializeAltString(final JsonParser p, final DeserializationContext ctxt, final CompactStringObjectMap lookup, final String nameOrig) throws IOException {
        final String name = nameOrig.trim();
        if (name.isEmpty()) {
            if (this.useDefaultValueForUnknownEnum(ctxt)) {
                return this._enumDefaultValue;
            }
            if (this.useNullForUnknownEnum(ctxt)) {
                return null;
            }
            CoercionAction act;
            if (nameOrig.isEmpty()) {
                act = this._findCoercionFromEmptyString(ctxt);
                act = this._checkCoercionFail(ctxt, act, this.handledType(), nameOrig, "empty String (\"\")");
            }
            else {
                act = this._findCoercionFromBlankString(ctxt);
                act = this._checkCoercionFail(ctxt, act, this.handledType(), nameOrig, "blank String (all whitespace)");
            }
            switch (act) {
                case AsEmpty:
                case TryConvert: {
                    return this.getEmptyValue(ctxt);
                }
                default: {
                    return null;
                }
            }
        }
        else {
            if (Boolean.TRUE.equals(this._caseInsensitive)) {
                final Object match = lookup.findCaseInsensitive(name);
                if (match != null) {
                    return match;
                }
            }
            if (!ctxt.isEnabled(DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS) && !this._isFromIntValue) {
                final char c = name.charAt(0);
                if (c >= '0' && c <= '9') {
                    if (c != '0' || name.length() <= 1) {
                        try {
                            final int index = Integer.parseInt(name);
                            if (!ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS)) {
                                return ctxt.handleWeirdStringValue(this._enumClass(), name, "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use", new Object[0]);
                            }
                            if (index >= 0 && index < this._enumsByIndex.length) {
                                return this._enumsByIndex[index];
                            }
                        }
                        catch (final NumberFormatException ex) {}
                    }
                }
            }
            if (this.useDefaultValueForUnknownEnum(ctxt)) {
                return this._enumDefaultValue;
            }
            if (this.useNullForUnknownEnum(ctxt)) {
                return null;
            }
            return ctxt.handleWeirdStringValue(this._enumClass(), name, "not one of the values accepted for Enum class: %s", lookup.keys());
        }
    }
    
    protected Object _deserializeOther(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (p.hasToken(JsonToken.START_ARRAY)) {
            return this._deserializeFromArray(p, ctxt);
        }
        return ctxt.handleUnexpectedToken(this._enumClass(), p);
    }
    
    protected Class<?> _enumClass() {
        return this.handledType();
    }
    
    @Deprecated
    protected CompactStringObjectMap _getToStringLookup(final DeserializationContext ctxt) {
        CompactStringObjectMap lookup = this._lookupByToString;
        if (lookup == null) {
            synchronized (this) {
                lookup = this._lookupByToString;
                if (lookup == null) {
                    lookup = EnumResolver.constructUsingToString(ctxt.getConfig(), this._enumClass()).constructLookup();
                    this._lookupByToString = lookup;
                }
            }
        }
        return lookup;
    }
    
    protected boolean useNullForUnknownEnum(final DeserializationContext ctxt) {
        if (this._useNullForUnknownEnum != null) {
            return this._useNullForUnknownEnum;
        }
        return ctxt.isEnabled(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL);
    }
    
    protected boolean useDefaultValueForUnknownEnum(final DeserializationContext ctxt) {
        if (this._enumDefaultValue == null) {
            return false;
        }
        if (this._useDefaultValueForUnknownEnum != null) {
            return this._useDefaultValueForUnknownEnum;
        }
        return ctxt.isEnabled(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE);
    }
}
