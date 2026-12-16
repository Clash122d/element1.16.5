// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.type.LogicalType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg.CoercionAction;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.util.VersionUtil;
import java.time.DateTimeException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import java.io.IOException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonToken;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.core.JsonParser;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonFormat;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import java.time.ZoneOffset;
import java.time.ZoneId;
import java.time.Period;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.ContextualDeserializer;

public class JSR310StringParsableDeserializer extends JSR310DeserializerBase<Object> implements ContextualDeserializer
{
    private static final long serialVersionUID = 1L;
    protected static final int TYPE_PERIOD = 1;
    protected static final int TYPE_ZONE_ID = 2;
    protected static final int TYPE_ZONE_OFFSET = 3;
    public static final JsonDeserializer<Period> PERIOD;
    public static final JsonDeserializer<ZoneId> ZONE_ID;
    public static final JsonDeserializer<ZoneOffset> ZONE_OFFSET;
    protected final int _typeSelector;
    
    protected JSR310StringParsableDeserializer(final Class<?> supportedType, final int typeSelector) {
        super(supportedType);
        this._typeSelector = typeSelector;
    }
    
    protected JSR310StringParsableDeserializer(final JSR310StringParsableDeserializer base, final Boolean leniency) {
        super(base, leniency);
        this._typeSelector = base._typeSelector;
    }
    
    protected static <T> JsonDeserializer<T> createDeserializer(final Class<T> type, final int typeId) {
        return (JsonDeserializer<T>)new JSR310StringParsableDeserializer(type, typeId);
    }
    
    @Override
    protected JSR310StringParsableDeserializer withLeniency(final Boolean leniency) {
        if (this._isLenient == !Boolean.FALSE.equals(leniency)) {
            return this;
        }
        return new JSR310StringParsableDeserializer(this, leniency);
    }
    
    @Override
    public JsonDeserializer<?> createContextual(final DeserializationContext ctxt, final BeanProperty property) throws JsonMappingException {
        final JsonFormat.Value format = this.findFormatOverrides(ctxt, property, this.handledType());
        JSR310StringParsableDeserializer deser = this;
        if (format != null && format.hasLenient()) {
            final Boolean leniency = format.getLenient();
            if (leniency != null) {
                deser = this.withLeniency(leniency);
            }
        }
        return deser;
    }
    
    @Override
    public Object deserialize(final JsonParser p, final DeserializationContext ctxt) throws IOException {
        if (p.hasToken(JsonToken.VALUE_STRING)) {
            return this._fromString(p, ctxt, p.getText());
        }
        if (p.isExpectedStartObjectToken()) {
            return this._fromString(p, ctxt, ctxt.extractScalarFromObject(p, this, this.handledType()));
        }
        if (p.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
            return p.getEmbeddedObject();
        }
        if (p.isExpectedStartArrayToken()) {
            return this._deserializeFromArray(p, ctxt);
        }
        throw ctxt.wrongTokenException(p, this.handledType(), JsonToken.VALUE_STRING, null);
    }
    
    @Override
    public Object deserializeWithType(final JsonParser parser, final DeserializationContext context, final TypeDeserializer deserializer) throws IOException {
        final JsonToken t = parser.getCurrentToken();
        if (t != null && t.isScalarValue()) {
            return this.deserialize(parser, context);
        }
        return deserializer.deserializeTypedFromAny(parser, context);
    }
    
    protected Object _fromString(final JsonParser p, final DeserializationContext ctxt, String string) throws IOException {
        string = string.trim();
        if (string.length() != 0) {
            try {
                switch (this._typeSelector) {
                    case 1: {
                        return Period.parse(string);
                    }
                    case 2: {
                        return ZoneId.of(string);
                    }
                    case 3: {
                        return ZoneOffset.of(string);
                    }
                }
            }
            catch (final DateTimeException e) {
                return this._handleDateTimeException(ctxt, e, string);
            }
            VersionUtil.throwInternal();
            return null;
        }
        final CoercionAction act = ctxt.findCoercionAction(this.logicalType(), this._valueClass, CoercionInputShape.EmptyString);
        if (act == CoercionAction.Fail) {
            ctxt.reportInputMismatch(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", this._coercedTypeDesc());
        }
        if (!this.isLenient()) {
            return this._failForNotLenient(p, ctxt, JsonToken.VALUE_STRING);
        }
        if (act == CoercionAction.AsEmpty) {
            return this.getEmptyValue(ctxt);
        }
        return null;
    }
    
    static {
        PERIOD = createDeserializer(Period.class, 1);
        ZONE_ID = createDeserializer(ZoneId.class, 2);
        ZONE_OFFSET = createDeserializer(ZoneOffset.class, 3);
    }
}
